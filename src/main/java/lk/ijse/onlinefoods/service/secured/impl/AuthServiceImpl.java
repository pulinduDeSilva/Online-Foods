package lk.ijse.onlinefoods.service.secured.impl;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import jakarta.transaction.Transactional;
import lk.ijse.onlinefoods.dao.UserDao;
import lk.ijse.onlinefoods.dto.secured.AuthResponseDto;
import lk.ijse.onlinefoods.dto.secured.LoginDTO;
import lk.ijse.onlinefoods.dto.secured.UserDto;
import lk.ijse.onlinefoods.entities.secure.User;
import lk.ijse.onlinefoods.securityConfig.JwtUtils;
import lk.ijse.onlinefoods.service.secured.AuthService;
import lk.ijse.onlinefoods.util.IDGenerate;
import lk.ijse.onlinefoods.util.Mapper;
import lombok.RequiredArgsConstructor;

@Service
@Transactional
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService{
    private final UserDao userDao;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtils jwtUtils;
    private final Mapper mapper;
    private final AuthenticationManager authenticationManager;

    @Override
    public AuthResponseDto signUp(UserDto userDto) {
        if (userDao.existsByEmail(userDto.getEmail())) {
            throw new IllegalArgumentException("Email is already in use");
        }

        userDto.setId(IDGenerate.userId());
        userDto.setPassword(passwordEncoder.encode(userDto.getPassword()));

        var savedUser = userDao.save(mapper.toUserEntity(userDto));
        var token = jwtUtils.generateToken(savedUser.getEmail(), savedUser.getAuthorities());

        return AuthResponseDto.builder()
                .token(token)
                .build();
    }

    @Override
    public AuthResponseDto logIn(LoginDTO loginDTO) {
        authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(loginDTO.getEmail(), loginDTO.getPassword()));
        User user = userDao.findByEmail(loginDTO.getEmail()).orElseThrow(() -> new IllegalArgumentException("Invalid email or password"));

        var token = jwtUtils.generateToken(user.getUsername(), user.getAuthorities());

        return AuthResponseDto.builder()
                .token(token)
                .build();
    }

}

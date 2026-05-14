package lk.ijse.onlinefoods.util;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import lk.ijse.onlinefoods.dto.secured.SignUpDto;
import lk.ijse.onlinefoods.dto.secured.UserDto;
import lk.ijse.onlinefoods.entities.secure.User;
import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class Mapper {
    private final ModelMapper modelMapper;

    public UserDto toUserDto(User userEntity) {
        return modelMapper.map(userEntity, UserDto.class);
    }

    public User toUserEntity(SignUpDto signUpDto) {
        return modelMapper.map(signUpDto, User.class);
    }
}

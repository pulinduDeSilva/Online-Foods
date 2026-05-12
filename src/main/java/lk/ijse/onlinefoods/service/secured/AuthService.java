package lk.ijse.onlinefoods.service.secured;

import org.springframework.web.bind.annotation.RequestBody;

import lk.ijse.onlinefoods.dto.secured.AuthResponseDto;
import lk.ijse.onlinefoods.dto.secured.LoginDTO;
import lk.ijse.onlinefoods.dto.secured.UserDto;

public interface AuthService {
    AuthResponseDto signUp(@RequestBody UserDto userDto);
    AuthResponseDto logIn(@RequestBody LoginDTO loginDTO);
}

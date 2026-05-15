package lk.ijse.onlinefoods.service;

import java.util.List;

import lk.ijse.onlinefoods.entities.secure.User;

public interface UserService {
    User createUser(User user);
    User updateUser(String userId, User user);
    User getUserById(String userId);
    List<User> getAllUsers();
    void deleteUser(String userId);
}

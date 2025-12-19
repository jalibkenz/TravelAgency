package in.kenz.travelagency.user.service;

import in.kenz.travelagency.user.dto.UserDTO;
import in.kenz.travelagency.user.entity.User;
import jakarta.validation.Valid;




public interface UserService {
    void register(UserDTO userDTO);
    User findByUsername(String username);
    void updateProfile(String currentUsername, UserDTO userDTO);
    void changePassword(String username, String current, String newPassword);
}

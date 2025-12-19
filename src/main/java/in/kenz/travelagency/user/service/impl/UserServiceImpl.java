package in.kenz.travelagency.user.service.impl;

import in.kenz.travelagency.user.dto.UserDTO;
import in.kenz.travelagency.user.entity.User;
import in.kenz.travelagency.user.repository.UserRepository;
import in.kenz.travelagency.user.service.UserService;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    @Override
    public void register(UserDTO userDTO) {

    }

    @Override
    public User findByUsername(String username) {
        return null;
    }

    @Override
    public void updateProfile(String currentUsername, UserDTO userDTO) {

    }

    @Override
    public void changePassword(String username, String current, String newPassword) {

    }
}

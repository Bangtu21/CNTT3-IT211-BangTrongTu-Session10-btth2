package spring_boot.session10btth2.service.impl;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import spring_boot.session10btth2.model.dto.UserRequestDTO;
import spring_boot.session10btth2.model.entity.User;
import spring_boot.session10btth2.repository.UserRepository;
import spring_boot.session10btth2.service.UserService;

@Service
@Slf4j
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public User createUser(UserRequestDTO dto) {
        User user = new User();

        user.setUsername(dto.getUsername());
        user.setEmail(dto.getEmail());

        User savedUser = userRepository.save(user);

        log.info("Tạo người dùng thành công id={}", savedUser.getId());

        return savedUser;
    }
}

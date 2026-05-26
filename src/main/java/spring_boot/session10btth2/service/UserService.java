package spring_boot.session10btth2.service;

import spring_boot.session10btth2.model.dto.UserRequestDTO;
import spring_boot.session10btth2.model.entity.User;

public interface UserService {
    User createUser(UserRequestDTO dto);
}

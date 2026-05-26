package spring_boot.session10btth2.service;

import spring_boot.session10btth2.model.dto.AccountRequestDTO;
import spring_boot.session10btth2.model.entity.UserAccount;

public interface AccountService {
    UserAccount createAccount(AccountRequestDTO dto);
}

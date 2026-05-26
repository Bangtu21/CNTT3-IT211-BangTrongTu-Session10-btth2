package spring_boot.session10btth2.service.impl;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import spring_boot.session10btth2.model.dto.AccountRequestDTO;
import spring_boot.session10btth2.model.entity.User;
import spring_boot.session10btth2.model.entity.UserAccount;
import spring_boot.session10btth2.repository.UserAccountRepository;
import spring_boot.session10btth2.repository.UserRepository;
import spring_boot.session10btth2.service.AccountService;

@Service
@Slf4j
public class AccountServiceImpl implements AccountService {
    private final UserRepository userRepository;
    private final UserAccountRepository accountRepository;

    public AccountServiceImpl(UserRepository userRepository, UserAccountRepository accountRepository) {
        this.userRepository = userRepository;
        this.accountRepository = accountRepository;
    }

    @Override
    public UserAccount createAccount(AccountRequestDTO dto) {
        User user = userRepository.findById(dto.getUserId())
                .orElseThrow(() -> {
                    log.warn("Không tìm thấy user id={}", dto.getUserId());
                    return new RuntimeException("User not found");
                });

        UserAccount account = new UserAccount();

        account.setUser(user);
        account.setBalance(dto.getBalance());

        log.info("Khởi tạo tài khoản thành công cho user={}", user.getId());

        return accountRepository.save(account);
    }
}

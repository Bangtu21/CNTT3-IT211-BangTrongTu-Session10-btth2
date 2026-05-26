package spring_boot.session10btth2.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import spring_boot.session10btth2.model.dto.AccountRequestDTO;
import spring_boot.session10btth2.model.dto.OrderRequestDTO;
import spring_boot.session10btth2.model.dto.PaymentRequestDTO;
import spring_boot.session10btth2.model.dto.UserRequestDTO;
import spring_boot.session10btth2.model.entity.Order;
import spring_boot.session10btth2.model.entity.User;
import spring_boot.session10btth2.model.entity.UserAccount;
import spring_boot.session10btth2.service.AccountService;
import spring_boot.session10btth2.service.OrderService;
import spring_boot.session10btth2.service.PaymentService;
import spring_boot.session10btth2.service.UserService;

@RestController
@Slf4j
public class PaymentController {
    private final AccountService accountService;
    private final OrderService orderService;
    private final PaymentService paymentService;
    private final UserService userService;

    public PaymentController(AccountService accountService, OrderService orderService, PaymentService paymentService,  UserService userService) {
        this.accountService = accountService;
        this.orderService = orderService;
        this.paymentService = paymentService;
        this.userService = userService;
    }

    @PostMapping("/api/users")
    public User createUser(@RequestBody UserRequestDTO dto) {
        log.info("Nhận yêu cầu tạo người dùng username={}", dto.getUsername());
        return userService.createUser(dto);
    }

    @PostMapping("/api/accounts")
    public UserAccount createAccount(@RequestBody AccountRequestDTO dto) {
        log.info("Nhận yêu cầu tạo tài khoản cho user={}", dto.getUserId());
        return accountService.createAccount(dto);
    }

    @PostMapping("/api/orders")
    public Order createOrder(@RequestBody OrderRequestDTO dto) {
        log.info("Nhận yêu cầu tạo đơn hàng cho user={}", dto.getUserId());
        return orderService.createOrder(dto);
    }

    @PostMapping("/api/payment/pay")
    public String pay(@RequestBody PaymentRequestDTO dto) {
        log.info("Nhận yêu cầu thanh toán orderId={}", dto.getOrderId());
        return paymentService.pay(dto);
    }
}

package spring_boot.session10btth2.service.impl;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import spring_boot.session10btth2.model.dto.PaymentRequestDTO;
import spring_boot.session10btth2.model.entity.Order;
import spring_boot.session10btth2.model.entity.UserAccount;
import spring_boot.session10btth2.repository.OrderRepository;
import spring_boot.session10btth2.repository.UserAccountRepository;
import spring_boot.session10btth2.service.PaymentService;

@Service
@Slf4j
public class PaymentServiceImpl implements PaymentService {
    private final OrderRepository orderRepository;
    private final UserAccountRepository accountRepository;

    public PaymentServiceImpl(OrderRepository orderRepository, UserAccountRepository accountRepository) {
        this.orderRepository = orderRepository;
        this.accountRepository = accountRepository;
    }

    @Override
    @Transactional
    public String pay(PaymentRequestDTO dto) {
        try{
            Order order = orderRepository.findById(dto.getOrderId())
                    .orElseThrow(()->{
                        log.warn("Không tìm thấy đơn hàng id={}", dto.getOrderId());
                        return new RuntimeException("Order not found");
                    });

            if (!order.getUser().getId().equals(dto.getUserId())) {
                log.warn("User {} cố thanh toán đơn hàng {} không thuộc sở hữu",
                        dto.getUserId(),
                        dto.getOrderId()
                );
                throw new RuntimeException("Order không thuộc user");
            }

            if ("PAID".equals(order.getStatus())) {
                log.warn("Đơn hàng {} đã được thanh toán", order.getId());
                throw new RuntimeException("Order already paid");
            }

            UserAccount account =
                    accountRepository.findByUserId(dto.getUserId())
                            .orElseThrow(() -> {
                                log.warn("Không tìm thấy tài khoản user={}", dto.getUserId());
                                return new RuntimeException("Account not found");
                            });

            if (dto.getAmount().equals(9999.0)) {
                throw new RuntimeException("Đứt kết nối DB");
            }

            if (account.getBalance() < dto.getAmount()) {
                log.warn("Tài khoản user={} không đủ tiền", dto.getUserId());
                throw new RuntimeException("Insufficient balance");
            }

            account.setBalance(
                    account.getBalance() - dto.getAmount()
            );

            order.setStatus("PAID");

            accountRepository.save(account);
            orderRepository.save(order);

            log.info("Thanh toán thành công orderId={}, userId={}, amount={}",
                    dto.getOrderId(),
                    dto.getUserId(),
                    dto.getAmount()
            );

            return "Thanh toán thành công";
        }catch(Exception ex){
            log.error("Lỗi hệ thống khi thanh toán");
            throw ex;
        }
    }
}

package spring_boot.session10btth2.model.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PaymentRequestDTO {
    private Long orderId;

    private Long userId;

    private Double amount;
}

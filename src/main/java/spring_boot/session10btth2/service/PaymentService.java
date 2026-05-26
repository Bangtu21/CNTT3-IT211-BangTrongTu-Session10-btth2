package spring_boot.session10btth2.service;

import spring_boot.session10btth2.model.dto.PaymentRequestDTO;

public interface PaymentService {
    String pay(PaymentRequestDTO dto);
}

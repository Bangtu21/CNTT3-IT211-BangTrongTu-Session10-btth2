package spring_boot.session10btth2.model.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AccountRequestDTO {
    private Long userId;
    private Double balance;
}

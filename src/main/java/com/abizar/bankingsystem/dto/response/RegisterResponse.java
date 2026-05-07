package com.abizar.bankingsystem.dto.response;

import com.abizar.bankingsystem.enums.AccountStatus;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class RegisterResponse {
    private String email;
    private String cardNumber;
    private AccountStatus accountStatus;
    private String message;
}

package com.abizar.bankingsystem.dto.response;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TransferResponse {
    private boolean success;
    private String message;
    private Double senderBalance;
}

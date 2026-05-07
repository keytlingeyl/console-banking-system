package com.abizar.bankingsystem.entities;

import com.abizar.bankingsystem.enums.AccountStatus;
import com.abizar.bankingsystem.utils.StatusConverter;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name="users")
@Getter
@Setter
public class    User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(nullable = false, name = "first_name")
    private String firstName;

    @Column(nullable = false, name = "middle_name")
    private String middleName;

    @Column(nullable = false)
    private String lastName;

    @Column(nullable = false, name = "email")
    private String email;

    @Column(nullable = false, name = "pin")
    private String pin;

    @Column(nullable = false, name = "balance")
    private double balance;

    @Column(nullable = false, name = "card_number")
    private String cardNumber;

    @Convert(converter = StatusConverter.class)
    @Column(nullable = false, name = "account_status")
    private AccountStatus accountStatus;

    @Column(nullable = false, name = "failed_attempts")
    private int failedAttempts = 0;
}

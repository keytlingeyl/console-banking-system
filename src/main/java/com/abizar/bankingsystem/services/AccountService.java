package com.abizar.bankingsystem.services;

import com.abizar.bankingsystem.dto.response.TransferResponse;
import com.abizar.bankingsystem.entities.User;
import com.abizar.bankingsystem.repositories.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AccountService {
    private final UserRepository userRepository;

    public User deposit(Long accountId, double amount) {
        User user = userRepository.findById(accountId).orElseThrow();
        user.setBalance(user.getBalance() + amount);
        return userRepository.save(user);
    }

    public User withdraw(Long accountId, double amount) {
        User user = userRepository.findById(accountId).orElseThrow();
        user.setBalance(user.getBalance() - amount);
        return userRepository.save(user);
    }

    public TransferResponse transfer(String senderEmail, String receiverEmail, double amount) {
        TransferResponse transferResponse = new TransferResponse();

        if (amount < 0) {
            transferResponse.setSuccess(false);
            transferResponse.setMessage("Nice try, but money has to actually exist.");
            return transferResponse;
        }

        User senderAccount = userRepository.findByEmail(senderEmail).orElse(null);
        if (senderAccount == null) {
            transferResponse.setSuccess(false);
            transferResponse.setMessage("Sender account not found. They probably ghosted the bank too.");
            return transferResponse;
        }

        User receiverAccount = userRepository.findByEmail(receiverEmail).orElse(null);
        if (receiverAccount == null) {
            transferResponse.setSuccess(false);
            transferResponse.setMessage("Receiver account not found. Money refuses to travel to fictional destinations.");
            return transferResponse;
        }


        if (senderAccount.getBalance() < amount) {
            transferResponse.setSuccess(false);
            transferResponse.setMessage("Insufficient balance. Your wallet said, 'absolutely not'.");
            return transferResponse;
        }

        senderAccount.setBalance(senderAccount.getBalance() - amount);
        receiverAccount.setBalance(receiverAccount.getBalance() + amount);

        userRepository.save(senderAccount);
        userRepository.save(receiverAccount);

        transferResponse.setSuccess(true);
        transferResponse.setMessage("Transfer complete. Money has been successfully escaped your account.");
        transferResponse.setSenderBalance(senderAccount.getBalance());

        return transferResponse;
    }
}

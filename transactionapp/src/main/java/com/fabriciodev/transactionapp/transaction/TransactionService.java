package com.fabriciodev.transactionapp.transaction;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.fabriciodev.transactionapp.authorization.AuthorizerService;
import com.fabriciodev.transactionapp.notification.NotificationService;
import com.fabriciodev.transactionapp.wallet.Wallet;
import com.fabriciodev.transactionapp.wallet.WalletRepository;
import com.fabriciodev.transactionapp.wallet.WalletType;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class TransactionService {
    
    private final TransactionRepository transactionRepository;
    private final WalletRepository walletRepository;
    private final AuthorizerService authorizerService;
    private final NotificationService notificationService;

    @Transactional
    public Transaction create(Transaction transaction) {

        validate(transaction);

        var newTransaction = transactionRepository.save(transaction);

        var walletPayer = walletRepository.findById(transaction.payer()).get();
        var walletPayee = walletRepository.findById(transaction.payee()).get();
        walletRepository.save(walletPayer.debit(transaction.value()));
        walletRepository.save(walletPayee.credit(transaction.value()));

        authorizerService.authorize(transaction);

        notificationService.notify(transaction);

        return newTransaction;
    }

    /**
     * the payer has a common wallet
     * the payer has enough balance
     * the payer is not the payee
     */
    private void validate(Transaction transaction) {
        walletRepository.findById(transaction.payee())
        .map(payee -> walletRepository.findById(transaction.payer())
            .map(payer -> transactionIsValid(transaction, payer) ? transaction : null)
            .orElseThrow(() -> new InvalidTransactionException("Invalid transaction - %s".formatted(transaction))))
        .orElseThrow(() -> new InvalidTransactionException("Invalid transaction - %s".formatted(transaction))); 
    }

    private boolean transactionIsValid(Transaction transaction, Wallet payer) {
        return payer.type() == WalletType.COMUM.getValue() && 
        payer.balance().compareTo(transaction.value()) >= 0 && 
        !payer.id().equals(transaction.payee());
    }

    public List<Transaction> list() {
        return transactionRepository.findAll();
    }
}

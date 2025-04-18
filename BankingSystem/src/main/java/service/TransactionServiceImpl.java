package service;

import domains.*;
import repository.TransactionRepository;
import repository.UserRepository;

public class TransactionServiceImpl extends BaseServiceImpl<Transaction, Integer, TransactionRepository> implements TransactionService{
    public TransactionServiceImpl(TransactionRepository repository) {
        super(repository);
    }

    @Override
    public void payaTransaction(Card senderCard, Card receiverCard) {

    }

    @Override
    public void normalTransaction(BankAccount senderBankAccount, BankAccount receiverBankAccount, int number) {

    }

    @Override
    public void satnaTransaction(BankAccount senderBankAccount, BankAccount receiverBankAccount, int number) {

    }

    @Override
    public void createStatusEnum() {
        repository.createStatusEnum();
    }

    @Override
    public void updateStatusEnum(TransactionStatus status) {
        repository.updateStatusEnum(status);
    }

}

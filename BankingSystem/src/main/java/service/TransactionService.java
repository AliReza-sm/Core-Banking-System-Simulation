package service;

import domains.BankAccount;
import domains.Card;
import domains.Transaction;
import domains.User;
import repository.TransactionRepository;
import repository.UserRepository;

public interface TransactionService extends BaseService<Transaction, Integer>, TransactionRepository {
    void payaTransaction(Card senderCard, Card receiverCard);
    void normalTransaction(BankAccount senderBankAccount, BankAccount receiverBankAccount, int number);
    void satnaTransaction(BankAccount senderBankAccount, BankAccount receiverBankAccount, int number);
}

package repository;

import domains.BankAccount;
import domains.Transaction;
import domains.TransactionStatus;

public interface TransactionRepository extends CrudRepository<Transaction, Integer> {
    void createStatusEnum ();
    void updateStatusEnum (TransactionStatus status);
}

package repository;

import domains.BankAccount;
import domains.User;

public interface BankAccountRepository extends CrudRepository<BankAccount, Integer> {
    int updateBankAccountBalance(double amount, String accountNumber);
    BankAccount findBankAccountByAccountNumber(String accountNumber);

}

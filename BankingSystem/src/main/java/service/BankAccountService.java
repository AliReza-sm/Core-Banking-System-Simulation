package service;

import domains.Bank;
import domains.BankAccount;
import repository.BankAccountRepository;

public interface BankAccountService extends BaseService<BankAccount, Integer>, BankAccountRepository {
    boolean existBankAccountByAccountNumber(String accountNumber);
}

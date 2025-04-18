package service;

import domains.Bank;
import domains.BankAccount;
import domains.User;
import repository.BankAccountRepository;
import repository.UserRepository;

import java.util.List;

public class BankAccountServiceImpl extends BaseServiceImpl<BankAccount, Integer, BankAccountRepository> implements BankAccountService{


    public BankAccountServiceImpl(BankAccountRepository repository) {
        super(repository);
    }

    @Override
    public BankAccount create(BankAccount bankAccount) {
        return super.create(bankAccount);
    }

    @Override
    public boolean update(BankAccount bankAccount) {
        return super.update(bankAccount);
    }

    @Override
    public List<BankAccount> findAll() {
        return super.findAll();
    }

    @Override
    public BankAccount findById(Integer integer) {
        return super.findById(integer);
    }

    @Override
    public int deleteById(Integer integer) {
        return super.deleteById(integer);
    }

    @Override
    public int deleteAll() {
        return super.deleteAll();
    }

    @Override
    public boolean existsById(Integer integer) {
        return super.existsById(integer);
    }

    @Override
    public long countAll() {
        return super.countAll();
    }

    @Override
    public boolean existBankAccountByAccountNumber(String accountNumber) {
        return findBankAccountByAccountNumber(accountNumber) != null;
    }

    @Override
    public int updateBankAccountBalance(double amount, String accountNumber) {
        return repository.updateBankAccountBalance(amount, accountNumber);
    }

    @Override
    public BankAccount findBankAccountByAccountNumber(String accountNumber) {
        return repository.findBankAccountByAccountNumber(accountNumber);
    }
}

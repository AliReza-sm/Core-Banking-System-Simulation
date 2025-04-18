package service;

import domains.Bank;
import domains.User;
import repository.BankRepository;
import repository.UserRepository;

import java.util.List;

public class BankServiceImpl extends BaseServiceImpl<Bank, Integer, BankRepository> implements BankService{

    public BankServiceImpl(BankRepository repository) {
        super(repository);
    }

    @Override
    public Bank create(Bank bank) {
        return super.create(bank);
    }

    @Override
    public boolean update(Bank bank) {
        return super.update(bank);
    }

    @Override
    public List<Bank> findAll() {
        return super.findAll();
    }

    @Override
    public Bank findById(Integer integer) {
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
    public Bank getBankByNameAndBranchNumber(String name, String branchNumber) {
        if (repository.findBankByName(name) != null && repository.findBankByName(name).getBranchNumber().equals(branchNumber)){
            return repository.findBankByBranchNumber(branchNumber);
        }
        return null;
    }
}

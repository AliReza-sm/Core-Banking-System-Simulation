package repository;

import domains.Bank;
import domains.User;

public interface BankRepository extends CrudRepository<Bank, Integer>{
    Bank findBankByName(String name);
    Bank findBankByBranchNumber(String branchNumber);
}

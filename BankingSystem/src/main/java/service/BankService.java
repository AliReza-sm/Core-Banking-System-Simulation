package service;

import domains.Bank;
import domains.User;

public interface BankService extends BaseService<Bank, Integer>{
    Bank getBankByNameAndBranchNumber(String name, String branchNumber);

}

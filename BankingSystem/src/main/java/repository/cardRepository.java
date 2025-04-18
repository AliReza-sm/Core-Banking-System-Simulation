package repository;

import domains.BankAccount;
import domains.Card;

public interface cardRepository extends CrudRepository<Card, Integer>{
    BankAccount findBankAccountByCardNumber(String cardNumber);
    Card findCardByCardNumber(String cardNumber);
}

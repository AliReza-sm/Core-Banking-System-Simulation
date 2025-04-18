package service;

import domains.BankAccount;
import domains.Card;
import domains.User;
import repository.UserRepository;
import repository.cardRepository;

import java.util.List;

public class CardServiceImpl extends BaseServiceImpl<Card, Integer, cardRepository> implements CardService{


    public CardServiceImpl(cardRepository repository) {
        super(repository);
    }

    @Override
    public Card create(Card card) {
        return super.create(card);
    }

    @Override
    public boolean update(Card card) {
        return super.update(card);
    }

    @Override
    public List<Card> findAll() {
        return super.findAll();
    }

    @Override
    public Card findById(Integer integer) {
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
    public BankAccount findBankAccountByCardNumber(String cardNumber) {
        return repository.findBankAccountByCardNumber(cardNumber);
    }

    @Override
    public Card findCardByCardNumber(String cardNumber) {
        return repository.findCardByCardNumber(cardNumber);
    }


    @Override
    public boolean alreadyExistCardNumber(String cardNumber) {
        return findCardByCardNumber(cardNumber) != null;
    }
}

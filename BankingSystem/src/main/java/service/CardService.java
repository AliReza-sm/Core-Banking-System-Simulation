package service;

import domains.Card;
import domains.User;
import repository.UserRepository;
import repository.cardRepository;

public interface CardService extends BaseService<Card, Integer>, cardRepository {
    boolean alreadyExistCardNumber(String cardNumber);
}

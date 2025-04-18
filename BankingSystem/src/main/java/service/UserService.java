package service;

import domains.BaseEntity;
import domains.User;
import repository.UserRepository;

public interface UserService extends BaseService<User, Integer>, UserRepository {
    boolean validateUsernameAndPassword(String username, String password);


}

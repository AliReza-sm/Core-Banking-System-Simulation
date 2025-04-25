package service;

import domains.User;
import repository.UserRepository;

public class UserServiceImpl extends BaseServiceImpl<User, Integer, UserRepository> implements UserService {
    public UserServiceImpl(UserRepository repository) {
        super(repository);
    }


    @Override
    public User findUserByUsername(String username) {
      return repository.findUserByUsername(username);
    }

    @Override
    public boolean validateUsernameAndPassword(String username, String password) {
        User userByUsername = findUserByUsername(username);
        if (userByUsername == null){
            return false;
        }
        return userByUsername != null && userByUsername.getPassword().equals(password);
    }

    @Override
    public User create(User user) {
        return super.create(user);
    }

    @Override
    public User findById(Integer integer) {
        return super.findById(integer);
    }

    @Override
    public int deleteById(Integer integer) {
        return super.deleteById(integer);
    }

    @Override
    public boolean existsById(Integer integer) {
        return super.existsById(integer);
    }
}

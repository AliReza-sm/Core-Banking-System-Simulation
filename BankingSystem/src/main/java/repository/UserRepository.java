package repository;

import domains.User;

public interface UserRepository extends CrudRepository<User, Integer> {
    User findUserByUsername(String username);
}

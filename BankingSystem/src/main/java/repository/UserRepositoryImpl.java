package repository;

import domains.BaseEntity;
import domains.User;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Optional;

public class UserRepositoryImpl extends CrudRepositoryImpl<User, Integer> implements UserRepository {

    public UserRepositoryImpl(Connection connection) {
        super(connection);
    }

    @Override
    protected String getAllInstanceValues(User user) {
        return user.getFirstName() + ", " + user.getLastName() + ", " + user.getUsername() + ", " + user.getPassword();
    }

    @Override
    protected String getAllValues() {
        return  "id" + " serial primary key, " + User.FIRST_NAME_COLUMN + " varchar"+
               ", " + User.LAST_NAME_COLUMN + " varchar"+
               ", " + User.AGE_COLUMN + " integer"+
               ", " + User.USERNAME_COLUMN + " varchar"+
               ", " + User.PASSWORD_COLUMN + " varchar;";
    }

    @Override
    protected String getTableName() {
        return User.TABLE_NAME;
    }

    @Override
    protected void setIdInNewEntity(ResultSet generatedKeys, User user) {
        try {
            user.setId(
                    generatedKeys.getInt(1)
            );
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    protected User mapResultSetToEntity(ResultSet resultSet) {
        User entity = new User();
        try {
            entity.setId(resultSet.getInt(User.ID_COLUMN));
            entity.setFirstName(resultSet.getString(User.FIRST_NAME_COLUMN));
            entity.setLastName(resultSet.getString(User.LAST_NAME_COLUMN));
            entity.setAge(resultSet.getInt(User.AGE_COLUMN));
            entity.setUsername(resultSet.getString(User.USERNAME_COLUMN));
        } catch (SQLException ex) {
            throw new RuntimeException(ex);
        }
        return entity;
    }

    @Override
    public User findUserByUsername(String username) {
        String getFindByIdQuery = "select * from " + getTableName() + " where "+ User.USERNAME_COLUMN +" = ?";
        try (PreparedStatement statement = connection.prepareStatement(getFindByIdQuery)) {
            statement.setObject(4, username);
            ResultSet resultSet = statement.executeQuery();
            if (resultSet.next()) {
                return mapResultSetToEntity(resultSet);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return null;
    }
}

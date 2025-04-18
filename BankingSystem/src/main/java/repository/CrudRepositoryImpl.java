package repository;

import domains.BaseEntity;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public abstract class CrudRepositoryImpl<T extends BaseEntity<ID>, ID> implements CrudRepository<T,ID> {

    protected final Connection connection;

    public CrudRepositoryImpl(Connection connection) {
        this.connection = connection;
    }


    @Override
    public T create(T t) {
        String tableCreationQuery = "CREATE TABLE " + getTableName() + " ( " + getAllValues() + " );";
        String checkForTableExistenceQuery = "SELECT EXISTS (SELECT 1 FROM information_schema.tables "+
                                             "WHERE table_schema = 'public' AND table_name = " + getTableName() + ");";
        String insertQuery = "INSERT INTO "+ getTableName() +
                             " VALUES " + "(" + getAllInstanceValues(t) + ");";

        try (PreparedStatement preparedStatement = connection.prepareStatement(checkForTableExistenceQuery)) {
            if (!preparedStatement.execute()) {
                try (PreparedStatement preparedStatement1 = connection.prepareStatement(tableCreationQuery)){
                    preparedStatement1.execute();
                }
            }
            try (PreparedStatement preparedStatement2 = connection.prepareStatement(insertQuery, Statement.RETURN_GENERATED_KEYS)) {
                preparedStatement2.executeUpdate();
                ResultSet generatedKeys = preparedStatement2.getGeneratedKeys();
                if (generatedKeys.next()) {
                    setIdInNewEntity(generatedKeys, t);
                }
                return t;
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
    protected abstract String getAllInstanceValues(T t);

    protected abstract String getAllValues();

    protected abstract String getTableName();

    protected abstract void setIdInNewEntity(ResultSet generatedKeys, T t);

    @Override
    public boolean update(T t) {
        //String sql = "UPDATE " + tableName + " SET " + columnName + " = ? WHERE " + conditionColumn + " = ?";
        return false;
    }

    @Override
    public List<T> findAll() {
        String getAllQuery = "SELECT * FROM " + getTableName();
        try (PreparedStatement preparedStatement = connection.prepareStatement(getAllQuery)){
            ResultSet resultSet = preparedStatement.executeQuery();
            List<T> list = new ArrayList<>();
            while (resultSet.next()) {
                list.add(mapResultSetToEntity(resultSet));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return List.of();
    }

    protected abstract T mapResultSetToEntity(ResultSet resultSet);

    @Override
    public T findById(ID id) {
        String getFindByIdQuery = "select * from " + getTableName() + " where id = ?";
        try (PreparedStatement statement = connection.prepareStatement(getFindByIdQuery)) {
            statement.setObject(1, id);
            ResultSet resultSet = statement.executeQuery();
            if (resultSet.next()) {
                return mapResultSetToEntity(resultSet);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return null;
    }

    @Override
    public int deleteById(ID id) {
        String getDeleteByIdQuery = "DELETE FROM " + getTableName() + " where id = ?";
        try (PreparedStatement statement = connection.prepareStatement(getDeleteByIdQuery)) {
            statement.setObject(1, id);
            return statement.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public int deleteAll() {
        int i;
        String deleteAllQuery = "DELETE FROM " + getTableName();
        try (PreparedStatement preparedStatement = connection.prepareStatement(deleteAllQuery)){
            i = preparedStatement.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return i;
    }

    @Override
    public boolean existsById(ID id) {
        String getFindByIdQuery = "select * from " + getTableName() + " where id = ?";
        try (PreparedStatement statement = connection.prepareStatement(getFindByIdQuery)) {
            statement.setObject(1, id);
            ResultSet resultSet = statement.executeQuery();
            if (resultSet.next()) {
                return true;
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return false;
    }

    @Override
    public long countAll() {
        return 0;
    }
}

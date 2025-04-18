package repository;

import domains.Bank;
import domains.BankAccount;
import domains.User;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class BankRepositoryImpl extends CrudRepositoryImpl<Bank, Integer> implements BankRepository{

    public BankRepositoryImpl(Connection connection) {
        super(connection);
    }

    @Override
    protected String getAllInstanceValues(Bank bank) {
        return bank.getBankName() + ", " + bank.getBranchNumber();
    }

    @Override
    protected String getAllValues() {
        return  "id" + " serial primary key, " + Bank.BANK_NAME_COLUMN + " varchar"+
                ", " + Bank.BRANCH_NUMBER_COLUMN + " varchar;";
    }

    @Override
    protected String getTableName() {
        return Bank.TABLE_NAME;
    }

    @Override
    protected void setIdInNewEntity(ResultSet generatedKeys, Bank bank) {
        try {
            bank.setId(
                    generatedKeys.getInt(1)
            );
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    protected Bank mapResultSetToEntity(ResultSet resultSet) {
        Bank entity = new Bank();
        try {
            entity.setId(resultSet.getInt(User.ID_COLUMN));
            entity.setBankName(resultSet.getString(User.FIRST_NAME_COLUMN));
            entity.setBranchNumber(resultSet.getString(User.LAST_NAME_COLUMN));
        } catch (SQLException ex) {
            throw new RuntimeException(ex);
        }
        return entity;
    }

    @Override
    public Bank findBankByName(String name) {
        String getFindByAccountNumber = "select * from " + getTableName() + " where " + Bank.BANK_NAME_COLUMN + " = ?";
        try (PreparedStatement statement = connection.prepareStatement(getFindByAccountNumber)) {
            statement.setObject(2, name);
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
    public Bank findBankByBranchNumber(String branchNumber) {
        String getFindByAccountNumber = "select * from " + getTableName() + " where " + Bank.BRANCH_NUMBER_COLUMN + " = ?";
        try (PreparedStatement statement = connection.prepareStatement(getFindByAccountNumber)) {
            statement.setObject(3, branchNumber);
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

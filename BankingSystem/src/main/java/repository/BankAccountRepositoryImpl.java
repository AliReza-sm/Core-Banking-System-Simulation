package repository;

import domains.Bank;
import domains.BankAccount;
import domains.User;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.Date;
import java.util.Optional;

public class BankAccountRepositoryImpl extends CrudRepositoryImpl<BankAccount, Integer> implements BankAccountRepository {
    private Connection connection;

    public BankAccountRepositoryImpl(Connection connection) {
        super(connection);
        this.connection = connection;
    }

    @Override
    public int updateBankAccountBalance(double amount, String accountNumber) {
        int i;
        String updateBankAccountBalanceQuery = "update " +
                                               getTableName() +
                                               " set " +
                                               BankAccount.BALANCE_COLUMN +
                                               " = " +
                                               amount +
                                               " where account_number = ?";
        try (PreparedStatement statement = connection.prepareStatement(updateBankAccountBalanceQuery)) {
            statement.setObject(2, accountNumber);
            i = statement.executeUpdate();
            return i;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public BankAccount findBankAccountByAccountNumber(String accountNumber) {
        String getFindByAccountNumber = "select * from " + getTableName() + " where " + BankAccount.ACCOUNT_NUMBER_COLUMN + " = ?";
        try (PreparedStatement statement = connection.prepareStatement(getFindByAccountNumber)) {
            statement.setObject(2, accountNumber);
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
    protected String getAllInstanceValues(BankAccount bankAccount) {
        return bankAccount.getAccountNumber() +
               ", " + bankAccount.getBalance() +
               ", " + bankAccount.getUser().getId() +
               ", " + bankAccount.getBank().getId() +
               ", " + bankAccount.getCreationDate();
    }

    @Override
    protected String getAllValues() {
        return  "id" + " serial primary key, " + BankAccount.ACCOUNT_NUMBER_COLUMN + " varchar"+
                ", " + BankAccount.BALANCE_COLUMN + " DOUBLE PRECISION"+
                ", " + BankAccount.USER_ID_COLUMN + " integer" + " FOREIGN KEY id REFERENCES " + User.TABLE_NAME + " id"+
                ", " + BankAccount.BANK_ID_COLUMN + " integer" + " FOREIGN KEY id REFERENCES " + Bank.TABLE_NAME + " id"+
                ", " + BankAccount.CREATION_DATE_COLUMN + " date;";
    }

    @Override
    protected String getTableName() {
        return BankAccount.TABLE_NAME;
    }

    @Override
    protected void setIdInNewEntity(ResultSet generatedKeys, BankAccount bankAccount) {
        try {
            bankAccount.setId(
                    generatedKeys.getInt(1)
            );
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    protected BankAccount mapResultSetToEntity(ResultSet resultSet) {
        BankAccount entity = new BankAccount();
        UserRepositoryImpl userRepositoryImpl = new UserRepositoryImpl(connection);
        BankRepositoryImpl bankRepositoryImpl = new BankRepositoryImpl(connection);
        try {
            entity.setId(resultSet.getInt(BankAccount.ID_COLUMN));
            entity.setAccountNumber(resultSet.getString(BankAccount.ACCOUNT_NUMBER_COLUMN));
            entity.setUser(userRepositoryImpl.findById(resultSet.getInt(BankAccount.USER_ID_COLUMN)));
            entity.setBank(bankRepositoryImpl.findById(resultSet.getInt(BankAccount.BANK_ID_COLUMN)));
            entity.setCreationDate(resultSet.getDate(BankAccount.CREATION_DATE_COLUMN).toLocalDate());
        } catch (SQLException ex) {
            throw new RuntimeException(ex);
        }
        return entity;
    }


}

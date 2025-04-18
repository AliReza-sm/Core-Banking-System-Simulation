package repository;

import domains.BankAccount;
import domains.Transaction;
import domains.TransactionStatus;
import domains.User;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class TransactionRepositoryImpl extends CrudRepositoryImpl<Transaction, Integer> implements TransactionRepository{

    public TransactionRepositoryImpl(Connection connection) {
        super(connection);
    }

    @Override
    public void createStatusEnum() {
        String enumCreationQuery = "CREATE TYPE IF NOT EXISTS status AS ENUM ('fail', 'success', 'pending')";
        try (PreparedStatement preparedStatement = connection.prepareStatement(enumCreationQuery)){
            preparedStatement.execute();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }

    @Override
    public void updateStatusEnum(TransactionStatus status) {
        String updateStatusQuery = "update " +
                                               getTableName() +
                                               " set " +
                                               Transaction.TRANSACTION_STATUS_COLUMN +
                                               " = " +
                                               status.toString();
        try (PreparedStatement statement = connection.prepareStatement(updateStatusQuery )) {
            statement.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Transaction create(Transaction transaction) {
        createStatusEnum();
        return super.create(transaction);
    }

    public static final String AMOUNT_COLUMN = "amount";
    public static final String TRANSACTION_DATE_COLUMN = "transaction_date";
    public static final String SENDER_BANK_ACCOUNT_ID_COLUMN = "sender_bank_account_id";
    public static final String RECIPIENT_BANK_ACCOUNT_ID_COLUMN = "recipient_bank_account_id";
    public static final String TRANSACTION_STATUS_COLUMN = "transaction_status";

    @Override
    protected String getAllInstanceValues(Transaction transaction) {
        return transaction.getAmount() +
               ", " + transaction.getTransactionDate() +
               ", " + transaction.getSenderBankAccount().getId() +
               ", " + transaction.getRecipientBankAccount().getId() +
               ", " + transaction.getTransactionStatus();
    }

//    CREATE TYPE status AS ENUM ('happy', 'sad', 'neutral');


    @Override
    protected String getAllValues() {
        return "id" + " serial primary key, " + Transaction.AMOUNT_COLUMN + " DOUBLE PRECISION" +
               ", " + Transaction.TRANSACTION_DATE_COLUMN + " date" +
               ", " + Transaction.SENDER_BANK_ACCOUNT_ID_COLUMN + " FOREIGN KEY id REFERENCES " + BankAccount.TABLE_NAME + " id" +
               ", " + Transaction.RECIPIENT_BANK_ACCOUNT_ID_COLUMN + " FOREIGN KEY id REFERENCES " + BankAccount.TABLE_NAME + " id" +
               ", " + Transaction.TRANSACTION_STATUS_COLUMN + " status;";
    }

    @Override
    protected String getTableName() {
        return Transaction.TABLE_NAME;
    }

    @Override
    protected void setIdInNewEntity(ResultSet generatedKeys, Transaction transaction) {
        try {
            transaction.setId(
                    generatedKeys.getInt(1)
            );
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    protected Transaction mapResultSetToEntity(ResultSet resultSet) {
        Transaction entity = new Transaction();
        BankAccountRepositoryImpl bankRepositoryImpl = new BankAccountRepositoryImpl(connection);
        try {
            entity.setId(resultSet.getInt(Transaction.ID_COLUMN));
            entity.setTransactionDate(resultSet.getDate(Transaction.TRANSACTION_DATE_COLUMN).toLocalDate());
            entity.setSenderBankAccount(bankRepositoryImpl.findById(resultSet.getInt(Transaction.SENDER_BANK_ACCOUNT_ID_COLUMN)));
            entity.setRecipientBankAccount(bankRepositoryImpl.findById(resultSet.getInt(Transaction.RECIPIENT_BANK_ACCOUNT_ID_COLUMN)));
            entity.setTransactionStatus(TransactionStatus.valueOf(resultSet.getString(Transaction.TRANSACTION_STATUS_COLUMN)));
        } catch (SQLException ex) {
            throw new RuntimeException(ex);
        }
        return entity;
    }


}

package repository;

import domains.Bank;
import domains.BankAccount;
import domains.Card;
import domains.User;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;

public class cardRepositoryImpl extends CrudRepositoryImpl<Card, Integer> implements cardRepository {
    private Connection connection;

    public cardRepositoryImpl(Connection connection) {
        super(connection);
        this.connection = connection;
    }

    @Override
    protected String getAllInstanceValues(Card card) {
        return card.getCardNumber() + ", " + card.getCreationDate() + ", " + card.getExpireDate() + ", " + card.getBankAccount().getId();
    }

    private String cardNumber;
    private LocalDate creationDate;
    private LocalDate expireDate;
    private BankAccount bankAccount;

    @Override
    protected String getAllValues() {
        return "id" + " serial primary key, " + Card.CARD_NUMBER_COLUMN + " varchar" +
               ", " + Card.CREATION_DATE_COLUMN + " date" +
               ", " + Card.EXPIRE_DATE_COLUMN + " date " +
               ", " + Card.BANK_ACCOUNT_COLUMN + " integer" + " FOREIGN KEY id REFERENCES " + BankAccount.TABLE_NAME + " id;";
    }

    @Override
    protected String getTableName() {
        return Card.TABLE_NAME;
    }

    @Override
    protected void setIdInNewEntity(ResultSet generatedKeys, Card card) {
        try {
            card.setId(
                    generatedKeys.getInt(1)
            );
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }


    @Override
    protected Card mapResultSetToEntity(ResultSet resultSet) {
        Card entity = new Card();
        BankAccountRepositoryImpl bankAccountRepositoryImpl = new BankAccountRepositoryImpl(connection);
        try {
            entity.setId(resultSet.getInt(Card.ID_COLUMN));
            entity.setCardNumber(resultSet.getString(Card.CARD_NUMBER_COLUMN));
            entity.setCreationDate(resultSet.getDate(Card.CREATION_DATE_COLUMN).toLocalDate());
            entity.setExpireDate(resultSet.getDate(Card.EXPIRE_DATE_COLUMN).toLocalDate());
            entity.setBankAccount(bankAccountRepositoryImpl.findById(resultSet.getInt(Card.BANK_ACCOUNT_COLUMN)));
        } catch (SQLException ex) {
            throw new RuntimeException(ex);
        }
        return entity;
    }

    @Override
    public BankAccount findBankAccountByCardNumber(String cardNumber) {
        return findCardByCardNumber(cardNumber).getBankAccount();
    }

    @Override
    public Card findCardByCardNumber(String cardNumber) {
        Card card = new Card();
        String BankAccountByCardNumber = "select * from " + getTableName() + " where "+ Card.CARD_NUMBER_COLUMN +" = ?";
        try (PreparedStatement statement = connection.prepareStatement(BankAccountByCardNumber)) {
            statement.setObject(2, cardNumber);
            ResultSet resultSet = statement.executeQuery();
            if (resultSet.next()) {
                card = mapResultSetToEntity(resultSet);
            }
            return card;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}

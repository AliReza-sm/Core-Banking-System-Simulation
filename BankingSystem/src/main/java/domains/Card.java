package domains;

import java.time.LocalDate;
import lombok.*;

@Setter
@Getter
@ToString
public class Card extends BaseEntity<Integer>{
    public static final String TABLE_NAME = "card";

    public static final String CARD_NUMBER_COLUMN = "card_number";
    public static final String CREATION_DATE_COLUMN = "creation_date";
    public static final String EXPIRE_DATE_COLUMN = "expire_date";
    public static final String BANK_ACCOUNT_COLUMN = "bank_account_id";

    private String cardNumber;
    private LocalDate creationDate;
    private LocalDate expireDate;
    private BankAccount bankAccount;

    public Card(String cardNumber, BankAccount bankAccount) {
        this.cardNumber = cardNumber;
        this.creationDate = LocalDate.now();
        this.expireDate = creationDate.plusYears(5);
        this.bankAccount = bankAccount;
    }

    public Card() {

    }
}

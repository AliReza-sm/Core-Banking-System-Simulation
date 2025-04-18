package domains;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.time.LocalDate;

@Setter
@Getter
@ToString
public class Transaction extends BaseEntity<Integer>{
    public static final String TABLE_NAME = "transaction";

    public static final String AMOUNT_COLUMN = "amount";
    public static final String TRANSACTION_DATE_COLUMN = "transaction_date";
    public static final String SENDER_BANK_ACCOUNT_ID_COLUMN = "sender_bank_account_id";
    public static final String RECIPIENT_BANK_ACCOUNT_ID_COLUMN = "recipient_bank_account_id";
    public static final String TRANSACTION_STATUS_COLUMN = "transaction_status";
//    public static final String CARD_SENDER_ID_COLUMN = "card_sender_id";
//    public static final String CARD_RECIPIENT_ID_COLUMN = "card_recipient_id";

    private double amount;
    private TransactionStatus TransactionStatus;
    private LocalDate transactionDate = LocalDate.now();
    private BankAccount senderBankAccount;
    private BankAccount recipientBankAccount;
//    private Card senderCard;
//    private Card recipientCard;

    public Transaction() {};

    public Transaction(double amount,
                       BankAccount senderAccountNumber,
                       BankAccount recipientAccountNumber) {
        this.amount = amount;
        this.senderBankAccount = senderAccountNumber;
        this.recipientBankAccount = recipientAccountNumber;
    }

}

package domains;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.time.LocalDate;

@Setter
@Getter
@ToString
public class BankAccount extends BaseEntity<Integer>{
    public static final String TABLE_NAME = "bank_account";

    public static final String ACCOUNT_NUMBER_COLUMN = "account_number";
    public static final String BALANCE_COLUMN = "balance";
    public static final String USER_ID_COLUMN = "user_id";
    public static final String BANK_ID_COLUMN = "bank_id";
    public static final String CREATION_DATE_COLUMN = "creation_date";

    private String accountNumber;
    private double balance;
    private User user;
    private Bank bank;
    private LocalDate creationDate;

    public BankAccount(String accountNumber,
                       double balance,
                       User user,
                       Bank bank) {
        this.accountNumber = accountNumber;
        this.balance = balance;
        this.user = user;
        this.bank = bank;
        this.creationDate = LocalDate.now();
    }

    public BankAccount() {

    }
}

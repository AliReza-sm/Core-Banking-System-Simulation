package domains;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Setter
@Getter
@ToString
@AllArgsConstructor
public class Bank extends BaseEntity<Integer>{
    public static final String TABLE_NAME = "bank";
    public static final String BANK_NAME_COLUMN = "bank_name";
    public static final String BRANCH_NUMBER_COLUMN = "branch_number";

    private String bankName;
    private String branchNumber;

    public Bank() {

    }
}

package domains;

import lombok.*;

@Setter
@Getter
@ToString
@AllArgsConstructor
public class User extends BaseEntity<Integer> {
    public static final String TABLE_NAME = "users";

    public static final String FIRST_NAME_COLUMN = "first_name";
    public static final String LAST_NAME_COLUMN = "last_name";
    public static final String AGE_COLUMN = "age";
    public static final String USERNAME_COLUMN = "username";
    public static final String PASSWORD_COLUMN = "password";

    private String firstName;
    private String lastName;
    private Integer age;
    private String username;
    private String password;

    public User() {
    }
}

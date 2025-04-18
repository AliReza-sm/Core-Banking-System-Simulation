package domains;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@ToString
@Setter
@Getter
public class BaseEntity<ID> {
    public static final String ID_COLUMN = "id";

    private ID id;
}

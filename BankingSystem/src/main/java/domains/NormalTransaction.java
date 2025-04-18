package domains;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Setter
@Getter
@ToString
public class NormalTransaction extends Transaction{
    public static final double UNDER10 = 720;
    public static final double ABOVE10 = 1000;
    public static final double ABOVE10PER1 = 100;

    private Card senderCard;
    private Card recipientCard;


    public NormalTransaction(Card senderCard, Card recipientCard) {
        super();
        this.senderCard = senderCard;
        this.recipientCard = recipientCard;
    }
}

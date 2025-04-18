package domains;

public class PayaTransaction extends Transaction{
    public static final double SINGLE_OF_TOTAL = 0.001;
    public static final double GROUP_TILL_10PERSON = 12000;
    public static final double ABOVE_10PERSON_PER_PERSON = 1200;

    public PayaTransaction() {
        super();
    }
}

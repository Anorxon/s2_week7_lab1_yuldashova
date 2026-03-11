public class CreditCardTransaction extends Payment {
    private String nameOnCard;

    public CreditCardTransaction() {
        super();
        this.nameOnCard = "Default Name";
    }

    public CreditCardTransaction(String nameOnCard) {
        super();
        this.nameOnCard = nameOnCard;
    }

    @Override
    public boolean makeTransaction() {
        setStatus(PaymentStatus.COMPLETED);
        return true;
    }

    public String getNameOnCard() { return nameOnCard; }
}

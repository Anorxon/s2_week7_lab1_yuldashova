public abstract class Payment {
    private int paymentId;
    private double amount;
    private PaymentStatus status;

    public Payment() {
        this.paymentId = 0;
        this.amount = 0.0;
        this.status = PaymentStatus.PENDING;
    }

    public Payment(int paymentId, double amount, PaymentStatus status) {
        this.paymentId = paymentId;
        this.amount = amount;
        this.status = status;
    }

    public abstract boolean makeTransaction();

    public int getPaymentId() { return paymentId; }
    public double getAmount() { return amount; }
    public PaymentStatus getStatus() { return status; }
    public void setStatus(PaymentStatus status) { this.status = status; }
}
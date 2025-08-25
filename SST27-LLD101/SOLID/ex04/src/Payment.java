public class Payment {
    private PaymentProcessor processor;
    private double amount;

    public Payment(PaymentProcessor processor, double amount) {
        this.processor = processor;
        this.amount = amount;
    }

    public String process() {
        return processor.processPayment(amount);
    }
}
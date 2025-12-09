package designpattern.model;

public class PaymentRequest {

    private String customerName;
    private String cardNumber;
    private double amount;
    private String description;

    public PaymentRequest(String customerName, String cardNumber, double amount, String description) {
        this.customerName = customerName;
        this.cardNumber = cardNumber;
        this.amount = amount;
        this.description = description;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getCardNumber() {
        return cardNumber;
    }

    public double getAmount() {
        return amount;
    }

    public String getDescription() {
        return description;
    }
}

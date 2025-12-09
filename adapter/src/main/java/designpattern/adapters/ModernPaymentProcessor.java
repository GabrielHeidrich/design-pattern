package designpattern.adapters;

import designpattern.model.PaymentRequest;

public class ModernPaymentProcessor {

    public void execute(PaymentRequest request) {
        System.out.println("Processando pagamento no gateway moderno");
        System.out.println("Cliente: " + request.getCustomerName());
        System.out.println("Cartao tokenizado: " + maskCard(request.getCardNumber()));
        System.out.println("Valor: " + request.getAmount());
    }

    private String maskCard(String cardNumber) {
        if (cardNumber == null || cardNumber.length() < 4) {
            return "****";
        }
        String last4 = cardNumber.substring(cardNumber.length() - 4);
        return "**** **** **** " + last4;
    }
}

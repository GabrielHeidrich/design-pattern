package designpattern.adapters;

public class LegacyPaymentProcessor {

    public void processPayment(String holderName, String cardNumber, double value) {
        System.out.println("Processando pagamento no sistema legado");
        System.out.println("Cliente: " + holderName);
        System.out.println("Cartao: " + cardNumber);
        System.out.println("Valor: " + value);
    }
}

package designpattern;

import designpattern.adapters.LegacyPaymentAdapter;
import designpattern.adapters.LegacyPaymentProcessor;
import designpattern.adapters.ModernPaymentAdapter;
import designpattern.adapters.ModernPaymentProcessor;
import designpattern.model.PaymentRequest;
import designpattern.service.PaymentService;

public class AppAdapterDemo {

    public static void main(String[] args) {
        PaymentRequest payment = new PaymentRequest(
                "Gabriel",
                "4111111111111111",
                150.0,
                "Assinatura da plataforma"
        );

        LegacyPaymentProcessor legacyProcessor = new LegacyPaymentProcessor();
        LegacyPaymentAdapter legacyAdapter = new LegacyPaymentAdapter(legacyProcessor);

        PaymentService paymentService = new PaymentService(legacyAdapter);
        System.out.println("Usando sistema legado");
        paymentService.process(payment);

        ModernPaymentProcessor modernProcessor = new ModernPaymentProcessor();
        ModernPaymentAdapter modernAdapter = new ModernPaymentAdapter(modernProcessor);

        System.out.println();
        System.out.println("Trocando para gateway moderno");
        paymentService.changeGateway(modernAdapter);
        paymentService.process(payment);
    }
}

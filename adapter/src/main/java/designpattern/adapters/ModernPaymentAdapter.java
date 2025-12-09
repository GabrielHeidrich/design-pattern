package designpattern.adapters;

import designpattern.api.PaymentGateway;
import designpattern.model.PaymentRequest;

public class ModernPaymentAdapter implements PaymentGateway {

    private final ModernPaymentProcessor modernProcessor;

    public ModernPaymentAdapter(ModernPaymentProcessor modernProcessor) {
        this.modernProcessor = modernProcessor;
    }

    @Override
    public void pay( designpattern.model.PaymentRequest request) {
        modernProcessor.execute(request);
    }
}

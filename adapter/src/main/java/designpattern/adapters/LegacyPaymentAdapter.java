package designpattern.adapters;

import designpattern.api.PaymentGateway;
import designpattern.model.PaymentRequest;

public class LegacyPaymentAdapter implements PaymentGateway {

    private final LegacyPaymentProcessor legacyProcessor;

    public LegacyPaymentAdapter(LegacyPaymentProcessor legacyProcessor) {
        this.legacyProcessor = legacyProcessor;
    }

    @Override
    public void pay(PaymentRequest request) {
        legacyProcessor.processPayment(
                request.getCustomerName(),
                request.getCardNumber(),
                request.getAmount()
        );
    }
}

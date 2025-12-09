package designpattern.service;

import designpattern.api.PaymentGateway;
import designpattern.model.PaymentRequest;

public class PaymentService {

    private PaymentGateway paymentGateway;

    public PaymentService(PaymentGateway paymentGateway) {
        this.paymentGateway = paymentGateway;
    }

    public void changeGateway(PaymentGateway paymentGateway) {
        this.paymentGateway = paymentGateway;
    }

    public void process(PaymentRequest request) {
        paymentGateway.pay(request);
    }
}

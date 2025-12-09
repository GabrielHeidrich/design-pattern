package designpattern.api;

import designpattern.model.PaymentRequest;

public interface PaymentGateway {
    void pay(PaymentRequest request);
}

package com.ritik.razorpay.payment.processor.strategy;

import com.ritik.razorpay.common.utils.RandomizerUtil;
import com.ritik.razorpay.payment.processor.dto.PaymentProcessorRequest;
import com.ritik.razorpay.payment.processor.dto.PaymentProcessorResponse;
import com.ritik.razorpay.payment.processor.PaymentProcessor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class CardPaymentProcessor implements PaymentProcessor {

    private static  final String PAN_CARD_DECLINED ="400000000000002";
    private static  final String PAN_CARD_EXPIRED ="400000000000069";

    @Override
    public PaymentProcessorResponse charge(PaymentProcessorRequest request) {

        String pan =request.pan();

        if(PAN_CARD_DECLINED.equals(pan)){
            log.warn("Card_declined");
            return new PaymentProcessorResponse.Failure("CARD_DECLINED","card declined");

        }
        if(PAN_CARD_EXPIRED.equals(pan)){
            log.warn("Card_expired");
            return new PaymentProcessorResponse.Failure("CARD_EXPIRED","card expired");

        }
        String processorRef ="CARD_PROCESSOR_"+ RandomizerUtil.randomBase64(16);
        return new PaymentProcessorResponse.Pending(processorRef);


    }
}

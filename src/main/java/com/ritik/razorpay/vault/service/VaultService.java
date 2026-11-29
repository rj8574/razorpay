package com.ritik.razorpay.vault.service;

import com.ritik.razorpay.common.entity.Money;
import com.ritik.razorpay.payment.processor.dto.PaymentProcessorResponse;
import com.ritik.razorpay.vault.dto.request.TokenizeRequest;
import com.ritik.razorpay.vault.dto.response.TokenizeResponse;
import org.jspecify.annotations.Nullable;

import java.util.Map;
import java.util.UUID;

public interface VaultService {

     TokenizeResponse tokenize(TokenizeRequest request, UUID merchantId);

    PaymentProcessorResponse charge(UUID paymentId,String token, Money amount, Map<String, Object> stringObjectMap);
}

package com.ritik.razorpay.vault.dto.response;

import com.ritik.razorpay.common.enums.CardBrand;

public record TokenizeResponse(
    String token,
    String lastFour,
    CardBrand brand,
    Integer expiryMonth,
    Integer expiryYear
) {
}

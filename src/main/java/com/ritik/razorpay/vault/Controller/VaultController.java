package com.ritik.razorpay.vault.Controller;

import com.ritik.razorpay.vault.dto.request.TokenizeRequest;
import com.ritik.razorpay.vault.dto.response.TokenizeResponse;
import com.ritik.razorpay.vault.service.VaultService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequiredArgsConstructor
@RequestMapping("v1/vault")
public class VaultController {

    private final VaultService vaultService;

    UUID merchantId= UUID.fromString("6e98edb6-f933-464f-baeb-e8f17efd016d");
    @PostMapping("/tokenize")
    public ResponseEntity<TokenizeResponse> tokenize(@Valid @RequestBody TokenizeRequest request){
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(vaultService.tokenize(request,merchantId));
    }
}

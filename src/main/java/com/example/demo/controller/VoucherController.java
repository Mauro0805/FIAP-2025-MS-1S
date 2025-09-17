package com.example.demo.controller;

import org.springframework.http.ResponseEntity;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/vouchers")
@Tag(name = "Voucher", description = "API de voucher e descontos")
public class VoucherController {

    @PostMapping
    @Operation(summary = "Cria novo voucher", description = "Cria um novo voucher")
    @ApiResponses(responseCode = "200", description = "Criado com sucesso")
    @ApiResponses(responseCode = "400", description = "Dados inválida")
    public ResponseEntity<Voucher> createVoucher(@Valid @RequestBody Voucher voucher) {
        return ResponseEntity.ok(voucher);
    }
}
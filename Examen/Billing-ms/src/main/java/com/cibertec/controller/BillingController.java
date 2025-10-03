package com.cibertec.controller;

import com.cibertec.dto.PagoRequestDTO;
import com.cibertec.dto.NotificacionPagoDTO;
import com.cibertec.service.BillingService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/billing")
@RequiredArgsConstructor
@Slf4j
public class BillingController {

    private final BillingService billingService;

    @PostMapping("/pago")
    public ResponseEntity<NotificacionPagoDTO> procesarPago(@RequestBody PagoRequestDTO request) {
        log.info("📥 Solicitud de pago recibida: productoId={}, cantidad={}",
                request.getProductoId(), request.getCantidad());

        NotificacionPagoDTO response = billingService.procesarPago(request.getProductoId(), request.getCantidad());

        return ResponseEntity.ok(response);
    }
}
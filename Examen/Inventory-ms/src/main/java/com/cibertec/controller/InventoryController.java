package com.cibertec.controller;


import com.cibertec.dto.DescuentoStockDTO;
import com.cibertec.dto.StockResponseDTO;
import com.cibertec.service.InventarioService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/inventario")
@RequiredArgsConstructor
public class InventoryController {

    private final InventarioService  inventarioService;

    @GetMapping
    public ResponseEntity<List<StockResponseDTO>> obtenerTodosLosProductos() {
        List<StockResponseDTO> productos = inventarioService.obtenerTodosLosProductos();
        return ResponseEntity.ok(productos);
    }
    @GetMapping("/{productoId}")
    public ResponseEntity<StockResponseDTO> obtenerStock(@PathVariable Long productoId) {
        Optional<StockResponseDTO> stockOpt = inventarioService.obtenerStock(productoId);

        return stockOpt
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }
    @PutMapping("/descontar")
    public boolean descontarStock(@RequestBody DescuentoStockDTO dto) {
        return inventarioService.descontarStock(dto);
    }

}

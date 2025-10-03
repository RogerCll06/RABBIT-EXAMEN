package com.cibertec.clients;

import com.cibertec.dto.DescuentoStockDTO;
import com.cibertec.dto.StockResponseDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.Optional;

@FeignClient(name = "Inventory-ms", url = "http://localhost:8083/api/inventario")
public interface InventarioClient {

    @GetMapping("/{productoId}")
    Optional<StockResponseDTO> obtenerStock(@PathVariable("productoId") Long productoId);

    @PutMapping("/descontar")
    boolean descontarStock(@RequestBody DescuentoStockDTO dto);
}

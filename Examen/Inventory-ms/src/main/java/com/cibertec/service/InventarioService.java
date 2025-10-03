package com.cibertec.service;

import com.cibertec.dto.DescuentoStockDTO;
import com.cibertec.dto.StockResponseDTO;

import java.util.List;
import java.util.Optional;

public interface InventarioService {
    Optional<StockResponseDTO> obtenerStock(Long productoId);

    boolean descontarStock(DescuentoStockDTO dto);
    
    List<StockResponseDTO> obtenerTodosLosProductos();
}

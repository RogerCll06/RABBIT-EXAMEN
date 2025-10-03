package com.cibertec.dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class StockResponseDTO {
    private Long productoId;
    private String nombre;
    private int stock;
    private double precio;
}

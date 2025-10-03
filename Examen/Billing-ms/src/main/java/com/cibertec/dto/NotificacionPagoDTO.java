package com.cibertec.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class NotificacionPagoDTO {
    private boolean success;
    private Long productoId;
    private String nombreProducto;
    private int cantidad;
    private double totalPagado;
    private String mensaje;
}
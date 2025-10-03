package com.cibertec.dto;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class NotificacionStockDTO {

    private Long productoId;
    private String nombre;
    private int stockRestante;
    private String mensaje;
}
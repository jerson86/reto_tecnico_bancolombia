package com.bancolombia.reto.model;

import com.bancolombia.reto.enums.Moneda;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Table(schema = "tranferecias")
@Data
public class Transferencia {
    @Id
    private long id;
    private String origen;
    private String destino;
    private double monto;
    private Moneda moneda;
    private boolean estado;
}

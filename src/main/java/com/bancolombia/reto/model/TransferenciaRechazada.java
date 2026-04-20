package com.bancolombia.reto.model;

import com.bancolombia.reto.enums.Moneda;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

import java.time.LocalDate;

@Table(schema = "tranferecias_rechazadas")
@Data
public class TransferenciaRechazada {
    @Id
    private long id;
    private String origen;
    private String destino;
    private double monto;
    private Moneda moneda;
    private boolean estado;
    private String motivoRechazo;
    private LocalDate fechaRechazo;
}

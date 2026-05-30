package com.espe_tech_fp.dto;
import java.math.BigDecimal;

public class CategoryReportDTO {

    private String categoria;
    private BigDecimal valorTotal;
    private double promedio;
    private String equipoMasCaro;

    public CategoryReportDTO(String categoria,
                             BigDecimal valorTotal,
                             double promedio,
                             String equipoMasCaro) {
        this.categoria = categoria;
        this.valorTotal = valorTotal;
        this.promedio = promedio;
        this.equipoMasCaro = equipoMasCaro;
        }
        public String getCategoria() {
            return categoria;
        }
        public BigDecimal getValorTotal() {
            return valorTotal;
        }

        public double getPromedio() {
            return promedio;
        }

        public String getEquipoMasCaro() {
            return equipoMasCaro;
        }
    }
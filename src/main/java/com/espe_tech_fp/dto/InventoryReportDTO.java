package com.espe_tech_fp.dto;
import java.util.List;

public class InventoryReportDTO {

    private String metodo;
    private List<CategoryReportDTO> categorias;

    public InventoryReportDTO() {
    }

    public InventoryReportDTO(
            String metodo,
            List<CategoryReportDTO> categorias) {
        this.metodo = metodo;
        this.categorias = categorias;
    }

    public String getMetodo() {
        return metodo;
    }

    public List<CategoryReportDTO> getCategorias() {
        return categorias;
    }
}
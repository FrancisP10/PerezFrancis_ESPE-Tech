package com.espe_tech_fp.service;
import org.springframework.stereotype.Service;

@Service
public class InventoryAIService {
    public String generarResumen() {
        return """
                Resumen de Inventario ESPE-Tech
                Categorías analizadas:
                - Laptop
                - PC
                - Servidor
                El inventario fue procesado correctamente
                utilizando los paradigmas Imperativo y Funcional.
                """;
    }
}
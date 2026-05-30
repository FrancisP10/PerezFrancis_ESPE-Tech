package com.espe_tech_fp.service;
import com.espe_tech_fp.dto.CategoryReportDTO;
import com.espe_tech_fp.persistence.EstadoHardware;
import com.espe_tech_fp.persistence.HardwareEntity;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
public class HardwareService {
    public List<CategoryReportDTO> procesarImperativo() {
        List<HardwareEntity> equipos = generarDatos();
        LocalDate limite = LocalDate.now().minusYears(5);
        String[] categorias = {"Laptop", "PC", "Servidor"};
        List<CategoryReportDTO> resultado = new ArrayList<>();
        for (String categoria : categorias) {
            BigDecimal total = BigDecimal.ZERO;
            int contador = 0;
            HardwareEntity masCaro = null;
            for (HardwareEntity h : equipos) {
                if (h.getEstado() == EstadoHardware.ACTIVO &&
                        h.getFechaCompra().isAfter(limite) &&
                        h.getCategoria().equals(categoria)) {
                    total = total.add(h.getPrecio());
                    contador++;
                    if (masCaro == null ||
                            h.getPrecio().compareTo(masCaro.getPrecio()) > 0) {
                        masCaro = h;
                    }
                }
            }
            double promedio =
                    contador > 0
                            ? total.doubleValue() / contador
                            : 0;
            resultado.add(
                    new CategoryReportDTO(
                            categoria,
                            total,
                            promedio,
                            masCaro != null
                                    ? masCaro.getModelo()
                                    : "Ninguno"
                    )
            );
        }
        return resultado;
    }

    public List<CategoryReportDTO> procesarFuncional() {
        List<HardwareEntity> equipos = generarDatos();
        LocalDate limite = LocalDate.now().minusYears(5);
        return equipos.stream()
                .filter(h -> h.getEstado() == EstadoHardware.ACTIVO)
                .filter(h -> h.getFechaCompra().isAfter(limite))
                .collect(
                        java.util.stream.Collectors.groupingBy(
                                HardwareEntity::getCategoria
                        )
                )
                .entrySet()
                .stream()
                .map(entry -> {
                    String categoria = entry.getKey();
                    List<HardwareEntity> lista = entry.getValue();
                    BigDecimal total = lista.stream()
                            .map(HardwareEntity::getPrecio)
                            .reduce(
                                    BigDecimal.ZERO,
                                    BigDecimal::add
                            );
                    double promedio = lista.stream()
                            .mapToDouble(
                                    h -> h.getPrecio().doubleValue()
                            )
                            .average()
                            .orElse(0);
                    String masCaro = lista.stream()
                            .max(
                                    java.util.Comparator.comparing(
                                            HardwareEntity::getPrecio
                                    )
                            )
                            .map(HardwareEntity::getModelo)
                            .orElse("Ninguno");
                    return new CategoryReportDTO(
                            categoria,
                            total,
                            promedio,
                            masCaro
                    );
                })
                .toList();
    }

    private List<HardwareEntity> generarDatos() {
        List<HardwareEntity> equipos = new ArrayList<>();
        String[] categorias = {
                "Laptop",
                "PC",
                "Servidor"
        };
        for (int i = 1; i <= 10000; i++) {
            HardwareEntity h = new HardwareEntity();
            h.setModelo("Equipo-" + i);
            h.setCategoria(categorias[i % 3]);
            h.setPrecio(
                    BigDecimal.valueOf(1000 + i)
            );
            h.setFechaCompra(
                    LocalDate.now().minusYears(i % 10)
            );
            h.setEstado(
                    i % 2 == 0
                            ? EstadoHardware.ACTIVO
                            : EstadoHardware.DEBAJA
            );
            equipos.add(h);
        }
        return equipos;
    }
}
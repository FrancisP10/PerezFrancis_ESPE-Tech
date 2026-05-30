package com.espe_tech_fp.controller;
import com.espe_tech_fp.dto.CategoryReportDTO;
import com.espe_tech_fp.service.HardwareService;
import com.espe_tech_fp.service.InventoryAIService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
public class HardwareController {
    private final HardwareService service;
    private final InventoryAIService aiService;

    public HardwareController(HardwareService service,
                              InventoryAIService aiService) {
        this.service = service;
        this.aiService = aiService;
    }

    @GetMapping("/")
    public String inicio() {
        return "Proyecto funcionando";
    }
    @GetMapping("/imperativo")
    public List<CategoryReportDTO> imperativo() {
        return service.procesarImperativo();
    }
    @GetMapping("/funcional")
    public List<CategoryReportDTO> funcional() {
        return service.procesarFuncional();
    }
    @GetMapping("/resumen")
    public String resumen() {
        return aiService.generarResumen();
    }
}
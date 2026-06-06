package vehiculos_api.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import vehiculos_api.service.excel_trayecto_service;


@RestController
@RequestMapping("/entregaE2V2")
public class excel_trayecto_controller {


    private excel_trayecto_service excelService;

    @Autowired
    public excel_trayecto_controller(excel_trayecto_service excelService) {
        this.excelService = excelService;
    }
    
@PostMapping("/upload-excel")
public String handleFileUpload(@RequestParam("file") MultipartFile file) {
    if (file.isEmpty()) {
        return "Error: No se ha enviado ningún archivo o el archivo está vacío.";
    }
  
    String login_usuario = SecurityContextHolder.getContext().getAuthentication().getName();
    
  
    excelService.processExcel(file, login_usuario); 
    
    return "Archivo subido y procesado exitosamente";
}
}

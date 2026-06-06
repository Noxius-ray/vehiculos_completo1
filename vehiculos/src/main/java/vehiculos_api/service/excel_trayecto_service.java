package vehiculos_api.service;

import java.io.InputStream;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DateUtil;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import vehiculos_api.repository.excel_trayecto_repository;

@Service
public class excel_trayecto_service {

    @Autowired
    private excel_trayecto_repository trayectoTmpRepository;

    public void processExcel(MultipartFile file, String login_Usuario) {
        try (InputStream inputStream = file.getInputStream()) {
            Workbook workbook = WorkbookFactory.create(inputStream);
            Sheet sheet = workbook.getSheetAt(0);

     
            LocalDateTime now = LocalDateTime.now();
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMddHHmm");
            Double idCargue = Double.parseDouble(now.format(formatter));

        
            for (Row row : sheet) {
                if (row.getRowNum() > 0) { 
                    String placa_vehiculo = null, identificacion_persona = null, codigoRuta = null, ubicacion = null;
                    String ordenParada = null, latitud = null, longitud = null, loginUsuario = null;

                    for (Cell cell : row) {
                        String cellValue = getDataFromCell(cell);
                        switch (cell.getColumnIndex()) {
                            case 0: placa_vehiculo = cellValue; break;
                            case 1: identificacion_persona = cellValue; break;
                            case 2: codigoRuta = cellValue; break;
                            case 3: ubicacion = cellValue; break;
                            case 4: ordenParada = cellValue; break;
                            case 5: latitud = cellValue; break;
                            case 6: longitud = cellValue; break;
                            case 7: loginUsuario = cellValue; break;
                        }
                    }

                    this.cargarDatosExcel(placa_vehiculo, identificacion_persona, codigoRuta, ubicacion, ordenParada, latitud, longitud, login_Usuario, idCargue);
                }
            }
            workbook.close();

        
            if (this.validarDatosExcel(idCargue)) {
                System.out.println("Validación ejecutada para el cargue: " + idCargue);
                if (this.procesarDatosExcel(idCargue)) {
                    System.out.println("Procesamiento transaccional finalizado.");
                }
            }

        } catch (Exception e) {
            System.err.println("Error crítico procesando Excel: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private String getDataFromCell(Cell cell) {
        if (cell == null) return null;
        
        switch (cell.getCellType()) {
            case NUMERIC:
                if (DateUtil.isCellDateFormatted(cell)) {
                    return cell.getDateCellValue().toString();
                }
                return String.valueOf((long) cell.getNumericCellValue());
            case STRING:
                String val = cell.getStringCellValue().trim();
                return val.isEmpty() ? null : val;
            case BOOLEAN:
                return String.valueOf(cell.getBooleanCellValue());
            case BLANK:
            default:
                return null;
        }
    }

    private boolean cargarDatosExcel(String placa_vehiculo, String identificacion_persona, String codigoRuta, String ubicacion, String ordenParada, String latitud, String longitud, String loginUsuario, Double idCargue) {
        try {
            trayectoTmpRepository.CARGAR_TRAYECTO_EXCEL(placa_vehiculo, identificacion_persona, codigoRuta, ubicacion, ordenParada, latitud, longitud, loginUsuario, idCargue);
            return true;
        } catch (Exception e) {
            System.err.println("Error en SP Carga: " + e.getMessage());
            return false;
        }
    }

    private boolean validarDatosExcel(Double idCargue) {
        try {
            trayectoTmpRepository.VALIDAR_TRAYECTO_CARGUE(idCargue);
            return true;
        } catch (Exception e) {
            System.err.println("Error en SP Validación: " + e.getMessage());
            return false;
        }
    }

    private boolean procesarDatosExcel(Double idCargue) {
        try {
            trayectoTmpRepository.PROCESAR_TRAYECTO_EXCEL(idCargue);
            return true;
        } catch (Exception e) {
            System.err.println("Error en SP Procesamiento: " + e.getMessage());
            return false;
        }
    }
}



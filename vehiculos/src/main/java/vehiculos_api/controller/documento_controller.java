package vehiculos_api.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import vehiculos_api.model.Documento;
import vehiculos_api.service.documento_service;
import java.util.List;

//Controlador REST encargado de manejar y las operaciones relacionadas con documentos
@RestController
@RequestMapping("/entregaE2V2")
public class documento_controller {

    @Autowired
    @Qualifier("documento_service")
    private documento_service documentoService;

    //Endpoint para agregar un nuevo documento
    @PostMapping("/documentos/agregar")
    public boolean agregarDocumento(@RequestBody @Validated Documento documento) {
        return documentoService.guardar(documento) != null;
    }

    //Endpoint para listar todos los documentos
    @GetMapping("/documentos")
    public List<Documento> listadoDocumentos() {
        return documentoService.listarTodos();
    }

    //Endpoint para editar un documento existente
    @PutMapping("documentos/editar/{id}")
    public ResponseEntity<Documento> editar(@PathVariable Integer id, @RequestBody Documento documento) {
    try {
        return ResponseEntity.ok(documentoService.editar(id, documento));
   } catch (RuntimeException e) {
        return ResponseEntity.notFound().build();
        }
    }

    //Endpoint para eliminar un documento.
    @DeleteMapping("/documentos/eliminar/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        documentoService.eliminardocu(id);
        return ResponseEntity.noContent().build();
    }

}
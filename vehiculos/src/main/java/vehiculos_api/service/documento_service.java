package vehiculos_api.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import vehiculos_api.model.Documento;
import vehiculos_api.repository.documentos_repository;
import java.util.List;

//Servicio encargado de la lógica de negocio relacionada con documentos
@Service("documento_service")
public class documento_service {

    @Autowired
    private documentos_repository documentoRepository;

    //Lista todos los documentos registrados
    public List<Documento> listarTodos() {
        return documentoRepository.findAll();
    }

    public Documento guardar(Documento documento) {
        return documentoRepository.save(documento);
    }
    public Documento editar(Integer id, Documento datos) {
    Documento existente = documentoRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Documento no encontrado"));

    existente.setCodigo_documento(datos.getCodigo_documento());
    existente.setNombre_documento(datos.getNombre_documento());
    existente.setAplica_a(datos.getAplica_a());
    existente.setObligatoriedad(datos.getObligatoriedad());
    existente.setDescripcion(datos.getDescripcion());

    // Guarda los cambios en la base de datos
    return documentoRepository.save(existente);
}
    public void eliminardocu(Integer id) {
        documentoRepository.deleteById(Integer.valueOf(id));
    }
}
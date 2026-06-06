package vehiculos_api.repository;

import vehiculos_api.model.excel_trayecto;
import org.springframework.data.jpa.repository.JpaRepository;

import org.springframework.data.jpa.repository.query.Procedure;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;



@Repository
public interface excel_trayecto_repository extends JpaRepository<excel_trayecto, Integer> {

@Procedure(procedureName = "CARGAR_TRAYECTO_EXCEL")
    void CARGAR_TRAYECTO_EXCEL(
        @Param("p_placa_vehiculo") String p_placa_vehiculo, 
        @Param("p_identificacion_persona") String p_identificacion_persona,
        @Param("p_codigo_ruta") String p_codigo_ruta, 
        @Param("p_ubicacion") String p_ubicacion, 
        @Param("p_orden_parada") String p_orden_parada, 
        @Param("p_latitud") String p_latitud, 
        @Param("p_longitud") String p_longitud, 
        @Param("p_login_usuario") String p_login_usuario, 
        @Param("idCargue") Double idCargue
    );

    @Procedure(procedureName = "VALIDAR_TRAYECTO_CARGUE")
    void VALIDAR_TRAYECTO_CARGUE(@Param("idCargue") Double idCargue);

    @Procedure(procedureName = "PROCESAR_TRAYECTO_EXCEL")
    void PROCESAR_TRAYECTO_EXCEL(@Param("idCargue") Double idCargue);


    
}
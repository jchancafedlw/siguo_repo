package gob.osinergmin.siguoweb.service;

import java.util.List;

import gob.osinergmin.siguoweb.dto.DetalleUnidadSupervisadaDTO;
import gob.osinergmin.siguoweb.dto.UnidadMedidaViewDTO;
import gob.osinergmin.siguoweb.dto.UsuarioViewDTO;

public interface DatosTecnicosTransporteService {

    public UnidadMedidaViewDTO obtenerUnidadMedida(Long idActividad);
    public void guardarDetalleUnidadSupervisada(DetalleUnidadSupervisadaDTO detalleUnidadSupervisadaDTO, UsuarioViewDTO usuario);
    public List<DetalleUnidadSupervisadaDTO> obtenerInformesTecnicos(Long idUnidadSupervisada, Long idActividad);
    public void actualizarDetalleUnidadSupervisada(DetalleUnidadSupervisadaDTO detalleUnidadSupervisadaDTO, UsuarioViewDTO usuario);
    public void eliminarDetalleUnidadSupervisada(Long idDetalleUnidadSupervisada);
    
}

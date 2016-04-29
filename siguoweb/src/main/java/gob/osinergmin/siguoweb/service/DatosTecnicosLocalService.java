package gob.osinergmin.siguoweb.service;

import gob.osinergmin.siguoweb.dto.CertificadoConformidadViewDTO;
import gob.osinergmin.siguoweb.dto.DetalleUnidadSupervisadaDTO;
import gob.osinergmin.siguoweb.dto.MarcaViewDTO;
import gob.osinergmin.siguoweb.dto.PlantaEnvasadoraViewDTO;
import gob.osinergmin.siguoweb.dto.ProductoUnidadSupervisadaDTO;
import gob.osinergmin.siguoweb.dto.ProductoViewDTO;
import gob.osinergmin.siguoweb.dto.UnidadMedidaViewDTO;
import gob.osinergmin.siguoweb.dto.UsuarioViewDTO;

import java.math.BigInteger;
import java.util.List;

public interface DatosTecnicosLocalService {

    public List<ProductoViewDTO> obtenerProductos(Long idActividad);
    public UnidadMedidaViewDTO obtenerUnidadMedida(Long idActividad);
    public void guardarDatosTecnicosLocal(List<ProductoViewDTO> listaProductos, BigInteger capacidad, Long idUnidadMedida, Long idUnidadSupervisada, UsuarioViewDTO usuario);
    public List<PlantaEnvasadoraViewDTO> obtenerPlantasEnvasadoras(String razonSocial);
    public MarcaViewDTO obtenerMarcar(Long idPlantaEnvasadora);
    public DetalleUnidadSupervisadaDTO obtenerDetalleUnidadSuper(Long idUnidadSupervisada);
    public CertificadoConformidadViewDTO guardarCertificadoConformidad(CertificadoConformidadViewDTO certificadoConformidadView, UsuarioViewDTO usuario);
    public List<CertificadoConformidadViewDTO> obtenerCertificadoConformidad(Long idUnidadSupervisada);
    public PlantaEnvasadoraViewDTO obtenerPlantaEnvasadora(Long idPlantaEnvasadora);
    public CertificadoConformidadViewDTO actualizarCertificadoConformidad(CertificadoConformidadViewDTO certificadoConformidadView, UsuarioViewDTO usuario);
    public void eliminarCertificadoConformidad(Long idCertificadoConformidad);
//    public void guardarDetalleUnidadSupervisada(DetalleUnidadSupervisadaDTO detalleUnidadSupervisadaDTO, UsuarioViewDTO usuario);
    
    public List<ProductoUnidadSupervisadaDTO> getListaProductoUnidadSupervisada(Long idUnidadSupervisada);
    public DetalleUnidadSupervisadaDTO getDetalleUnidadSupervisadaDTO(Long idUnidadSupervisada);
}

package gob.osinergmin.siguoweb.service;

import gob.osinergmin.mdicommon.domain.dto.BombaIncendioDTO;
import gob.osinergmin.siguoweb.dto.AlmacenamientoViewDTO;
import gob.osinergmin.siguoweb.dto.AudTrazabilidadDTO;
import gob.osinergmin.siguoweb.dto.CertificadoConformidadViewDTO;
import gob.osinergmin.siguoweb.dto.CompartimientoViewDTO;
import gob.osinergmin.siguoweb.dto.DetalleUnidadSupervisadaDTO;
import gob.osinergmin.siguoweb.dto.DocuUnidadSupervisadaViewDTO;
import gob.osinergmin.siguoweb.dto.DocumentoAdjuntoViewDTO;
import gob.osinergmin.siguoweb.dto.PlacaViewDTO;
import gob.osinergmin.siguoweb.dto.PolizaViewDTO;
import gob.osinergmin.siguoweb.dto.ProductoComercializacionDTO;
import gob.osinergmin.siguoweb.dto.RegistroHidrocarburoViewDTO;
import gob.osinergmin.siguoweb.dto.UnidadSupervisadaViewDTO;

import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

@Service
public interface TrazabilidadService {

    public List<PolizaViewDTO> obtenerPolizas(Long idUnidadSupervisada);
    
    public List<AudTrazabilidadDTO> obtenerTrazabilidaPoliza(Long idPoliza);
    
    public List<ProductoComercializacionDTO> obtenerProductosUnidadSupervisada(Long idUnidadSupervisada);
    
    public List<CertificadoConformidadViewDTO> obtenerCertificadosConformidad(Long idUnidadSupervisada);
    
    public List<AudTrazabilidadDTO> obtenerTrazabilidaCertificadoConformidad(Long idCertificadoConformidad);
    
    public List<AudTrazabilidadDTO> obtenerTrazabilidaProductosUnidadSupervisada(Long idUnidadSupervisada);
    
    public List<RegistroHidrocarburoViewDTO> obtenerRegistroHidrocarburos(Long idUnidadSupervisada);
    
    public List<AudTrazabilidadDTO> obtenerTrazabilidaRegistroHidrocarburo(Long idRegistroHidrocarburo);
    
    public List<DocuUnidadSupervisadaViewDTO> obtenerDocumentos(Long idUnidadSupervisada);
    
    public List<AudTrazabilidadDTO> obtenerTrazabilidaDocumentos(Long idUnidadSupervisada);
    
    public List<DocumentoAdjuntoViewDTO> obtenerDocumentosAdjuntos(Long idUnidadSupervisada);
    
    public List<AudTrazabilidadDTO> obtenerTrazabilidaDocumentosAdjuntos(Long idDocumentoAdjunto);
    
    public List<UnidadSupervisadaViewDTO> obtenerUnidadSupervisada(Long idUnidadSupervisada);
    
    public List<AudTrazabilidadDTO> obtenerTrazabilidaUnidadSupervisada(Long idUnidadSupervisada);
    
    public Map<String, Object> obtenerEmpresaSupervisada(Long idEmpresaSupervisada);

    public List<AudTrazabilidadDTO> obtenerTrazabilidaEmpresaSupervisada(Long idEmpresaSupervisada);

    public List<AudTrazabilidadDTO> obtenerTrazabilidaEmpresaContacto(Long idEmpresaContacto);

    public List<AudTrazabilidadDTO> obtenerTrazabilidaDireccionEmpresaSupervisada(Long idDireccion);
    
    public List<PlacaViewDTO> obtenerPlaca(Long idUnidadSupervisada);
    
    public List<AudTrazabilidadDTO> obtenerTrazabilidaPlaca(Long idPlaca);
    
    public List<DetalleUnidadSupervisadaDTO> obtenerDatosTecnicosTransporte(Long idUnidadSupervisada);

    public List<AudTrazabilidadDTO> obtenerTrazabilidaDatosTecnicosTransporte(Long idDetalleUnidadSupervisada);
    
    public List<AlmacenamientoViewDTO> obtenerAlmacenamiento(Long idUnidadSupervisada);

    public List<AudTrazabilidadDTO> obtenerTrazabilidaAlmacenamiento(Long idAlmacenamiento);
    
    public List<CompartimientoViewDTO> obtenerCompartimientos(Long idAlmacenamiento, Long idActividad);
    
    public List<AudTrazabilidadDTO> obtenerTrazabilidaCompartimiento(Long idCompartimiento);
    
    /* OSINE_SFS-598 - RSIS 24 - Inicio */
    public List<BombaIncendioDTO> obtenerBombaIncendio(Long idBombaIncendio);
    // YA NO SE USA
    /* OSINE_SFS-598 - RSIS 24 - Fin */

    
    
}

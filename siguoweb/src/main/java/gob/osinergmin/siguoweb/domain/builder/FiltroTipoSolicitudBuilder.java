package gob.osinergmin.siguoweb.domain.builder;

import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import gob.osinergmin.siguoweb.domain.FiltroSolicitudesNoAsoc;
import gob.osinergmin.siguoweb.domain.FiltroTipoSolInspMantLimpNoAsoc;
import gob.osinergmin.siguoweb.domain.FiltroTipoSolInspMantLimpXFueraPlazo;
import gob.osinergmin.siguoweb.domain.FiltroTipoSolicitudInspMantLimp;
import gob.osinergmin.siguoweb.domain.FiltroTipoSolicitudPhGnvGlp;
import gob.osinergmin.siguoweb.domain.FiltroTipoSolicitudXEstadoInspMantLimp;
import gob.osinergmin.siguoweb.domain.FiltroTipoSolicitudXEstadoPhGnvGlp;
import gob.osinergmin.siguoweb.domain.FiltroXFecInicioResultado;
import gob.osinergmin.siguoweb.domain.FiltroXFueraPlazo;
import gob.osinergmin.siguoweb.dto.FiltroInspMantLimpDTO;
import gob.osinergmin.siguoweb.service.impl.FiltroTipoSolicitudServiceImpl;



public class FiltroTipoSolicitudBuilder {
	private static final Logger LOG = LoggerFactory.getLogger(FiltroTipoSolicitudBuilder.class);

	// Tipo de solicitud: INSPECCION, MANTENIMIENTO Y LIMPIEZA
	public static List<FiltroInspMantLimpDTO> toFiltroXTipoSolInspMantLimpDto(List<FiltroTipoSolicitudInspMantLimp> lista) {
		  
		    FiltroInspMantLimpDTO registroDTO;
		    
	        List<FiltroInspMantLimpDTO> retorno = new ArrayList<FiltroInspMantLimpDTO>();
	        if (lista != null) {
	            for (FiltroTipoSolicitudInspMantLimp maestro : lista) {
	                registroDTO = FiltroXTipoSolInspMantLimp(maestro);
	                retorno.add(registroDTO);
	            }
	        }
	        
	        return retorno;
    } 
	
	public static FiltroInspMantLimpDTO FiltroXTipoSolInspMantLimp(FiltroTipoSolicitudInspMantLimp registro) {
		    
		    FiltroInspMantLimpDTO registroDTO = new FiltroInspMantLimpDTO();
		    
		    registroDTO.setIdUnidadSupervisada(registro.getIdUnidadSupervisada());
		    registroDTO.setActividadPadre(registro.getActividad()); 
		    registroDTO.setActividad(registro.getAgenteInstalacion());
		    registroDTO.setCodigoOsinergmin(registro.getCodigoOsinergmin());
		    registroDTO.setDireccion(registro.getDireccionOperativa());
		    registroDTO.setNombreUnidad(registro.getRazonSocial());
		    registroDTO.setNroRegistroHidrocarburo(registro.getRegistroHidrocarburo());
		    registroDTO.setRuc(registro.getRuc());
		    registroDTO.setDistrito(registro.getDistrito());
		    registroDTO.setProvincia(registro.getProvincia());
		    registroDTO.setDepartamento(registro.getDepartamento());
		    
   		    LOG.info("getIdUnidadSupervisada: "+registroDTO.getIdUnidadSupervisada());
   		    LOG.info("getActividadPadre: "+registroDTO.getActividadPadre());
   		    LOG.info("getActividad: "+registroDTO.getActividad());
   		    LOG.info("getCodigoOsinergmin: "+registroDTO.getCodigoOsinergmin());
   		    LOG.info("getDireccionOperativa: "+registroDTO.getDireccion());
   		    LOG.info("getNombreUnidad: "+registroDTO.getNombreUnidad());
   		    LOG.info("getNroRegistroHidrocarburo: "+registroDTO.getNroRegistroHidrocarburo());
   		    LOG.info("getRuc: "+registroDTO.getRuc());
   		    LOG.info("getDistrito: "+registroDTO.getDistrito());
   		    LOG.info("getProvincia: "+registroDTO.getProvincia());
   		    LOG.info("getDepartamento: "+registroDTO.getDepartamento());
   		    LOG.info("getEstado: "+registroDTO.getEstado());

	        return registroDTO;
	}
	
	// Tipo de solicitud por estado:INSPECCION, MANTENIMIENTO Y LIMPIEZA
	public static List<FiltroInspMantLimpDTO> toFiltroXEstadoTipoSolInspMantLimpDto(List<FiltroTipoSolicitudXEstadoInspMantLimp> lista) {
		  
	    FiltroInspMantLimpDTO registroDTO;
	    
        List<FiltroInspMantLimpDTO> retorno = new ArrayList<FiltroInspMantLimpDTO>();
        if (lista != null) {
            for (FiltroTipoSolicitudXEstadoInspMantLimp maestro : lista) {
                registroDTO = FiltroXTipoSolEstadoInspMantLimp(maestro);
                retorno.add(registroDTO);
            }
        }
        
        return retorno;
    } 

	
    public static FiltroInspMantLimpDTO FiltroXTipoSolEstadoInspMantLimp(FiltroTipoSolicitudXEstadoInspMantLimp registro) {
	    
	    FiltroInspMantLimpDTO registroDTO = new FiltroInspMantLimpDTO();
	    
	    registroDTO.setIdUnidadSupervisada(registro.getIdUnidadSupervisada());
	    registroDTO.setActividadPadre(registro.getActividad()); 
	    registroDTO.setActividad(registro.getAgenteInstalacion());
	    registroDTO.setCodigoOsinergmin(registro.getCodigoOsinergmin());
	    registroDTO.setDireccion(registro.getDireccionOperativa());
	    registroDTO.setNombreUnidad(registro.getRazonSocial());
	    registroDTO.setNroRegistroHidrocarburo(registro.getRegistroHidrocarburo());
	    registroDTO.setRuc(registro.getRuc());
	    registroDTO.setDistrito(registro.getDistrito());
	    registroDTO.setProvincia(registro.getProvincia());
	    registroDTO.setDepartamento(registro.getDepartamento());
	    registroDTO.setEstado(registro.getEstado());
	    
	    LOG.info("getIdUnidadSupervisada: "+registroDTO.getIdUnidadSupervisada());
	    LOG.info("getActividadPadre: "+registroDTO.getActividadPadre());
	    LOG.info("getActividad: "+registroDTO.getActividad());
	    LOG.info("getCodigoOsinergmin: "+registroDTO.getCodigoOsinergmin());
	    LOG.info("getDireccionOperativa: "+registroDTO.getDireccion());
	    LOG.info("getNombreUnidad: "+registroDTO.getNombreUnidad());
	    LOG.info("getNroRegistroHidrocarburo: "+registroDTO.getNroRegistroHidrocarburo());
	    LOG.info("getRuc: "+registroDTO.getRuc());
	    LOG.info("getDistrito: "+registroDTO.getDistrito());
	    LOG.info("getProvincia: "+registroDTO.getProvincia());
	    LOG.info("getDepartamento: "+registroDTO.getDepartamento());
	    LOG.info("getEstado: "+registroDTO.getEstado());

        return registroDTO;
    }
    
    // Tipo de solicitud: GNV, GLP y PRUEBA DE HERMETICIDAD
    public static List<FiltroInspMantLimpDTO> toFiltroXTipoSolPhGnvGlpDto(List<FiltroTipoSolicitudPhGnvGlp> lista) {
		  
	    FiltroInspMantLimpDTO registroDTO;
	    
        List<FiltroInspMantLimpDTO> retorno = new ArrayList<FiltroInspMantLimpDTO>();
        if (lista != null) {
            for (FiltroTipoSolicitudPhGnvGlp maestro : lista) {
                registroDTO = FiltroXTipoSolPhGnvGlp(maestro);
                retorno.add(registroDTO);
            }
        }
        
        return retorno;
    } 

    public static FiltroInspMantLimpDTO FiltroXTipoSolPhGnvGlp(FiltroTipoSolicitudPhGnvGlp registro) {
	    
	    FiltroInspMantLimpDTO registroDTO = new FiltroInspMantLimpDTO();
	    
	    registroDTO.setIdUnidadSupervisada(registro.getIdUnidadSupervisada());
	    registroDTO.setActividadPadre(registro.getActividad()); 
	    registroDTO.setActividad(registro.getAgenteInstalacion());
	    registroDTO.setCodigoOsinergmin(registro.getCodigoOsinergmin());
	    registroDTO.setDireccion(registro.getDireccionOperativa());
	    registroDTO.setNombreUnidad(registro.getRazonSocial());
	    registroDTO.setNroRegistroHidrocarburo(registro.getRegistroHidrocarburo());
	    registroDTO.setRuc(registro.getRuc());
	    registroDTO.setDistrito(registro.getDistrito());
	    registroDTO.setProvincia(registro.getProvincia());
	    registroDTO.setDepartamento(registro.getDepartamento());

	    LOG.info("getIdUnidadSupervisada: "+registroDTO.getIdUnidadSupervisada());
	    LOG.info("getActividadPadre: "+registroDTO.getActividadPadre());
	    LOG.info("getActividad: "+registroDTO.getActividad());
	    LOG.info("getCodigoOsinergmin: "+registroDTO.getCodigoOsinergmin());
	    LOG.info("getDireccionOperativa: "+registroDTO.getDireccion());
	    LOG.info("getNombreUnidad: "+registroDTO.getNombreUnidad());
	    LOG.info("getNroRegistroHidrocarburo: "+registroDTO.getNroRegistroHidrocarburo());
	    LOG.info("getRuc: "+registroDTO.getRuc());
	    LOG.info("getDistrito: "+registroDTO.getDistrito());
	    LOG.info("getProvincia: "+registroDTO.getProvincia());
	    LOG.info("getDepartamento: "+registroDTO.getDepartamento());
	    LOG.info("getEstado: "+registroDTO.getEstado());

        return registroDTO;
    }
    
    // Tipo de solicitud por estado: GNV, GLP y PRUEBA DE HERMETICIDAD
    public static List<FiltroInspMantLimpDTO> toFiltroXEstadoTipoSolDto(List<FiltroTipoSolicitudXEstadoPhGnvGlp> lista) {
		  
	    FiltroInspMantLimpDTO registroDTO;
	    
        List<FiltroInspMantLimpDTO> retorno = new ArrayList<FiltroInspMantLimpDTO>();
        if (lista != null) {
            for (FiltroTipoSolicitudXEstadoPhGnvGlp maestro : lista) {
                registroDTO = FiltroXTipoSolEstadoPhGnvGl(maestro);
                retorno.add(registroDTO);
            }
        }
        
        return retorno;
    } 

    public static FiltroInspMantLimpDTO FiltroXTipoSolEstadoPhGnvGl(FiltroTipoSolicitudXEstadoPhGnvGlp registro) {
	    
	    FiltroInspMantLimpDTO registroDTO = new FiltroInspMantLimpDTO();
	    
	    registroDTO.setIdUnidadSupervisada(registro.getIdUnidadSupervisada());
	    registroDTO.setActividadPadre(registro.getActividad()); 
	    registroDTO.setActividad(registro.getAgenteInstalacion());
	    registroDTO.setCodigoOsinergmin(registro.getCodigoOsinergmin());
	    registroDTO.setDireccion(registro.getDireccionOperativa());
	    registroDTO.setNombreUnidad(registro.getRazonSocial());
	    registroDTO.setNroRegistroHidrocarburo(registro.getRegistroHidrocarburo());
	    registroDTO.setRuc(registro.getRuc());
	    registroDTO.setDistrito(registro.getDistrito());
	    registroDTO.setProvincia(registro.getProvincia());
	    registroDTO.setDepartamento(registro.getDepartamento());
	    registroDTO.setEstado(registro.getEstado());
	    registroDTO.setTipoPrueba(registro.getTipoPrueba());
	    
	    LOG.info("getIdUnidadSupervisada: "+registroDTO.getIdUnidadSupervisada());
	    LOG.info("getActividadPadre: "+registroDTO.getActividadPadre());
	    LOG.info("getActividad: "+registroDTO.getActividad());
	    LOG.info("getCodigoOsinergmin: "+registroDTO.getCodigoOsinergmin());
	    LOG.info("getDireccionOperativa: "+registroDTO.getDireccion());
	    LOG.info("getNombreUnidad: "+registroDTO.getNombreUnidad());
	    LOG.info("getNroRegistroHidrocarburo: "+registroDTO.getNroRegistroHidrocarburo());
	    LOG.info("getRuc: "+registroDTO.getRuc());
	    LOG.info("getDistrito: "+registroDTO.getDistrito());
	    LOG.info("getProvincia: "+registroDTO.getProvincia());
	    LOG.info("getDepartamento: "+registroDTO.getDepartamento());
	    LOG.info("getEstado: "+registroDTO.getEstado());

        return registroDTO;
    }

    
    
 // Tipo de solicitud por fecha de inicio de resultado: REPRUEBA CILINDRO GNV y PRUEBA DE HERMETICIDAD
 	public static List<FiltroInspMantLimpDTO> toFiltroTipoSolXFecIniResultDto(List<FiltroXFecInicioResultado> lista) {
 		  
 		    FiltroInspMantLimpDTO registroDTO;
 		    
 	        List<FiltroInspMantLimpDTO> retorno = new ArrayList<FiltroInspMantLimpDTO>();
 	        if (lista != null) {
 	            for (FiltroXFecInicioResultado maestro : lista) {
 	                registroDTO = FiltroXfecIniResult(maestro);
 	                retorno.add(registroDTO);
 	            }
 	        }
 	        
 	        return retorno;
     } 
 	
 	public static FiltroInspMantLimpDTO FiltroXfecIniResult(FiltroXFecInicioResultado registro) {
 		    
 		    FiltroInspMantLimpDTO registroDTO = new FiltroInspMantLimpDTO();
 		    
 		    registroDTO.setIdUnidadSupervisada(registro.getIdUnidadSupervisada());
 		    registroDTO.setActividadPadre(registro.getActividad()); 
 		    registroDTO.setActividad(registro.getAgenteInstalacion());
 		    registroDTO.setCodigoOsinergmin(registro.getCodigoOsinergmin());
 		    registroDTO.setDireccion(registro.getDireccionOperativa());
 		    registroDTO.setNombreUnidad(registro.getRazonSocial());
 		    registroDTO.setNroRegistroHidrocarburo(registro.getRegistroHidrocarburo());
 		    registroDTO.setRuc(registro.getRuc());
 		    registroDTO.setDistrito(registro.getDistrito());
 		    registroDTO.setProvincia(registro.getProvincia());
 		    registroDTO.setDepartamento(registro.getDepartamento());
 		    
		    LOG.info("getIdUnidadSupervisada: "+registroDTO.getIdUnidadSupervisada());
		    LOG.info("getActividadPadre: "+registroDTO.getActividadPadre());
		    LOG.info("getActividad: "+registroDTO.getActividad());
		    LOG.info("getCodigoOsinergmin: "+registroDTO.getCodigoOsinergmin());
		    LOG.info("getDireccionOperativa: "+registroDTO.getDireccion());
		    LOG.info("getNombreUnidad: "+registroDTO.getNombreUnidad());
		    LOG.info("getNroRegistroHidrocarburo: "+registroDTO.getNroRegistroHidrocarburo());
		    LOG.info("getRuc: "+registroDTO.getRuc());
		    LOG.info("getDistrito: "+registroDTO.getDistrito());
		    LOG.info("getProvincia: "+registroDTO.getProvincia());
		    LOG.info("getDepartamento: "+registroDTO.getDepartamento());
		    LOG.info("getEstado: "+registroDTO.getEstado());

 	        return registroDTO;
 	}
 	
 	
 	// Tipo de Solicitud PH, GNV y GLP Fuera de plazo
    public static List<FiltroInspMantLimpDTO> toFiltroXFueraPlazoDto(List<FiltroXFueraPlazo> lista) {
		  
	    FiltroInspMantLimpDTO registroDTO;
	    
        List<FiltroInspMantLimpDTO> retorno = new ArrayList<FiltroInspMantLimpDTO>();
        if (lista != null) {
            for (FiltroXFueraPlazo maestro : lista) {
                registroDTO = FiltroXFueraPlazo(maestro);
                retorno.add(registroDTO);
            }
        }
        
        return retorno;
    } 

    public static FiltroInspMantLimpDTO FiltroXFueraPlazo(FiltroXFueraPlazo registro) {
	    
	    FiltroInspMantLimpDTO registroDTO = new FiltroInspMantLimpDTO();
	    
	    registroDTO.setIdUnidadSupervisada(registro.getIdUnidadSupervisada());
	    registroDTO.setActividadPadre(registro.getActividad()); 
	    registroDTO.setActividad(registro.getAgenteInstalacion());
	    registroDTO.setCodigoOsinergmin(registro.getCodigoOsinergmin());
	    registroDTO.setDireccion(registro.getDireccionOperativa());
	    registroDTO.setNombreUnidad(registro.getRazonSocial());
	    registroDTO.setNroRegistroHidrocarburo(registro.getRegistroHidrocarburo());
	    registroDTO.setRuc(registro.getRuc());
	    registroDTO.setDistrito(registro.getDistrito());
	    registroDTO.setProvincia(registro.getProvincia());
	    registroDTO.setDepartamento(registro.getDepartamento());
	    registroDTO.setTipoPrueba(registro.getTipoPrueba());
	    
	    LOG.info("getIdUnidadSupervisada: "+registroDTO.getIdUnidadSupervisada());
	    LOG.info("getActividadPadre: "+registroDTO.getActividadPadre());
	    LOG.info("getActividad: "+registroDTO.getActividad());
	    LOG.info("getCodigoOsinergmin: "+registroDTO.getCodigoOsinergmin());
	    LOG.info("getDireccionOperativa: "+registroDTO.getDireccion());
	    LOG.info("getNombreUnidad: "+registroDTO.getNombreUnidad());
	    LOG.info("getNroRegistroHidrocarburo: "+registroDTO.getNroRegistroHidrocarburo());
	    LOG.info("getRuc: "+registroDTO.getRuc());
	    LOG.info("getDistrito: "+registroDTO.getDistrito());
	    LOG.info("getProvincia: "+registroDTO.getProvincia());
	    LOG.info("getDepartamento: "+registroDTO.getDepartamento());
	    LOG.info("getEstado: "+registroDTO.getEstado());

        return registroDTO;
    }
    
    // Tipo de Solicitud PH, GNV y GLP Sin Solicitud Asociada
    public static List<FiltroInspMantLimpDTO> toFiltroSolicitudesNoAsocDto(List<FiltroSolicitudesNoAsoc> lista) {
		  
	    FiltroInspMantLimpDTO registroDTO;
	    
        List<FiltroInspMantLimpDTO> retorno = new ArrayList<FiltroInspMantLimpDTO>();
        if (lista != null) {
            for (FiltroSolicitudesNoAsoc maestro : lista) {
                registroDTO = FiltroSolNoAsoc(maestro);
                retorno.add(registroDTO);
            }
        }
        
        return retorno;
    } 

    public static FiltroInspMantLimpDTO FiltroSolNoAsoc(FiltroSolicitudesNoAsoc registro) {
	    
	    FiltroInspMantLimpDTO registroDTO = new FiltroInspMantLimpDTO();
	    
	    registroDTO.setIdUnidadSupervisada(registro.getIdUnidadSupervisada());
	    registroDTO.setActividadPadre(registro.getActividad()); 
	    registroDTO.setActividad(registro.getAgenteInstalacion());
	    registroDTO.setCodigoOsinergmin(registro.getCodigoOsinergmin());
	    registroDTO.setDireccion(registro.getDireccionOperativa());
	    registroDTO.setNombreUnidad(registro.getRazonSocial());
	    registroDTO.setNroRegistroHidrocarburo(registro.getRegistroHidrocarburo());
	    registroDTO.setRuc(registro.getRuc());
	    registroDTO.setDistrito(registro.getDistrito());
	    registroDTO.setProvincia(registro.getProvincia());
	    registroDTO.setDepartamento(registro.getDepartamento());
	    registroDTO.setTipoPrueba(registro.getTipoPrueba());

	    LOG.info("getIdUnidadSupervisada: "+registroDTO.getIdUnidadSupervisada());
	    LOG.info("getActividadPadre: "+registroDTO.getActividadPadre());
	    LOG.info("getActividad: "+registroDTO.getActividad());
	    LOG.info("getCodigoOsinergmin: "+registroDTO.getCodigoOsinergmin());
	    LOG.info("getDireccionOperativa: "+registroDTO.getDireccion());
	    LOG.info("getNombreUnidad: "+registroDTO.getNombreUnidad());
	    LOG.info("getNroRegistroHidrocarburo: "+registroDTO.getNroRegistroHidrocarburo());
	    LOG.info("getRuc: "+registroDTO.getRuc());
	    LOG.info("getDistrito: "+registroDTO.getDistrito());
	    LOG.info("getProvincia: "+registroDTO.getProvincia());
	    LOG.info("getDepartamento: "+registroDTO.getDepartamento());
	    LOG.info("getEstado: "+registroDTO.getEstado());

        return registroDTO;
    }
    
    // Tipo de solicitud IML Fuera de plazo
    public static List<FiltroInspMantLimpDTO> toFiltroTipoSolInspMantLimpDto(List<FiltroTipoSolInspMantLimpXFueraPlazo> lista) {
		  
	    FiltroInspMantLimpDTO registroDTO;
	    
        List<FiltroInspMantLimpDTO> retorno = new ArrayList<FiltroInspMantLimpDTO>();
        if (lista != null) {
            for (FiltroTipoSolInspMantLimpXFueraPlazo maestro : lista) {
                registroDTO = FiltroTipoSolInspMantLimpXFueraPlazo(maestro);
                retorno.add(registroDTO);
            }
        }
        
        return retorno;
    } 

    public static FiltroInspMantLimpDTO FiltroTipoSolInspMantLimpXFueraPlazo(FiltroTipoSolInspMantLimpXFueraPlazo registro) {
	    
	    FiltroInspMantLimpDTO registroDTO = new FiltroInspMantLimpDTO();
	    
	    registroDTO.setIdUnidadSupervisada(registro.getIdUnidadSupervisada());
	    registroDTO.setActividadPadre(registro.getActividad()); 
	    registroDTO.setActividad(registro.getAgenteInstalacion());
	    registroDTO.setCodigoOsinergmin(registro.getCodigoOsinergmin());
	    registroDTO.setDireccion(registro.getDireccionOperativa());
	    registroDTO.setNombreUnidad(registro.getRazonSocial());
	    registroDTO.setNroRegistroHidrocarburo(registro.getRegistroHidrocarburo());
	    registroDTO.setRuc(registro.getRuc());
	    registroDTO.setDistrito(registro.getDistrito());
	    registroDTO.setProvincia(registro.getProvincia());
	    registroDTO.setDepartamento(registro.getDepartamento());
	    
	    LOG.info("getIdUnidadSupervisada: "+registroDTO.getIdUnidadSupervisada());
	    LOG.info("getActividadPadre: "+registroDTO.getActividadPadre());
	    LOG.info("getActividad: "+registroDTO.getActividad());
	    LOG.info("getCodigoOsinergmin: "+registroDTO.getCodigoOsinergmin());
	    LOG.info("getDireccionOperativa: "+registroDTO.getDireccion());
	    LOG.info("getNombreUnidad: "+registroDTO.getNombreUnidad());
	    LOG.info("getNroRegistroHidrocarburo: "+registroDTO.getNroRegistroHidrocarburo());
	    LOG.info("getRuc: "+registroDTO.getRuc());
	    LOG.info("getDistrito: "+registroDTO.getDistrito());
	    LOG.info("getProvincia: "+registroDTO.getProvincia());
	    LOG.info("getDepartamento: "+registroDTO.getDepartamento());
	    LOG.info("getEstado: "+registroDTO.getEstado());

        return registroDTO;
    }
    
 // Tipo de Solicitud IML Sin Solicitud Asociada
    public static List<FiltroInspMantLimpDTO> toFiltroTipoSolInspMantLimpNoAsocDto(List<FiltroTipoSolInspMantLimpNoAsoc> lista) {
		  
	    FiltroInspMantLimpDTO registroDTO;
	    
        List<FiltroInspMantLimpDTO> retorno = new ArrayList<FiltroInspMantLimpDTO>();
        if (lista != null) {
            for (FiltroTipoSolInspMantLimpNoAsoc maestro : lista) {
                registroDTO = FiltroTipoSolInspMantLimpNoAsoc(maestro);
                retorno.add(registroDTO);
            }
        }
        
        return retorno;
    } 

    public static FiltroInspMantLimpDTO FiltroTipoSolInspMantLimpNoAsoc(FiltroTipoSolInspMantLimpNoAsoc registro) {
	    
	    FiltroInspMantLimpDTO registroDTO = new FiltroInspMantLimpDTO();
	    
	    registroDTO.setIdUnidadSupervisada(registro.getIdUnidadSupervisada());
	    registroDTO.setActividadPadre(registro.getActividad()); 
	    registroDTO.setActividad(registro.getAgenteInstalacion());
	    registroDTO.setCodigoOsinergmin(registro.getCodigoOsinergmin());
	    registroDTO.setDireccion(registro.getDireccionOperativa());
	    registroDTO.setNombreUnidad(registro.getRazonSocial());
	    registroDTO.setNroRegistroHidrocarburo(registro.getRegistroHidrocarburo());
	    registroDTO.setRuc(registro.getRuc());
	    registroDTO.setDistrito(registro.getDistrito());
	    registroDTO.setProvincia(registro.getProvincia());
	    registroDTO.setDepartamento(registro.getDepartamento());

	    LOG.info("getIdUnidadSupervisada: "+registroDTO.getIdUnidadSupervisada());
	    LOG.info("getActividadPadre: "+registroDTO.getActividadPadre());
	    LOG.info("getActividad: "+registroDTO.getActividad());
	    LOG.info("getCodigoOsinergmin: "+registroDTO.getCodigoOsinergmin());
	    LOG.info("getDireccionOperativa: "+registroDTO.getDireccion());
	    LOG.info("getNombreUnidad: "+registroDTO.getNombreUnidad());
	    LOG.info("getNroRegistroHidrocarburo: "+registroDTO.getNroRegistroHidrocarburo());
	    LOG.info("getRuc: "+registroDTO.getRuc());
	    LOG.info("getDistrito: "+registroDTO.getDistrito());
	    LOG.info("getProvincia: "+registroDTO.getProvincia());
	    LOG.info("getDepartamento: "+registroDTO.getDepartamento());
	    LOG.info("getEstado: "+registroDTO.getEstado());

        return registroDTO;
    }
    
 // Tipo de solicitud: GNV, GLP y PRUEBA DE HERMETICIDAD con filtro fecha de
    public static List<FiltroInspMantLimpDTO> toFiltroXFechaResultadoDto(List<FiltroXFecInicioResultado> lista) {
		  
	    FiltroInspMantLimpDTO registroDTO;
	    
        List<FiltroInspMantLimpDTO> retorno = new ArrayList<FiltroInspMantLimpDTO>();
        if (lista != null) {
            for (FiltroXFecInicioResultado maestro : lista) {
                registroDTO = FiltroXFechaResultado(maestro);
                retorno.add(registroDTO);
            }
        }
        
        return retorno;
    } 

    public static FiltroInspMantLimpDTO FiltroXFechaResultado(FiltroXFecInicioResultado registro) {
	    
	    FiltroInspMantLimpDTO registroDTO = new FiltroInspMantLimpDTO();
	    
	    registroDTO.setIdUnidadSupervisada(registro.getIdUnidadSupervisada());
	    registroDTO.setActividadPadre(registro.getActividad()); 
	    registroDTO.setActividad(registro.getAgenteInstalacion());
	    registroDTO.setCodigoOsinergmin(registro.getCodigoOsinergmin());
	    registroDTO.setDireccion(registro.getDireccionOperativa());
	    registroDTO.setNombreUnidad(registro.getRazonSocial());
	    registroDTO.setNroRegistroHidrocarburo(registro.getRegistroHidrocarburo());
	    registroDTO.setRuc(registro.getRuc());
	    registroDTO.setDistrito(registro.getDistrito());
	    registroDTO.setProvincia(registro.getProvincia());
	    registroDTO.setDepartamento(registro.getDepartamento());

	    LOG.info("getIdUnidadSupervisada: "+registroDTO.getIdUnidadSupervisada());
	    LOG.info("getActividadPadre: "+registroDTO.getActividadPadre());
	    LOG.info("getActividad: "+registroDTO.getActividad());
	    LOG.info("getCodigoOsinergmin: "+registroDTO.getCodigoOsinergmin());
	    LOG.info("getDireccionOperativa: "+registroDTO.getDireccion());
	    LOG.info("getNombreUnidad: "+registroDTO.getNombreUnidad());
	    LOG.info("getNroRegistroHidrocarburo: "+registroDTO.getNroRegistroHidrocarburo());
	    LOG.info("getRuc: "+registroDTO.getRuc());
	    LOG.info("getDistrito: "+registroDTO.getDistrito());
	    LOG.info("getProvincia: "+registroDTO.getProvincia());
	    LOG.info("getDepartamento: "+registroDTO.getDepartamento());
	    LOG.info("getEstado: "+registroDTO.getEstado());

        return registroDTO;
    }
    
    public static List<FiltroInspMantLimpDTO> distinct(List<FiltroInspMantLimpDTO> dataList) {
    	List<FiltroInspMantLimpDTO> result = new ArrayList<FiltroInspMantLimpDTO>();
    	for( FiltroInspMantLimpDTO d: dataList ){
    		boolean exists = false;
    		for( FiltroInspMantLimpDTO r: result ){
    			if( d.getString().equals(r.getString()) ){
    				exists = true; 
    				break;
    			}
    		}
    		if( !exists ){
    			result.add(d);
    		}
    	}
    	return result;
    }
}

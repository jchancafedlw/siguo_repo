package gob.osinergmin.siguoweb.service.business;

import gob.osinergmin.mdicommon.domain.dto.MaestroColumnaDTO;
import gob.osinergmin.siguoweb.dto.TanqueAccesorioDTO;
import gob.osinergmin.siguoweb.dto.TanqueEquipamientoDTO;
import gob.osinergmin.siguoweb.dto.TanqueGlpAccesorioConfigDTO;
import gob.osinergmin.siguoweb.dto.TanqueGlpConfigDTO;
import gob.osinergmin.siguoweb.service.MaestroColumnaServiceNeg;
import gob.osinergmin.siguoweb.service.TanqueGlpPlantaEnvasadoraService;
import gob.osinergmin.siguoweb.util.Constantes;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.inject.Inject;

import org.apache.commons.lang.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

@Service
public class TanqueGlpPlantaEnvConfigBusiness{
    
    @Inject
    private MaestroColumnaServiceNeg maestroColumnaServiceNeg;
    @Inject
    private TanqueGlpPlantaEnvasadoraService tanqueGlpService;
  
    private static Map<String, Object> ENTRADA_VAPOR = null;
    private static Map<String, Object> SALIDA_VAPOR = null;
    private static Map<String, Object> ENTRADA_LIQUIDO = null;
    private static Map<String, Object> SALIDA_LIQUIDO = null;
    private static Map<String, Object> ENTRADA_SALIDA_LIQUIDO = null;
    private static Map<String, Object> ENTRADA_SALIDA_VAPOR = null;
    
    static{
    	ENTRADA_VAPOR = new HashMap<String, Object>();
    	ENTRADA_VAPOR.put("VCH+VC", getCombinacion("V\u00c1LVULA CHECK + V\u00c1LVULA DE CIERRE POSITIVO", new String[]{Constantes.ACCESORIO_TANQUE_GLP_PLANTA_ENV_VALVULA_CHECK, Constantes.ACCESORIO_TANQUE_GLP_PLANTA_ENV_VALVULA_CIERRE_POSITIVO}));
    	ENTRADA_VAPOR.put("VEF+VC", getCombinacion("V\u00c1LVULA DE EXCESO DE FLUJO + V\u00c1LVULA DE CIERRE POSITIVO", new String[]{Constantes.ACCESORIO_TANQUE_GLP_PLANTA_ENV_VALVULA_EXCESO_FLUJO, Constantes.ACCESORIO_TANQUE_GLP_PLANTA_ENV_VALVULA_CIERRE_POSITIVO}));
    	ENTRADA_VAPOR.put("VI+VC", getCombinacion("V\u00c1LVULA INTERNA + V\u00c1LVULA DE CIERRE POSITIVO", new String[]{Constantes.ACCESORIO_TANQUE_GLP_PLANTA_ENV_VALVULA_INTERNA, Constantes.ACCESORIO_TANQUE_GLP_PLANTA_ENV_VALVULA_CIERRE_POSITIVO}));
    
    	SALIDA_VAPOR = new HashMap<String, Object>();
    	SALIDA_VAPOR.put("VEF+VC", getCombinacion("V\u00c1LVULA DE EXCESO DE FLUJO + V\u00c1LVULA DE CIERRE POSITIVO", new String[]{Constantes.ACCESORIO_TANQUE_GLP_PLANTA_ENV_VALVULA_EXCESO_FLUJO, Constantes.ACCESORIO_TANQUE_GLP_PLANTA_ENV_VALVULA_CIERRE_POSITIVO}));
    	SALIDA_VAPOR.put("VI+VC", getCombinacion("V\u00c1LVULA INTERNA + V\u00c1LVULA DE CIERRE POSITIVO", new String[]{Constantes.ACCESORIO_TANQUE_GLP_PLANTA_ENV_VALVULA_INTERNA, Constantes.ACCESORIO_TANQUE_GLP_PLANTA_ENV_VALVULA_CIERRE_POSITIVO}));
        
    	ENTRADA_LIQUIDO = new HashMap<String, Object>();
    	ENTRADA_LIQUIDO.put("VCH+VC", getCombinacion("V\u00c1LVULA CHECK + V\u00c1LVULA DE CIERRE POSITIVO", new String[]{Constantes.ACCESORIO_TANQUE_GLP_PLANTA_ENV_VALVULA_CHECK, Constantes.ACCESORIO_TANQUE_GLP_PLANTA_ENV_VALVULA_CIERRE_POSITIVO}));
    	ENTRADA_LIQUIDO.put("VI+VC", getCombinacion("V\u00c1LVULA INTERNA + V\u00c1LVULA DE CIERRE POSITIVO", new String[]{Constantes.ACCESORIO_TANQUE_GLP_PLANTA_ENV_VALVULA_INTERNA, Constantes.ACCESORIO_TANQUE_GLP_PLANTA_ENV_VALVULA_CIERRE_POSITIVO}));
    	ENTRADA_LIQUIDO.put("VEF+ESV+VC", getCombinacion("V\u00c1LVULA DE EXCESO DE FLUJO + V\u00c1LVULA DE CIERRE DE EMERGENCIA + V\u00c1LVULA DE CIERRE POSITIVO", new String[]{Constantes.ACCESORIO_TANQUE_GLP_PLANTA_ENV_VALVULA_EXCESO_FLUJO, Constantes.ACCESORIO_TANQUE_GLP_PLANTA_ENV_VALVULA_CIERRE_EMERGENCIA, Constantes.ACCESORIO_TANQUE_GLP_PLANTA_ENV_VALVULA_CIERRE_POSITIVO}));
    	ENTRADA_LIQUIDO.put("VEF+VCH++VC", getCombinacion("V\u00c1LVULA DE EXCESO DE FLUJO + V\u00c1LVULA CHECK + V\u00c1LVULA DE CIERRE POSITIVO", new String[]{Constantes.ACCESORIO_TANQUE_GLP_PLANTA_ENV_VALVULA_EXCESO_FLUJO, Constantes.ACCESORIO_TANQUE_GLP_PLANTA_ENV_VALVULA_CHECK, Constantes.ACCESORIO_TANQUE_GLP_PLANTA_ENV_VALVULA_CIERRE_POSITIVO}));
    	
    	SALIDA_LIQUIDO = new HashMap<String, Object>();
    	SALIDA_LIQUIDO.put("VI+VC", getCombinacion("V\u00c1LVULA INTERNA + V\u00c1LVULA DE CIERRE POSITIVO", new String[]{Constantes.ACCESORIO_TANQUE_GLP_PLANTA_ENV_VALVULA_INTERNA, Constantes.ACCESORIO_TANQUE_GLP_PLANTA_ENV_VALVULA_CIERRE_POSITIVO}));
    	SALIDA_LIQUIDO.put("VEF+VC+ESV", getCombinacion("V\u00c1LVULA DE EXCESO DE FLUJO + V\u00c1LVULA DE CIERRE POSITIVO + V\u00c1LVULA DE CIERRE DE EMERGENCIA", new String[]{Constantes.ACCESORIO_TANQUE_GLP_PLANTA_ENV_VALVULA_EXCESO_FLUJO, Constantes.ACCESORIO_TANQUE_GLP_PLANTA_ENV_VALVULA_CIERRE_POSITIVO, Constantes.ACCESORIO_TANQUE_GLP_PLANTA_ENV_VALVULA_CIERRE_EMERGENCIA}));
    	
    	ENTRADA_SALIDA_VAPOR = new HashMap<String, Object>();
    	ENTRADA_SALIDA_VAPOR.put("VCH+VC", getCombinacion("V\u00c1LVULA CHECK + V\u00c1LVULA DE CIERRE POSITIVO", new String[]{Constantes.ACCESORIO_TANQUE_GLP_PLANTA_ENV_VALVULA_CHECK, Constantes.ACCESORIO_TANQUE_GLP_PLANTA_ENV_VALVULA_CIERRE_POSITIVO}));
    	ENTRADA_SALIDA_VAPOR.put("VEF+VC", getCombinacion("V\u00c1LVULA DE EXCESO DE FLUJO + V\u00c1LVULA DE CIERRE POSITIVO", new String[]{Constantes.ACCESORIO_TANQUE_GLP_PLANTA_ENV_VALVULA_EXCESO_FLUJO, Constantes.ACCESORIO_TANQUE_GLP_PLANTA_ENV_VALVULA_CIERRE_POSITIVO}));
    	ENTRADA_SALIDA_VAPOR.put("VI+VC", getCombinacion("V\u00c1LVULA INTERNA + V\u00c1LVULA DE CIERRE POSITIVO", new String[]{Constantes.ACCESORIO_TANQUE_GLP_PLANTA_ENV_VALVULA_INTERNA, Constantes.ACCESORIO_TANQUE_GLP_PLANTA_ENV_VALVULA_CIERRE_POSITIVO}));
    	
    	ENTRADA_SALIDA_LIQUIDO = new HashMap<String, Object>();
    	ENTRADA_SALIDA_LIQUIDO.put("VCH+VC", getCombinacion("V\u00c1LVULA CHECK + V\u00c1LVULA DE CIERRE POSITIVO", new String[]{Constantes.ACCESORIO_TANQUE_GLP_PLANTA_ENV_VALVULA_CHECK, Constantes.ACCESORIO_TANQUE_GLP_PLANTA_ENV_VALVULA_CIERRE_POSITIVO}));
    	ENTRADA_SALIDA_LIQUIDO.put("VI+VC", getCombinacion("V\u00c1LVULA INTERNA + V\u00c1LVULA DE CIERRE POSITIVO", new String[]{Constantes.ACCESORIO_TANQUE_GLP_PLANTA_ENV_VALVULA_INTERNA, Constantes.ACCESORIO_TANQUE_GLP_PLANTA_ENV_VALVULA_CIERRE_POSITIVO}));
    	ENTRADA_SALIDA_LIQUIDO.put("VEF+ESV+VC", getCombinacion("V\u00c1LVULA DE EXCESO DE FLUJO + V\u00c1LVULA DE CIERRE DE EMERGENCIA + V\u00c1LVULA DE CIERRE POSITIVO", new String[]{Constantes.ACCESORIO_TANQUE_GLP_PLANTA_ENV_VALVULA_EXCESO_FLUJO, Constantes.ACCESORIO_TANQUE_GLP_PLANTA_ENV_VALVULA_CIERRE_EMERGENCIA, Constantes.ACCESORIO_TANQUE_GLP_PLANTA_ENV_VALVULA_CIERRE_POSITIVO}));
    	ENTRADA_SALIDA_LIQUIDO.put("VEF+VCH++VC", getCombinacion("V\u00c1LVULA DE EXCESO DE FLUJO + V\u00c1LVULA CHECK + V\u00c1LVULA DE CIERRE POSITIVO", new String[]{Constantes.ACCESORIO_TANQUE_GLP_PLANTA_ENV_VALVULA_EXCESO_FLUJO, Constantes.ACCESORIO_TANQUE_GLP_PLANTA_ENV_VALVULA_CHECK, Constantes.ACCESORIO_TANQUE_GLP_PLANTA_ENV_VALVULA_CIERRE_POSITIVO}));
    }
    
    private static List<TanqueGlpConfigDTO> CONFIG_TIPO_EQUIPAMIENTO = null;
    private static List<TanqueGlpAccesorioConfigDTO> CONFIG_SUBACCESORIOS = null;
    
    static{
    	CONFIG_TIPO_EQUIPAMIENTO = new ArrayList<TanqueGlpConfigDTO>();
    	CONFIG_TIPO_EQUIPAMIENTO.add(getConfigEquipamiento(Constantes.EQUIPAMIENTO_TANQUE_GLP_PLANTA_ENV_MEDIDOR_FIJO, false, 1, null));
    	CONFIG_TIPO_EQUIPAMIENTO.add(getConfigEquipamiento(Constantes.EQUIPAMIENTO_TANQUE_GLP_PLANTA_ENV_MEDIDOR_VARIABLE, false, 1, null));
    	CONFIG_TIPO_EQUIPAMIENTO.add(getConfigEquipamiento(Constantes.EQUIPAMIENTO_TANQUE_GLP_PLANTA_ENV_TERMOMETRO, false, 1, null));
    	CONFIG_TIPO_EQUIPAMIENTO.add(getConfigEquipamiento(Constantes.EQUIPAMIENTO_TANQUE_GLP_PLANTA_ENV_MANOMETRO_CALIBRADO, true, 2, null));
    	CONFIG_TIPO_EQUIPAMIENTO.add(getConfigEquipamiento(Constantes.EQUIPAMIENTO_TANQUE_GLP_PLANTA_ENV_VALVULA_SEGURIDAD, true, -1, null));
    	CONFIG_TIPO_EQUIPAMIENTO.add(getConfigEquipamiento(Constantes.EQUIPAMIENTO_TANQUE_GLP_PLANTA_ENV_ENTRADA_VAPOR, true, -1, ENTRADA_VAPOR));
    	CONFIG_TIPO_EQUIPAMIENTO.add(getConfigEquipamiento(Constantes.EQUIPAMIENTO_TANQUE_GLP_PLANTA_ENV_SALIDA_VAPOR, true, -1, SALIDA_VAPOR));
    	CONFIG_TIPO_EQUIPAMIENTO.add(getConfigEquipamiento(Constantes.EQUIPAMIENTO_TANQUE_GLP_PLANTA_ENV_ENTRADA_LIQUIDO, true, -1, ENTRADA_LIQUIDO));
    	CONFIG_TIPO_EQUIPAMIENTO.add(getConfigEquipamiento(Constantes.EQUIPAMIENTO_TANQUE_GLP_PLANTA_ENV_SALIDA_LIQUIDO, true, -1, SALIDA_LIQUIDO));
    	CONFIG_TIPO_EQUIPAMIENTO.add(getConfigEquipamiento(Constantes.EQUIPAMIENTO_TANQUE_GLP_PLANTA_ENV_ENTRADA_SALIDA_VAPOR, true, -1, ENTRADA_SALIDA_VAPOR));
    	CONFIG_TIPO_EQUIPAMIENTO.add(getConfigEquipamiento(Constantes.EQUIPAMIENTO_TANQUE_GLP_PLANTA_ENV_ENTRADA_SALIDA_LIQUIDO, true, -1, ENTRADA_SALIDA_LIQUIDO));

    	CONFIG_SUBACCESORIOS = new ArrayList<TanqueGlpAccesorioConfigDTO>();
    	CONFIG_SUBACCESORIOS.add(getConfigSubaccesorio(Constantes.EQUIPAMIENTO_TANQUE_GLP_PLANTA_ENV_MEDIDOR_FIJO, false, false, false));
    	CONFIG_SUBACCESORIOS.add(getConfigSubaccesorio(Constantes.EQUIPAMIENTO_TANQUE_GLP_PLANTA_ENV_MEDIDOR_VARIABLE, false, false, true));
    	CONFIG_SUBACCESORIOS.add(getConfigSubaccesorio(Constantes.EQUIPAMIENTO_TANQUE_GLP_PLANTA_ENV_TERMOMETRO, false, false, false));
    	CONFIG_SUBACCESORIOS.add(getConfigSubaccesorio(Constantes.EQUIPAMIENTO_TANQUE_GLP_PLANTA_ENV_MANOMETRO_CALIBRADO, false, false, true));
    	CONFIG_SUBACCESORIOS.add(getConfigSubaccesorio(Constantes.EQUIPAMIENTO_TANQUE_GLP_PLANTA_ENV_VALVULA_SEGURIDAD, false, true, true));
    	CONFIG_SUBACCESORIOS.add(getConfigSubaccesorio(Constantes.ACCESORIO_TANQUE_GLP_PLANTA_ENV_VALVULA_INTERNA, false, true, true));
    	CONFIG_SUBACCESORIOS.add(getConfigSubaccesorio(Constantes.ACCESORIO_TANQUE_GLP_PLANTA_ENV_VALVULA_CIERRE_POSITIVO, false, false, true));
    	CONFIG_SUBACCESORIOS.add(getConfigSubaccesorio(Constantes.ACCESORIO_TANQUE_GLP_PLANTA_ENV_VALVULA_EXCESO_FLUJO, false, false, true));
    	CONFIG_SUBACCESORIOS.add(getConfigSubaccesorio(Constantes.ACCESORIO_TANQUE_GLP_PLANTA_ENV_VALVULA_CHECK, false, false, true));
    	CONFIG_SUBACCESORIOS.add(getConfigSubaccesorio(Constantes.ACCESORIO_TANQUE_GLP_PLANTA_ENV_VALVULA_CIERRE_EMERGENCIA, false, false, true));
    };
    
    public static boolean hasCombinacion(String codigoEquipamiento){
    	boolean result = false;
    	for( TanqueGlpConfigDTO c: CONFIG_TIPO_EQUIPAMIENTO ){
    		if( !c.getIdConfig().equalsIgnoreCase(codigoEquipamiento) ){
    			continue;
    		}
    		result = c.isFlagCombinaciones();
    		break;
    	}
    	return result;
    }
    
    /**
     * El maximo de Accesorios permitidos igual a -1 indica que no tiene limite
     */
    private static TanqueGlpConfigDTO getConfigEquipamiento(String idConfig, boolean flagMultiple, int maximoAccesoriosPermitidos, Map<String, Object> combinaciones){
    	TanqueGlpConfigDTO config = new TanqueGlpConfigDTO();
    	config.setIdConfig(idConfig);
    	config.setFlagMultiple(flagMultiple);
    	config.setMaximoAccesoriosPermitidos(maximoAccesoriosPermitidos);
    	config.setFlagCombinaciones((combinaciones != null));
    	config.setCombinaciones(combinaciones);
    	return config;
    }

    private static TanqueGlpAccesorioConfigDTO getConfigSubaccesorio(String idConfig, boolean serieRequerido, boolean mesAnioRequerido, boolean adjuntoRequerido){
		TanqueGlpAccesorioConfigDTO config = new TanqueGlpAccesorioConfigDTO();
		config.setIdConfig(idConfig);
		config.setNumeroSerieRequerido(serieRequerido);
		config.setMesAnioRequerido(mesAnioRequerido);
		config.setAdjuntoRequerido(adjuntoRequerido);
		return config;
    }

    private static Map<String, Object> getCombinacion(String label, String[] subaccesorios){
    	Map<String, Object> map = new HashMap<String, Object>();
    	map.put("LABEL", label);
    	map.put("SUBACCESORIOS", subaccesorios);
    	return map;    
    }

    private TanqueGlpAccesorioConfigDTO getConfigBySubaccesorioEquipamiento(String subaccesorio){
    	for( TanqueGlpAccesorioConfigDTO s: CONFIG_SUBACCESORIOS ){
    		if( s.getIdConfig().equalsIgnoreCase(subaccesorio) ){
    			TanqueGlpAccesorioConfigDTO config = new TanqueGlpAccesorioConfigDTO();
    			BeanUtils.copyProperties(s, config);
    			return config;
    		}
    	}
    	return null;
    }
    
    public TanqueGlpConfigDTO getConfigByTipoEquipamiento(Long idTipoEquipamiento) throws Exception{
    	MaestroColumnaDTO tipoEquipamiento = maestroColumnaServiceNeg.obtenerDatoGenerico(idTipoEquipamiento);
    	
    	String codigoEquipamiento = tipoEquipamiento.getCodigo();
    	TanqueGlpConfigDTO result = null;
		
    	for( TanqueGlpConfigDTO c: CONFIG_TIPO_EQUIPAMIENTO ){
    		if( !c.getIdConfig().equalsIgnoreCase(codigoEquipamiento) ){
    			continue;
    		}

    		result = c.copy();

			MaestroColumnaDTO maestroColumnaDTO = getMaestroColumna(Constantes.DOMINIO_EQUIPAMIENTO_TANQUE_GLP_PLANT_ENV, codigoEquipamiento);
			result.setIdTipoEquipamiento(maestroColumnaDTO.getIdMaestroColumna());
			result.setTipoEquipamiento(maestroColumnaDTO.getDescripcion());
			result.setCodigoTipoEquipamiento(maestroColumnaDTO.getCodigo());
			
			if( result.isFlagCombinaciones() ){
				break;
			}

			TanqueGlpAccesorioConfigDTO subAccesorioConfig = getConfigBySubaccesorioEquipamiento(codigoEquipamiento);
			subAccesorioConfig.setIdAccesorio(maestroColumnaDTO.getIdMaestroColumna());
			subAccesorioConfig.setAccesorio(maestroColumnaDTO.getDescripcion());
			result.addAccesorioConfig(subAccesorioConfig);
			break;
    	}
    	return result;
    }
     
    public TanqueGlpConfigDTO getConfigByTipoEquipamiento(Long idTipoEquipamiento, String combinacionValvula) throws Exception{
    	TanqueGlpConfigDTO configEquipamientoPadre = getConfigByTipoEquipamiento(idTipoEquipamiento);
    	if( StringUtils.isBlank(combinacionValvula) ){
	    	return configEquipamientoPadre;
    	}
    	
		Map<String, Object> combinaciones = configEquipamientoPadre.getCombinaciones();
		Map<String, Object> combinacion = (Map<String, Object>) combinaciones.get(combinacionValvula);
		String[] accesorios = (String[]) combinacion.get("SUBACCESORIOS");
		for( String accesorio: accesorios ){
			MaestroColumnaDTO maestroColumnaDTO = getMaestroColumna(Constantes.DOMINIO_ACCESORIOS_TANQUE_GLP_PLANT_ENV, accesorio);
			
			TanqueGlpAccesorioConfigDTO config = getConfigBySubaccesorioEquipamiento(accesorio);
			config.setIdConfig(accesorio);
			config.setIdAccesorio(maestroColumnaDTO.getIdMaestroColumna());
			config.setAccesorio(maestroColumnaDTO.getDescripcion());
			configEquipamientoPadre.addAccesorioConfig(config);
		}

    	return configEquipamientoPadre;
    }
    
    public TanqueGlpConfigDTO getConfigByTipoEquipamientoForUpdate(Long idTanqueEquipamiento) throws Exception{
    	TanqueEquipamientoDTO equipamientoDTO = tanqueGlpService.obtenerTanqueEquipamientoById(idTanqueEquipamiento);
    	TanqueGlpConfigDTO configEquipamiento = getConfigByTipoEquipamiento(equipamientoDTO.getIdEquipamiento());
    	if( configEquipamiento.isFlagCombinaciones() ){
    		configEquipamiento = getConfigByTipoEquipamiento(equipamientoDTO.getIdEquipamiento(), equipamientoDTO.getCombinacionValvula());
    	}
    	
    	configEquipamiento.setEquipamientoValue(equipamientoDTO);
    	
    	List<TanqueAccesorioDTO> accesorios = tanqueGlpService.listarAccesoriosByTanque(equipamientoDTO.getIdTanqueGlpPlantaEnvasadora());
    	List<TanqueGlpAccesorioConfigDTO> accesoriosConfig = configEquipamiento.getAccesoriosConfig();
    	for( TanqueGlpAccesorioConfigDTO sc: accesoriosConfig ){
    		for(TanqueAccesorioDTO accesorio: accesorios){
    			if( accesorio.getIdTanqueEquipamiento().compareTo(equipamientoDTO.getIdTanqueEquipamiento()) != 0 ){
    				continue;
    			}

    			if( (!configEquipamiento.isFlagCombinaciones()) || (configEquipamiento.isFlagCombinaciones() && accesorio.getIdAccesorio().compareTo(sc.getIdAccesorio()) == 0)){
//    				DocumentoAdjuntoDTO documentoAdjunto = accesorio.getDocumentoAdjunto();
//    				if( documentoAdjunto != null && documentoAdjunto.getIdDocumentoAdjunto() != null ){
//    					documentoAdjunto = tanqueGlpService.obtenerDocumentoAdjuntoById(documentoAdjunto.getIdDocumentoAdjunto());
//    					accesorio.setDocumentoAdjunto(documentoAdjunto);
//    				}
    				
    				sc.setAccesorioValue(accesorio);
    				break;
    			}
    		}
    	}
    	return configEquipamiento;
    }
    
	private MaestroColumnaDTO getMaestroColumna(String dominio, String codigo){
		List<MaestroColumnaDTO> accesoriosList = maestroColumnaServiceNeg.findByDominioAplicacionCodigo(dominio, Constantes.APPLICACION, codigo);
		if( accesoriosList.isEmpty() ){
			return null;
		}
		return accesoriosList.get(0);
	}
	
	public boolean permiteAgregarAccesorio(Long idTanqueGlpPlantaEnv, Long idTipoEquipamiento) throws Exception{
		TanqueGlpConfigDTO configEquipamiento = getConfigByTipoEquipamiento(idTipoEquipamiento);
		if( configEquipamiento.getMaximoAccesoriosPermitidos() == - 1 ){
			return true;
		}

		List<TanqueAccesorioDTO> accesorios = tanqueGlpService.listarAccesoriosByTanque(idTanqueGlpPlantaEnv);
		int cantAccesorios = 0;
		for( TanqueAccesorioDTO accesorio: accesorios ){
			if( accesorio.getTanqueEquipamiento().getIdEquipamiento().compareTo(idTipoEquipamiento) == 0 ){
				cantAccesorios++;
			}
		}
    	return (cantAccesorios < configEquipamiento.getMaximoAccesoriosPermitidos());
	}
    
}

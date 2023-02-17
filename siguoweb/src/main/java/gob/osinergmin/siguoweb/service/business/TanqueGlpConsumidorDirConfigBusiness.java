package gob.osinergmin.siguoweb.service.business;

import gob.osinergmin.mdicommon.domain.dto.MaestroColumnaDTO;
import gob.osinergmin.siguoweb.dto.TanqueAccesorioDTO;
import gob.osinergmin.siguoweb.dto.TanqueEquipamientoDTO;
import gob.osinergmin.siguoweb.dto.TanqueGlpAccesorioConfigDTO;
import gob.osinergmin.siguoweb.dto.TanqueGlpConfigDTO;
import gob.osinergmin.siguoweb.service.MaestroColumnaServiceNeg;
import gob.osinergmin.siguoweb.service.TanqueGlpConsumidorDirectoService;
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
public class TanqueGlpConsumidorDirConfigBusiness{
    
    @Inject
    private MaestroColumnaServiceNeg maestroColumnaServiceNeg;
    @Inject
    private TanqueGlpConsumidorDirectoService tanqueGlpService;
  
    private static List<TanqueGlpConfigDTO> CONFIG_TIPO_EQUIPAMIENTO = null;
    private static List<TanqueGlpAccesorioConfigDTO> CONFIG_SUBACCESORIOS = null;
    
    static{
    	CONFIG_TIPO_EQUIPAMIENTO = new ArrayList<TanqueGlpConfigDTO>();
    	CONFIG_TIPO_EQUIPAMIENTO.add(getConfigEquipamiento(Constantes.EQUIPAMIENTO_TANQUE_GLP_CONSUMIDOR_DIR_VALVULA_ALIVIO, true, -1, null));
    	CONFIG_TIPO_EQUIPAMIENTO.add(getConfigEquipamiento(Constantes.EQUIPAMIENTO_TANQUE_GLP_CONSUMIDOR_DIR_VALVULA_INGRESO_LIQ, true, -1, null));
    	CONFIG_TIPO_EQUIPAMIENTO.add(getConfigEquipamiento(Constantes.EQUIPAMIENTO_TANQUE_GLP_CONSUMIDOR_DIR_VALVULA_INGRESO_VAP, true, -1, null));
    	CONFIG_TIPO_EQUIPAMIENTO.add(getConfigEquipamiento(Constantes.EQUIPAMIENTO_TANQUE_GLP_CONSUMIDOR_DIR_VALVULA_SALIDA, true, -1, null));
    	CONFIG_TIPO_EQUIPAMIENTO.add(getConfigEquipamiento(Constantes.EQUIPAMIENTO_TANQUE_GLP_CONSUMIDOR_DIR_VALVULA_DRENAJE, true, -1, null));
    	CONFIG_TIPO_EQUIPAMIENTO.add(getConfigEquipamiento(Constantes.EQUIPAMIENTO_TANQUE_GLP_CONSUMIDOR_DIR_VALVULA_MANOMETRO, true, -1, null));
    	CONFIG_TIPO_EQUIPAMIENTO.add(getConfigEquipamiento(Constantes.EQUIPAMIENTO_TANQUE_GLP_CONSUMIDOR_DIR_MEDIDOR_NIVEL_VAR, true, -1, null));
    	CONFIG_TIPO_EQUIPAMIENTO.add(getConfigEquipamiento(Constantes.EQUIPAMIENTO_TANQUE_GLP_CONSUMIDOR_DIR_MEDIDOR_NIVEL_FIJO, true, -1, null));
    	CONFIG_TIPO_EQUIPAMIENTO.add(getConfigEquipamiento(Constantes.EQUIPAMIENTO_TANQUE_GLP_CONSUMIDOR_DIR_TERMOMETRO, true, -1, null));

    	CONFIG_SUBACCESORIOS = new ArrayList<TanqueGlpAccesorioConfigDTO>();
    	CONFIG_SUBACCESORIOS.add(getConfigSubaccesorio(Constantes.EQUIPAMIENTO_TANQUE_GLP_CONSUMIDOR_DIR_VALVULA_ALIVIO, true, true, false));
    	CONFIG_SUBACCESORIOS.add(getConfigSubaccesorio(Constantes.EQUIPAMIENTO_TANQUE_GLP_CONSUMIDOR_DIR_VALVULA_INGRESO_LIQ, true, true, false));
    	CONFIG_SUBACCESORIOS.add(getConfigSubaccesorio(Constantes.EQUIPAMIENTO_TANQUE_GLP_CONSUMIDOR_DIR_VALVULA_INGRESO_VAP, true, true, false));
    	CONFIG_SUBACCESORIOS.add(getConfigSubaccesorio(Constantes.EQUIPAMIENTO_TANQUE_GLP_CONSUMIDOR_DIR_VALVULA_SALIDA, true, true, false));
    	CONFIG_SUBACCESORIOS.add(getConfigSubaccesorio(Constantes.EQUIPAMIENTO_TANQUE_GLP_CONSUMIDOR_DIR_VALVULA_DRENAJE, true, true, false));
    	CONFIG_SUBACCESORIOS.add(getConfigSubaccesorio(Constantes.EQUIPAMIENTO_TANQUE_GLP_CONSUMIDOR_DIR_VALVULA_MANOMETRO, true, true, false));
    	CONFIG_SUBACCESORIOS.add(getConfigSubaccesorio(Constantes.EQUIPAMIENTO_TANQUE_GLP_CONSUMIDOR_DIR_MEDIDOR_NIVEL_VAR, true, true, false));
    	CONFIG_SUBACCESORIOS.add(getConfigSubaccesorio(Constantes.EQUIPAMIENTO_TANQUE_GLP_CONSUMIDOR_DIR_MEDIDOR_NIVEL_FIJO, true, true, false));
    	CONFIG_SUBACCESORIOS.add(getConfigSubaccesorio(Constantes.EQUIPAMIENTO_TANQUE_GLP_CONSUMIDOR_DIR_TERMOMETRO, true, true, false));
    };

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

			MaestroColumnaDTO maestroColumnaDTO = getMaestroColumna(Constantes.DOMINIO_EQUIPAMIENTO_TANQUE_GLP_CONSUMIDOR_DIR, codigoEquipamiento);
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
	
    	List<TanqueAccesorioDTO> accesorios = tanqueGlpService.listarAccesoriosByTanque(equipamientoDTO.getIdTanqueGlpConsumidorDirecto());
    	List<TanqueGlpAccesorioConfigDTO> accesoriosConfig = configEquipamiento.getAccesoriosConfig();
    	for( TanqueGlpAccesorioConfigDTO sc: accesoriosConfig ){
    		for(TanqueAccesorioDTO accesorio: accesorios){
    			if( accesorio.getIdTanqueEquipamiento().compareTo(equipamientoDTO.getIdTanqueEquipamiento()) != 0 ){
    				continue;
    			}

    			if( (!configEquipamiento.isFlagCombinaciones()) || (configEquipamiento.isFlagCombinaciones() && accesorio.getIdAccesorio().compareTo(sc.getIdAccesorio()) == 0)){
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

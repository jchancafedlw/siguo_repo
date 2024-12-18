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
import java.util.Arrays;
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
  
    private static Map<String, Object> ENTRADA_VAPOR_GASOCENTRO = null;
    private static Map<String, Object> SALIDA_VAPOR_GASOCENTRO = null;
    private static Map<String, Object> ENTRADA_LIQUIDO_GASOCENTRO = null;
    private static Map<String, Object> SALIDA_LIQUIDO_GASOCENTRO = null;
    
    static{
    	ENTRADA_VAPOR_GASOCENTRO = new HashMap<String, Object>();
    	ENTRADA_VAPOR_GASOCENTRO.put("VCH+VC", getCombinacion("V\u00c1LVULA CHECK + V\u00c1LVULA DE CIERRE POSITIVO", new String[]{Constantes.ACCESORIO_TANQUE_GLP_PLANTA_ENV_VALVULA_CHECK, Constantes.ACCESORIO_TANQUE_GLP_PLANTA_ENV_VALVULA_CIERRE_POSITIVO}));
    	ENTRADA_VAPOR_GASOCENTRO.put("VEF+VC", getCombinacion("V\u00c1LVULA DE EXCESO DE FLUJO + V\u00c1LVULA DE CIERRE POSITIVO", new String[]{Constantes.ACCESORIO_TANQUE_GLP_PLANTA_ENV_VALVULA_EXCESO_FLUJO, Constantes.ACCESORIO_TANQUE_GLP_PLANTA_ENV_VALVULA_CIERRE_POSITIVO}));
    	ENTRADA_VAPOR_GASOCENTRO.put("VI", getCombinacion("V\u00c1LVULA INTERNA", new String[]{Constantes.ACCESORIO_TANQUE_GLP_PLANTA_ENV_VALVULA_INTERNA}));
    	

    	
    	SALIDA_VAPOR_GASOCENTRO = new HashMap<String, Object>();
    	SALIDA_VAPOR_GASOCENTRO.put("VEF+VC", getCombinacion("V\u00c1LVULA DE EXCESO DE FLUJO + V\u00c1LVULA DE CIERRE POSITIVO", new String[]{Constantes.ACCESORIO_TANQUE_GLP_PLANTA_ENV_VALVULA_EXCESO_FLUJO, Constantes.ACCESORIO_TANQUE_GLP_PLANTA_ENV_VALVULA_CIERRE_POSITIVO}));
    	SALIDA_VAPOR_GASOCENTRO.put("VI", getCombinacion("V\u00c1LVULA INTERNA", new String[]{Constantes.ACCESORIO_TANQUE_GLP_PLANTA_ENV_VALVULA_INTERNA}));
    	
    	
    	ENTRADA_LIQUIDO_GASOCENTRO = new HashMap<String, Object>();
    	ENTRADA_LIQUIDO_GASOCENTRO.put("VCH+VC", getCombinacion("V\u00c1LVULA CHECK + V\u00c1LVULA DE CIERRE POSITIVO", new String[]{Constantes.ACCESORIO_TANQUE_GLP_PLANTA_ENV_VALVULA_CHECK, Constantes.ACCESORIO_TANQUE_GLP_PLANTA_ENV_VALVULA_CIERRE_POSITIVO}));
    	ENTRADA_LIQUIDO_GASOCENTRO.put("VI", getCombinacion("V\u00c1LVULA INTERNA", new String[]{Constantes.ACCESORIO_TANQUE_GLP_PLANTA_ENV_VALVULA_INTERNA}));
    	
    	
    	SALIDA_LIQUIDO_GASOCENTRO = new HashMap<String, Object>();
    	SALIDA_LIQUIDO_GASOCENTRO.put("VI", getCombinacion("V\u00c1LVULA INTERNA", new String[]{Constantes.ACCESORIO_TANQUE_GLP_PLANTA_ENV_VALVULA_INTERNA}));
    	SALIDA_LIQUIDO_GASOCENTRO.put("VEFL", getCombinacion("V\u00c1LVULA DE EXCESO DE FLUJO DE RETIRO DE L\u00EDQUIDO", new String[]{Constantes.ACCESORIO_TANQUE_GLP_PLANTA_ENV_VALVULA_EXCESO_FLUJO_EXTRACCION_LIQUIDO}));
    	SALIDA_LIQUIDO_GASOCENTRO.put("VEF+VC", getCombinacion("V\u00c1LVULA DE EXCESO DE FLUJO + V\u00c1LVULA DE CIERRE POSITIVO", new String[]{Constantes.ACCESORIO_TANQUE_GLP_PLANTA_ENV_VALVULA_EXCESO_FLUJO, Constantes.ACCESORIO_TANQUE_GLP_PLANTA_ENV_VALVULA_CIERRE_POSITIVO}));

    	
    }
    
    private static Map<String, Object> ENTRADA_VAPOR = null;
    private static Map<String, Object> SALIDA_VAPOR = null;
    private static Map<String, Object> ENTRADA_LIQUIDO = null;
    private static Map<String, Object> SALIDA_LIQUIDO = null;
    static{ 
    	ENTRADA_VAPOR = new HashMap<String, Object>();
    	ENTRADA_VAPOR.put("VCH+VC", getCombinacion("V\u00c1LVULA CHECK + V\u00c1LVULA DE CIERRE POSITIVO", new String[]{Constantes.ACCESORIO_TANQUE_GLP_PLANTA_ENV_VALVULA_CHECK, Constantes.ACCESORIO_TANQUE_GLP_PLANTA_ENV_VALVULA_CIERRE_POSITIVO}));
    	ENTRADA_VAPOR.put("VEF+VC", getCombinacion("V\u00c1LVULA DE EXCESO DE FLUJO + V\u00c1LVULA DE CIERRE POSITIVO", new String[]{Constantes.ACCESORIO_TANQUE_GLP_PLANTA_ENV_VALVULA_EXCESO_FLUJO, Constantes.ACCESORIO_TANQUE_GLP_PLANTA_ENV_VALVULA_CIERRE_POSITIVO}));
    	ENTRADA_VAPOR.put("VI", getCombinacion("V\u00c1LVULA INTERNA", new String[]{Constantes.ACCESORIO_TANQUE_GLP_PLANTA_ENV_VALVULA_INTERNA}));
    	ENTRADA_VAPOR.put("MV", getCombinacion("MULTIV\u00c1LVULA", new String[]{Constantes.ACCESORIO_TANQUE_GLP_PLANTA_ENV_MULTIVALVULA}));

    	
    	SALIDA_VAPOR = new HashMap<String, Object>();
    	SALIDA_VAPOR.put("VEF+VC", getCombinacion("V\u00c1LVULA DE EXCESO DE FLUJO + V\u00c1LVULA DE CIERRE POSITIVO", new String[]{Constantes.ACCESORIO_TANQUE_GLP_PLANTA_ENV_VALVULA_EXCESO_FLUJO, Constantes.ACCESORIO_TANQUE_GLP_PLANTA_ENV_VALVULA_CIERRE_POSITIVO}));
    	SALIDA_VAPOR.put("VI", getCombinacion("V\u00c1LVULA INTERNA", new String[]{Constantes.ACCESORIO_TANQUE_GLP_PLANTA_ENV_VALVULA_INTERNA}));
    	SALIDA_VAPOR.put("MV", getCombinacion("MULTIV\u00c1LVULA", new String[]{Constantes.ACCESORIO_TANQUE_GLP_PLANTA_ENV_MULTIVALVULA}));
    	
    	ENTRADA_LIQUIDO = new HashMap<String, Object>();
    	ENTRADA_LIQUIDO.put("VCH+VC", getCombinacion("V\u00c1LVULA CHECK + V\u00c1LVULA DE CIERRE POSITIVO", new String[]{Constantes.ACCESORIO_TANQUE_GLP_PLANTA_ENV_VALVULA_CHECK, Constantes.ACCESORIO_TANQUE_GLP_PLANTA_ENV_VALVULA_CIERRE_POSITIVO}));
    	ENTRADA_LIQUIDO.put("VI", getCombinacion("V\u00c1LVULA INTERNA", new String[]{Constantes.ACCESORIO_TANQUE_GLP_PLANTA_ENV_VALVULA_INTERNA}));
    	ENTRADA_LIQUIDO.put("VDCH", getCombinacion("V\u00c1LVULA DE LLENADO DE DOBLE CHECK", new String[]{Constantes.ACCESORIO_TANQUE_GLP_PLANTA_ENV_VALVULA_LLENADO_DOBLE_CHECK}));
    	
    	SALIDA_LIQUIDO = new HashMap<String, Object>();
    	SALIDA_LIQUIDO.put("VI", getCombinacion("V\u00c1LVULA INTERNA", new String[]{Constantes.ACCESORIO_TANQUE_GLP_PLANTA_ENV_VALVULA_INTERNA}));
    	SALIDA_LIQUIDO.put("VEFL", getCombinacion("V\u00c1LVULA DE EXCESO DE FLUJO DE EXTRACCI\\u00F3N DE L\u00EDQUIDO", new String[]{Constantes.ACCESORIO_TANQUE_GLP_PLANTA_ENV_VALVULA_EXCESO_FLUJO_EXTRACCION_LIQUIDO}));
    }
    
    
    
    private static List<TanqueGlpConfigDTO> CONFIG_TIPO_EQUIPAMIENTO = null;
    private static List<TanqueGlpAccesorioConfigDTO> CONFIG_SUBACCESORIOS = null;
    static{
    	CONFIG_TIPO_EQUIPAMIENTO = new ArrayList<TanqueGlpConfigDTO>();
    	CONFIG_TIPO_EQUIPAMIENTO.add(getConfigEquipamiento(Constantes.EQUIPAMIENTO_TANQUE_GLP_CONSUMIDOR_DIR_MEDIDOR_VARIABLE_FLOT, true, -1, null));
    	CONFIG_TIPO_EQUIPAMIENTO.add(getConfigEquipamiento(Constantes.EQUIPAMIENTO_TANQUE_GLP_CONSUMIDOR_DIR_VALVULA_TERMOMETRO, true, -1, null));
    	CONFIG_TIPO_EQUIPAMIENTO.add(getConfigEquipamiento(Constantes.EQUIPAMIENTO_TANQUE_GLP_CONSUMIDOR_DIR_VALVULA_MANOMETRO, true, -1, null));
    	CONFIG_TIPO_EQUIPAMIENTO.add(getConfigEquipamiento(Constantes.EQUIPAMIENTO_TANQUE_GLP_CONSUMIDOR_DIR_VALVULA_INGRESO_LIQ, true, -1, ENTRADA_LIQUIDO));
    	CONFIG_TIPO_EQUIPAMIENTO.add(getConfigEquipamiento(Constantes.EQUIPAMIENTO_TANQUE_GLP_CONSUMIDOR_DIR_VALVULA_INGRESO_VAP, true, -1, ENTRADA_VAPOR));
    	CONFIG_TIPO_EQUIPAMIENTO.add(getConfigEquipamiento(Constantes.EQUIPAMIENTO_TANQUE_GLP_CONSUMIDOR_DIR_VALVULA_SALIDA_LIQ, true, -1, SALIDA_LIQUIDO));
    	CONFIG_TIPO_EQUIPAMIENTO.add(getConfigEquipamiento(Constantes.EQUIPAMIENTO_TANQUE_GLP_CONSUMIDOR_DIR_VALVULA_SALIDA_VAP, true, -1, SALIDA_VAPOR));
    	CONFIG_TIPO_EQUIPAMIENTO.add(getConfigEquipamiento(Constantes.EQUIPAMIENTO_TANQUE_GLP_CONSUMIDOR_DIR_VALVULA_SEG_INTE_TIPO_RESORTE, true, -1, null));
    	CONFIG_TIPO_EQUIPAMIENTO.add(getConfigEquipamiento(Constantes.EQUIPAMIENTO_TANQUE_GLP_CONSUMIDOR_DIR_MULTIVALVULA, true, -1, null));

    	//CONFIG_TIPO_EQUIPAMIENTO.add(getConfigEquipamiento(Constantes.EQUIPAMIENTO_TANQUE_GLP_CONSUMIDOR_DIR_TERMOMETRO, true, -1, null));

    	CONFIG_SUBACCESORIOS = new ArrayList<TanqueGlpAccesorioConfigDTO>();
    	CONFIG_SUBACCESORIOS.add(getConfigSubaccesorio(Constantes.EQUIPAMIENTO_TANQUE_GLP_CONSUMIDOR_DIR_MEDIDOR_VARIABLE_FLOT, true, false, false));
    	CONFIG_SUBACCESORIOS.add(getConfigSubaccesorio(Constantes.EQUIPAMIENTO_TANQUE_GLP_CONSUMIDOR_DIR_VALVULA_TERMOMETRO, true, false, true));
    	CONFIG_SUBACCESORIOS.add(getConfigSubaccesorio(Constantes.EQUIPAMIENTO_TANQUE_GLP_CONSUMIDOR_DIR_VALVULA_MANOMETRO, true, false, true));
    	CONFIG_SUBACCESORIOS.add(getConfigSubaccesorio(Constantes.EQUIPAMIENTO_TANQUE_GLP_CONSUMIDOR_DIR_VALVULA_INGRESO_LIQ, true, true, true));
    	CONFIG_SUBACCESORIOS.add(getConfigSubaccesorio(Constantes.EQUIPAMIENTO_TANQUE_GLP_CONSUMIDOR_DIR_VALVULA_INGRESO_VAP, true, true, true));
    	CONFIG_SUBACCESORIOS.add(getConfigSubaccesorio(Constantes.EQUIPAMIENTO_TANQUE_GLP_CONSUMIDOR_DIR_VALVULA_SALIDA_LIQ, true, true, true));
    	CONFIG_SUBACCESORIOS.add(getConfigSubaccesorio(Constantes.EQUIPAMIENTO_TANQUE_GLP_CONSUMIDOR_DIR_VALVULA_SALIDA_VAP, true, true, true));
    	CONFIG_SUBACCESORIOS.add(getConfigSubaccesorio(Constantes.EQUIPAMIENTO_TANQUE_GLP_CONSUMIDOR_DIR_VALVULA_SEG_INTE_TIPO_RESORTE, true, true, true));
    	CONFIG_SUBACCESORIOS.add(getConfigSubaccesorio(Constantes.EQUIPAMIENTO_TANQUE_GLP_CONSUMIDOR_DIR_MULTIVALVULA, true, true, true));

    	//CONFIG_SUBACCESORIOS.add(getConfigSubaccesorio(Constantes.EQUIPAMIENTO_TANQUE_GLP_CONSUMIDOR_DIR_TERMOMETRO, true, true, false));
    	

    	CONFIG_SUBACCESORIOS.add(getConfigSubaccesorio(Constantes.ACCESORIO_TANQUE_GLP_PLANTA_ENV_VALVULA_INTERNA, true, true, true));
    	CONFIG_SUBACCESORIOS.add(getConfigSubaccesorio(Constantes.ACCESORIO_TANQUE_GLP_PLANTA_ENV_VALVULA_CIERRE_POSITIVO, true, true, true));
    	CONFIG_SUBACCESORIOS.add(getConfigSubaccesorio(Constantes.ACCESORIO_TANQUE_GLP_PLANTA_ENV_VALVULA_EXCESO_FLUJO, true, true, true));
    	CONFIG_SUBACCESORIOS.add(getConfigSubaccesorio(Constantes.ACCESORIO_TANQUE_GLP_PLANTA_ENV_VALVULA_CHECK, true, true, true));
    	CONFIG_SUBACCESORIOS.add(getConfigSubaccesorio(Constantes.ACCESORIO_TANQUE_GLP_PLANTA_ENV_VALVULA_CIERRE_EMERGENCIA, true, true, true));
    	CONFIG_SUBACCESORIOS.add(getConfigSubaccesorio(Constantes.ACCESORIO_TANQUE_GLP_PLANTA_ENV_VALVULA_LLENADO_DOBLE_CHECK, true, true, true));
    	CONFIG_SUBACCESORIOS.add(getConfigSubaccesorio(Constantes.ACCESORIO_TANQUE_GLP_PLANTA_ENV_MULTIVALVULA, true, true, true));
    	CONFIG_SUBACCESORIOS.add(getConfigSubaccesorio(Constantes.ACCESORIO_TANQUE_GLP_PLANTA_ENV_VALVULA_EXCESO_FLUJO_EXTRACCION_LIQUIDO, true, true, true));
    };

    
    private static List<TanqueGlpConfigDTO> CONFIG_TIPO_EQUIPAMIENTO_GASOCENTRO = null;
    private static List<TanqueGlpAccesorioConfigDTO> CONFIG_SUBACCESORIOS_GASOCENTRO = null;
    
    static{
    	CONFIG_TIPO_EQUIPAMIENTO_GASOCENTRO = new ArrayList<TanqueGlpConfigDTO>();
    	CONFIG_TIPO_EQUIPAMIENTO_GASOCENTRO.add(getConfigEquipamiento(Constantes.EQUIPAMIENTO_TANQUE_GLP_GASOCENTRO_MEDIDOR_NIVEL_LOC, true, -1, null));
    	CONFIG_TIPO_EQUIPAMIENTO_GASOCENTRO.add(getConfigEquipamiento(Constantes.EQUIPAMIENTO_TANQUE_GLP_GASOCENTRO_TERMOMETRO, true, -1, null));
    	CONFIG_TIPO_EQUIPAMIENTO_GASOCENTRO.add(getConfigEquipamiento(Constantes.EQUIPAMIENTO_TANQUE_GLP_GASOCENTRO_VALVULA_EXCESO, true, -1, null));
    	CONFIG_TIPO_EQUIPAMIENTO_GASOCENTRO.add(getConfigEquipamiento(Constantes.EQUIPAMIENTO_TANQUE_GLP_GASOCENTRO_VALVULA_INGRESO_LIQ, true, -1, ENTRADA_LIQUIDO_GASOCENTRO));
    	CONFIG_TIPO_EQUIPAMIENTO_GASOCENTRO.add(getConfigEquipamiento(Constantes.EQUIPAMIENTO_TANQUE_GLP_GASOCENTRO_VALVULA_INGRESO_VAP, true, -1, ENTRADA_VAPOR_GASOCENTRO));
    	CONFIG_TIPO_EQUIPAMIENTO_GASOCENTRO.add(getConfigEquipamiento(Constantes.EQUIPAMIENTO_TANQUE_GLP_GASOCENTRO_VALVULA_MANOMETRO, true, -1, null));
    	CONFIG_TIPO_EQUIPAMIENTO_GASOCENTRO.add(getConfigEquipamiento(Constantes.EQUIPAMIENTO_TANQUE_GLP_GASOCENTRO_VALVULA_SALIDA_LIQ, true, -1, SALIDA_LIQUIDO_GASOCENTRO));
    	CONFIG_TIPO_EQUIPAMIENTO_GASOCENTRO.add(getConfigEquipamiento(Constantes.EQUIPAMIENTO_TANQUE_GLP_GASOCENTRO_VALVULA_SALIDA_VAP, true, -1, SALIDA_VAPOR_GASOCENTRO));
    	CONFIG_TIPO_EQUIPAMIENTO_GASOCENTRO.add(getConfigEquipamiento(Constantes.EQUIPAMIENTO_TANQUE_GLP_GASOCENTRO_VALVULA_SEGURIDAD, true, -1, null));

    	CONFIG_SUBACCESORIOS_GASOCENTRO = new ArrayList<TanqueGlpAccesorioConfigDTO>();
    	CONFIG_SUBACCESORIOS_GASOCENTRO.add(getConfigSubaccesorio(Constantes.EQUIPAMIENTO_TANQUE_GLP_GASOCENTRO_MEDIDOR_NIVEL_LOC, true, false, true));
    	CONFIG_SUBACCESORIOS_GASOCENTRO.add(getConfigSubaccesorio(Constantes.EQUIPAMIENTO_TANQUE_GLP_GASOCENTRO_TERMOMETRO, true, false, true));
    	CONFIG_SUBACCESORIOS_GASOCENTRO.add(getConfigSubaccesorio(Constantes.EQUIPAMIENTO_TANQUE_GLP_GASOCENTRO_VALVULA_EXCESO, true, true, true));
    	CONFIG_SUBACCESORIOS_GASOCENTRO.add(getConfigSubaccesorio(Constantes.EQUIPAMIENTO_TANQUE_GLP_GASOCENTRO_VALVULA_INGRESO_LIQ, true, true, true));
    	CONFIG_SUBACCESORIOS_GASOCENTRO.add(getConfigSubaccesorio(Constantes.EQUIPAMIENTO_TANQUE_GLP_GASOCENTRO_VALVULA_INGRESO_VAP, true, true, true));
    	CONFIG_SUBACCESORIOS_GASOCENTRO.add(getConfigSubaccesorio(Constantes.EQUIPAMIENTO_TANQUE_GLP_GASOCENTRO_VALVULA_MANOMETRO, true, false, true));
    	CONFIG_SUBACCESORIOS_GASOCENTRO.add(getConfigSubaccesorio(Constantes.EQUIPAMIENTO_TANQUE_GLP_GASOCENTRO_VALVULA_SALIDA_LIQ, true, true, true));
    	CONFIG_SUBACCESORIOS_GASOCENTRO.add(getConfigSubaccesorio(Constantes.EQUIPAMIENTO_TANQUE_GLP_GASOCENTRO_VALVULA_SALIDA_VAP, true, true, true));
    	CONFIG_SUBACCESORIOS_GASOCENTRO.add(getConfigSubaccesorio(Constantes.EQUIPAMIENTO_TANQUE_GLP_GASOCENTRO_VALVULA_SEGURIDAD, true, false, true));

    	
    	CONFIG_SUBACCESORIOS_GASOCENTRO.add(getConfigSubaccesorio(Constantes.ACCESORIO_TANQUE_GLP_PLANTA_ENV_VALVULA_INTERNA, true, true, true));
    	CONFIG_SUBACCESORIOS_GASOCENTRO.add(getConfigSubaccesorio(Constantes.ACCESORIO_TANQUE_GLP_PLANTA_ENV_VALVULA_CIERRE_POSITIVO, true, true, true));
    	CONFIG_SUBACCESORIOS_GASOCENTRO.add(getConfigSubaccesorio(Constantes.ACCESORIO_TANQUE_GLP_PLANTA_ENV_VALVULA_EXCESO_FLUJO, true, true, true));
    	CONFIG_SUBACCESORIOS_GASOCENTRO.add(getConfigSubaccesorio(Constantes.ACCESORIO_TANQUE_GLP_PLANTA_ENV_VALVULA_CHECK, true, true, true));
    	CONFIG_SUBACCESORIOS_GASOCENTRO.add(getConfigSubaccesorio(Constantes.ACCESORIO_TANQUE_GLP_PLANTA_ENV_VALVULA_CIERRE_EMERGENCIA, true, true, true));
    	CONFIG_SUBACCESORIOS_GASOCENTRO.add(getConfigSubaccesorio(Constantes.ACCESORIO_TANQUE_GLP_PLANTA_ENV_VALVULA_EXCESO_FLUJO_EXTRACCION_LIQUIDO, true, true, true));
    };
    
    /**
     * El maximo de Accesorios permitidos igual a -1 indica que no tiene limite
     */

	private static final Map<String, List<String>> CONFIG_TIPO_ACCESORIO = new HashMap<String, List<String>>();
	static {
		// cliente directos
		CONFIG_TIPO_ACCESORIO.put("EQUIPTAGLPCD-01", new ArrayList<String>(Arrays.asList("MEDIDOR VARIABLE DE FLOTADOR", "ACCESGLPCD-01", "")));  
		CONFIG_TIPO_ACCESORIO.put("EQUIPTAGLPCD-02", new ArrayList<String>(Arrays.asList("TERM\\u00F3METRO", "ACCESGLPCD-01", "")));
		CONFIG_TIPO_ACCESORIO.put("EQUIPTAGLPCD-03", new ArrayList<String>(Arrays.asList("MAN\\u00F3METRO", "ACCESGLPCD-01", "")));
		CONFIG_TIPO_ACCESORIO.put("EQUIPTAGLPCD-04", new ArrayList<String>(Arrays.asList("ENTRADA DE L\u00EDQUIDO", "ACCESGLPCD-07", "")));
		CONFIG_TIPO_ACCESORIO.put("EQUIPTAGLPCD-05", new ArrayList<String>(Arrays.asList("ENTRADA DE VAPOR", "EQUIPTAGLPCD-05", "")));
		CONFIG_TIPO_ACCESORIO.put("EQUIPTAGLPCD-06", new ArrayList<String>(Arrays.asList("SALIDA DE L\u00EDQUIDO", "ACCESGLPCD-04", "")));
		CONFIG_TIPO_ACCESORIO.put("EQUIPTAGLPCD-07", new ArrayList<String>(Arrays.asList("SALIDA DE VAPOR", "ACCESGLPCD-06", "")));
		CONFIG_TIPO_ACCESORIO.put("EQUIPTAGLPCD-08", new ArrayList<String>(Arrays.asList("V\u00c1LLVULA DE SEGURIDAD INTERNA DEL TIPO A RESORTE", "ACCESGLPCD-02", "")));
		CONFIG_TIPO_ACCESORIO.put("EQUIPTAGLPCD-09", new ArrayList<String>(Arrays.asList("V\u00c1LLVULA DE EXCESO DE FLUJO DE EXTRACCI\\u00F3N DE L\u00EDQUIDO", "EQUIPTAGLPUT-05", "")));
		CONFIG_TIPO_ACCESORIO.put("EQUIPTAGLPCD-10", new ArrayList<String>(Arrays.asList("MULTIV\u00c1LLVULA", "ACCESGLPCD-03", "")));
		//
		CONFIG_TIPO_ACCESORIO.put("EQUIPTAGLPGC-01", new ArrayList<String>(Arrays.asList("MEDIDOR DE NIVEL CON INDICADOR LOCAL", "ACCESGLPGC-01", "")));
		CONFIG_TIPO_ACCESORIO.put("EQUIPTAGLPGC-02", new ArrayList<String>(Arrays.asList("TERM\\u00F3METRO", "ACCESGLPGC-01", "")));
		CONFIG_TIPO_ACCESORIO.put("EQUIPTAGLPGC-03", new ArrayList<String>(Arrays.asList("MAN\\\\u00F3METRO CALIBRADO", "ACCESGLPGC-01", "")));
		CONFIG_TIPO_ACCESORIO.put("EQUIPTAGLPGC-04", new ArrayList<String>(Arrays.asList("V\u00c1LLVULA DE EXCESO DE FLUJO PARA RETIRO DE L\u00EDQUIDO", "", "")));
		CONFIG_TIPO_ACCESORIO.put("EQUIPTAGLPGC-05", new ArrayList<String>(Arrays.asList("ENTRADA DE VAPOR", "ACCESGLPGC-04", "")));
		CONFIG_TIPO_ACCESORIO.put("EQUIPTAGLPGC-06", new ArrayList<String>(Arrays.asList("SALIDA DE VAPOR", "ACCESGLPGC-05", "")));
		CONFIG_TIPO_ACCESORIO.put("EQUIPTAGLPGC-07", new ArrayList<String>(Arrays.asList("ENTRADA DE L\u00EDQUIDO", "ACCESGLPGC-06", "")));
		CONFIG_TIPO_ACCESORIO.put("EQUIPTAGLPGC-08", new ArrayList<String>(Arrays.asList("SALIDA DE L\u00EDQUIDO", "ACCESGLPGC-03", "")));
		CONFIG_TIPO_ACCESORIO.put("EQUIPTAGLPGC-09", new ArrayList<String>(Arrays.asList("V\u00c1LLVULAS DE SEGURIDAD", "ACCESGLPGC-02", "")));

		CONFIG_TIPO_ACCESORIO.put("ACCTAGLPPE-08", new ArrayList<String>(Arrays.asList("ENTRADA DE L\u00EDQUIDO ", "EQUIPTAGLPUT-05", "")));
	}
	
	
	
	public static String getCodigoPadreEquipamiento(String codigo) {
		List<String> valores = CONFIG_TIPO_ACCESORIO.get(codigo);
		if (valores != null && valores.size() > 1) {
			return valores.get(1);
		}
		return null;
	}
    
    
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
    
    private TanqueGlpAccesorioConfigDTO getConfigBySubaccesorioEquipamientoGasocentro(String subaccesorio){
    	for( TanqueGlpAccesorioConfigDTO s: CONFIG_SUBACCESORIOS_GASOCENTRO ){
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
		
    	String gasocentro = codigoEquipamiento.split("-")[0];
    	
    	if (gasocentro.equalsIgnoreCase("EQUIPTAGLPGC")) {
    		
    	
    		for( TanqueGlpConfigDTO c: CONFIG_TIPO_EQUIPAMIENTO_GASOCENTRO ){
	    		if( !c.getIdConfig().equalsIgnoreCase(codigoEquipamiento) ){
	    			continue;
	    		}
	
	    		result = c.copy();
	
				MaestroColumnaDTO maestroColumnaDTO = getMaestroColumna(Constantes.DOMINIO_EQUIPAMIENTO_TANQUE_GLP_GASOCENTRO, codigoEquipamiento);
				result.setIdTipoEquipamiento(maestroColumnaDTO.getIdMaestroColumna());
				result.setTipoEquipamiento(maestroColumnaDTO.getDescripcion());
				result.setCodigoTipoEquipamiento(maestroColumnaDTO.getCodigo());
				
				if( result.isFlagCombinaciones() ){
					break;
				}
	
				TanqueGlpAccesorioConfigDTO subAccesorioConfig = getConfigBySubaccesorioEquipamientoGasocentro(codigoEquipamiento);
				subAccesorioConfig.setIdAccesorio(maestroColumnaDTO.getIdMaestroColumna());
				subAccesorioConfig.setAccesorio(maestroColumnaDTO.getDescripcion());
				result.addAccesorioConfig(subAccesorioConfig);
				break;
    		}
    	}else {
    	for( TanqueGlpConfigDTO c: CONFIG_TIPO_EQUIPAMIENTO ){
    		if( !c.getIdConfig().equalsIgnoreCase(codigoEquipamiento) ){
    			continue;
    		}
	
    		result = c.copy();
	
			MaestroColumnaDTO maestroColumnaDTO = getMaestroColumna(Constantes.DOMINIO_EQUIPAMIENTO_TANQUE_GLP_CONSUMIDOR_DIR, codigoEquipamiento);
			result.setIdTipoEquipamiento(maestroColumnaDTO.getIdMaestroColumna());
			result.setTipoEquipamiento(maestroColumnaDTO.getDescripcion());
			result.setCodigoTipoEquipamiento(maestroColumnaDTO.getCodigo());
			
				if(result.isFlagCombinaciones() ){
				break;
			}
	
			TanqueGlpAccesorioConfigDTO subAccesorioConfig = getConfigBySubaccesorioEquipamiento(codigoEquipamiento);
			subAccesorioConfig.setIdAccesorio(maestroColumnaDTO.getIdMaestroColumna());
			subAccesorioConfig.setAccesorio(maestroColumnaDTO.getDescripcion());
			result.addAccesorioConfig(subAccesorioConfig);
			break;
    	}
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
		String gasocentro = configEquipamientoPadre.getCodigoTipoEquipamiento().split("-")[0];
		
		if(gasocentro.equalsIgnoreCase("EQUIPTAGLPGC")) {
			for( String accesorio: accesorios ){
				MaestroColumnaDTO maestroColumnaDTO = getMaestroColumna(Constantes.DOMINIO_ACCESORIOS_TANQUE_GLP_PLANT_ENV, accesorio);
				
				TanqueGlpAccesorioConfigDTO config = getConfigBySubaccesorioEquipamientoGasocentro(accesorio);
				config.setIdConfig(accesorio);
				config.setIdAccesorio(maestroColumnaDTO.getIdMaestroColumna());
				config.setAccesorio(maestroColumnaDTO.getDescripcion());
				configEquipamientoPadre.addAccesorioConfig(config);
			}
		}else {
		for( String accesorio: accesorios ){
			MaestroColumnaDTO maestroColumnaDTO = getMaestroColumna(Constantes.DOMINIO_ACCESORIOS_TANQUE_GLP_PLANT_ENV, accesorio);
			
			TanqueGlpAccesorioConfigDTO config = getConfigBySubaccesorioEquipamiento(accesorio);
			config.setIdConfig(accesorio);
			config.setIdAccesorio(maestroColumnaDTO.getIdMaestroColumna());
			config.setAccesorio(maestroColumnaDTO.getDescripcion());
			configEquipamientoPadre.addAccesorioConfig(config);
		}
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
	
	public boolean permiteAgregarAccesorio(Long idTanqueGlpConsumidorDir, Long idTipoEquipamiento) throws Exception{
		TanqueGlpConfigDTO configEquipamiento = getConfigByTipoEquipamiento(idTipoEquipamiento);
		if( configEquipamiento.getMaximoAccesoriosPermitidos() == - 1 ){
			return true;
		}

		List<TanqueAccesorioDTO> accesorios = tanqueGlpService.listarAccesoriosByTanque(idTanqueGlpConsumidorDir);
		int cantAccesorios = 0;
		for( TanqueAccesorioDTO accesorio: accesorios ){
			if( accesorio.getTanqueEquipamiento().getIdEquipamiento().compareTo(idTipoEquipamiento) == 0 ){
				cantAccesorios++;
			}
		}
    	return (cantAccesorios < configEquipamiento.getMaximoAccesoriosPermitidos());
	}
    
}

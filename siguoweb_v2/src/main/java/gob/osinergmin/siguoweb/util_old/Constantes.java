package gob.osinergmin.siguoweb.util_old;

/**
 * Clase utilitaria que permite gestionar las constantes de toda aplicacion
 * 
 * @author
 * @version 1.0
 * @see
 */
public class Constantes {
	public static final String CONSTANTE_AFIRMACION = "1";
	public static final String CONSTANTE_NEGACION = "0";
	public static final String CONSTANTE_RETROCESO = "R";
	
//	public static final String CODIGO_RUC = "RUC";
//	public static final String CODIGO_PERSONA_JURIDICA = "JUR";
//	public static final String CODIGO_PERSONA_NATURAL = "NAT"; 
	/************************************CODIGOS TIPO PERSONA**********************************************/
	public static final String CODIGO_CORTO_PERSONA_NATURAL = "N";
	public static final String CODIGO_CORTO_PERSONA_JURIDICA = "J";
	public static final String CODIGO_LARGO_PERSONA_NATURAL = "NATURAL";
	public static final String CODIGO_LARGO_PERSONA_JURIDICA = "JURIDICA";
	/************************************MODULO DATOS UNIDAD SUPERVISADA***********************************/	
	public static final String SESION_LISTA_UNIDAD_SUPERVISADA = "LISTA_UNIDAD_SUPERVISADA ";
	public static final String SESION_LISTA_DIRECCIONES_UNIDAD_SUPERVISADA = "LISTA_DIR_UNI_SUP ";
	/************************************MODULO EMPRESA SUPERVISADA****************************************/
	public static final String SESION_LISTA_EMPRESAS_SUPERVISADAS = "LISTA_EMP_SUP";
	public static final String SESION_LISTA_DIRECCIONES_EMPRESA_SUPERVISADA = "LISTA_DIR_EMP_SUP";
	public static final String SESION_LISTA_REPRESENTANTES_EMPRESAS_SUPERVISADAS = "LISTA_CON_EMP_SUP";
	/************************************MODULO DATOS TECNICOS LOCAL VENTA*********************************/
	public static final String SESION_LISTA_PRODUCTOS_POR_ACTIVIDAD = "LISTA_PROD_X_ACT";
	public static final String SESION_LISTA_INFORMES_TECNICOS = "LISTA_INF_TEC";
	public static final String SESION_LISTA_CERTIFICADOS_CONFORMIDAD = "LISTA_CER_CON";
	/************************************MODULO DATOS RHO**************************************************/
	public static final String SESION_LISTA_RHO = "LISTA_RHO";
	/************************************MODULO DATOS POLIZA***********************************************/
	public static final String SESION_LISTA_POLIZAS = "LISTA_POLIZAS";
	/************************************MODULO DATOS PLACA************************************************/
	public static final String SESION_LISTA_PLACAS = "LISTA_PLACAS";
	/************************************MODULO DATOS DOCUMENTOS*******************************************/
	public static final String SESION_LISTA_EXPEDIENTES = "LISTA_EXPE";
	/************************************MODULO DATOS ALMACENAMIENTO***************************************/
	public static final String SESION_LISTA_ALMACENAMIENTO = "LISTA_ALM";
	public static final String SESION_LISTA_COMPARTIMIENTO = "LISTA_COM";
	
	/************************************MODULO DATOS ALMACENAMIENTO***************************************/
	
	
	public static final String SESION_EMPRESA_SUPERVISADA = "empresaSupervisada";
	public static final String SESION_CLASE_DIRECCION = "claseDireccion";
	public static final String SESION_DIRECCION = "direccion";
	public static final String SESION_COORDENADA = "coordenada";
	public static final String SESION_REPRESENTANTE_LEGAL = "representanteLegal";
	public static final String SESION_DIRECCIONES_EMPRESA_SUPERVISADA = "direccionesEmpresaSupervisada";
	public static final String SESION_REPRESENTANTES_EMPRESA_SUPERVISADA = "representantesEmpresaSupervisada";
	public static final String SESION_EMPRESA_SUPERVISADA_COMPLETA = "empresaSupervisadaCompleta";
	
	public static final String SESION_ACTIVIDAD_CONFIGURACION = "actividadConfiguracion";
	public static final String SESION_ID_UNIDAD_SUPERVISADA = "idUnidadSupervisada";
	public static final String SESION_ID_ACTIVIDAD = "idActividad";
	
	public static final String DOMINIO_TIPO_IDENTIFICACION = "TIPO_IDENTIFICACION";
	public static final String DOMINIO_NACIONALIDAD = "NACIONALIDAD";
    public static final String DOMINIO_TIPO_PERSONA = "TIPO_PERSONA";
    public static final String DOMINIO_TIPO_VIA = "TIPO_VIA";
    public static final String DOMINIO_TIPO_DIRECCION = "TIPO_DIRECCION";
    public static final String DOMINIO_ESTADO_RHO = "ESTADO_RHO";
    public static final String DOMINIO_TIPO_POLIZA = "TIPO_POLIZA";
    public static final String DOMINIO_TIPO_MONEDA = "TIPO_MONEDA";
    public static final String DOMINIO_TIPO_PLACA = "TIPOS_PLACA";
    public static final String DOMINIO_EMPRESA_ASEGURADORA = "EMPRESA_ASEGURADORA";
    public static final String DOMINIO_PROCESO_EXPEDIENTE = "PROCESO_EXPEDIENTE";
    public static final String DOMINIO_TIPO_DOCUMENTO_JURIDICO = "TIPO_DOC_JURIDICA";
    public static final String DOMINIO_TIPO_DOCUMENTO_NATURAL = "TIPO_DOC_NATURAL";
    public static final String DOMINIO_TIPO_CONTACTO = "TIPO_CONTACTO";
    public static final String DOMINIO_TIPO_ALMACENAMIENTO = "TIPO_ALMACENAMIENTO";    
    
    
    public static final Long ID_ESTADO_RHO_ACTIVO = 77L;
    
    public static final Long ID_TIPO_IDENTIFICACION_DNI = 20L;
    public static final Long ID_TIPO_IDENTIFICACION_RUC = 21L;
    public static final Long ID_TIPO_IDENTIFICACION_CE = 22L;
    public static final Long ID_TIPO_PERSONA_NATURAL = 52L;
    public static final Long ID_TIPO_PERSONA_JURIDICA = 53L;
    
    /*****************************TIPOS DE ORIGEN DE EMPRESAS SUPERVISADAS***************************/
    public static final String TIPO_ORIGEN_MANUAL = "MA";
    public static final String TIPO_ORIGEN_SUNAT = "SU";
    public static final String TIPO_ORIGEN_RENIEC = "RE";
    
    
    
    public static final String CONSTANTE_BOOLEANO_TRUE = "1";
    public static final String CONSTANTE_BOOLEANO_FALSE = "0";
    
    public static final String SESION_USUARIO = "USER";
           
    public static final String SESION_TIPO_DOC_DNI = "STDDNI";
    public static final String SESION_TIPO_DOC_RUC = "STDRUC";
    public static final String SESION_TIPO_DOC_CE = "STDCE";
    
    public static final String SESION_SUNAT_EMP = "SESUEMP";
    
    public static final String SESION_DOCUMENTOS_DE_EXPEDIENTE = "SEDOEXP";
    
    
    public static final String CONSTANTE_REGISTRO_SUSPENCION_INICIO = "INICIO SUSPENCION";
    
    public static final String CONSTANTE_REGISTRO_SUSPENCION_FIN = "FIN SUSPENCION";
    public static final String DOMINIO_TIPO_PROCESO = "TIPO_PROCESO";
    public static final String DOMINIO_TIPO_FOTO = "FOTO_UNIDAD";
    public static final String CONSTANTE_DOMINIO_TIPO_FOTO = "FU";
    public static final String SESION_LISTA_DOCUMENTO_ADJUNTO_UNIDAD_SUPERVISADA = "LIST_FOTOS_US";
    
    /***************************************************************************/
    public static final String SESION_LISTA_EMPRESA_TRAZABILIDAD = "LISTA_EMPRESA_TRAZABILIDAD";
    public static final String SESION_LISTA_EMPRESA_DIRECCION_TRAZABILIDAD = "LISTA_EMPRESA_DIRECCION_TRAZABILIDAD";
    public static final String SESION_LISTA_EMPRESA_CONTACTO_TRAZABILIDAD = "LISTA_EMPRESA_CONTACTO_TRAZABILIDAD";

}
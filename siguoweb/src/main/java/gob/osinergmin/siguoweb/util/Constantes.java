/**
* Resumen		
* Objeto			: Constantes.java
* Descripción		: Clase constantes Constantes
* Fecha de Creación	: 25/07/2016
* PR de Creación	: OSINE_SFS-598 - RSIS 02
* Autor				: mdiosesf
* ---------------------------------------------------------------------------------------------------
* Modificaciones
* Motivo            Fecha           Nombre                      Descripción
* ---------------------------------------------------------------------------------------------------				
* 
*/ 
package gob.osinergmin.siguoweb.util;
import java.math.BigInteger;
import java.net.Inet4Address;
import java.net.UnknownHostException;
import java.text.SimpleDateFormat;
import java.util.Date;

import javax.servlet.http.HttpServletRequest;
import gob.osinergmin.mdicommon.domain.dto.UsuarioDTO;

public class Constantes {
	
	public static final String CONSTANTE_ESTADO_ACTIVO = "1";
	
	/* OSINE_SFS-598 - RSIS 02 - Inicio */
	public static String fecha;
    public static String usuario;
    public static Long idPersonal;
    public static Long idPersonalSIGED;
    public static String identificadorRol;
    public static String terminal;
    public UsuarioDTO usuarioDTO;
    /* OSINE_SFS-598 - RSIS 02 - Fin */

	public static final String APPLICACION = "SIGUO";
	public static final String TIPO_DIRECCION_INSTALACION = "INSTALACIÓN";
	public static final String TIPO_DIRECCION_LEGAL = "LEGAL";
	public static final String TIPO_DIRECCION_NOTIFICACION = "NOTIFICACION";
	public static final String DOMINIO_TIPO_IDENTIFICACION = "TIPO_IDENTIFICACION";
	/* OSINE_SFS-598 - RSIS 11 - Inicio */
	public static final String DOMINIO_MES_FABRICACION="MES_FABRICACION";
	public static final String DOMINIO_UBICACION_TANQUE="UBICACION_TANQUE";
	public static final String UM_LONGITUD_DIAMETRO="m,mm";
	public static final String UM_COMPARTIMIENTO="gal.,L";
	public static final String UNIDAD_MEDIDA_POR_DEFECTO_DIAMETRO_LONGITUD="m";
	public static final String UNIDAD_MEDIDA_POR_DEFECTO_UM_COMPARTIMIENTO="gal.";
	public static final String UBICACION_POR_DEFECTO_ALMACENAMIENTO="ENTERRADO";
	/* OSINE_SFS-598 - RSIS 11 - Fin */
	/* OSINE_SFS-598 - RSIS 18 - Inicio */
	/************************************COMPONENTE ALMACENAMIENTO/ PROCESOS***************************************/
	public static final String DOMINIO_TIPO_TANQUE="TIPO_TANQUE";
	public static final String DOMINIO_TIPO_CERTIFICADO_TANQUE="CERTIFICADO_TANQUE";
	public static final String CODIGO_CERTIFICADO_TANQUE_CONFORMIDAD="CTAN01";
	public static final String CODIGO_CERTIFICADO_TANQUE_INSPECCION="CTAN02";
	public static final String DOMINIO_ENTIDAD_CERTIFICADORA_CONFORMIDAD="ENTIDAD_CONFORMIDAD";
	public static final String DOMINIO_ENTIDAD_CERTIFICADORA_INSPECCION="ENTIDAD_INSPECCION";
	public static final String DOMINIO_TIPO_CERTIFICADO_INSPECCION="InspeccionAPI510";
	public static final String DOMINIO_TIPO_CERTIFICADO_CONFORMIDAD="Conformidad";
	public static final String DOMINIO_TIPO_INSTALACION="TIPO_INSTALACION";
	public static final String SESION_LISTA_TANQUE = "LISTA_TANQ";
	public static final String SESION_USUARIO = "USER";
	public static final String ACCION_NUEVO = "insertar";
	public static final String ACCION_MODIFICAR = "modificar";
	public static final String ACCION_CONSULTAR = "consultar";
	public static final String ESTADO_VIGENTE = "Vigente";
	public static final String ESTADO_NO_VIGENTE = "No Vigente";
	public static final String APPLICACION_SPACE_SIGUO="SIGUO";
	public static final String CONSTANTE_ARCHIVO_CRITERIO = "archivoCriterio";
	
	/* OSINE_SFS-598 - RSIS 06 - Fin */
	public static final String ACCION_TIPO_NUEVO = "IN";
	public static final String ACCION_TIPO_MODIFICAR = "MO";
	public static final String ACCION_TIPO_VER = "CO";
	public static final String SESION_TIPO_ACCION = "tipo";
	public static final String SESION_UNIDAD_SUPERVISADA = "unidadOperativa";
	public static final String SESION_ACTIVIDAD = "actividad";	
	public static final String SESION_ID_UNIDAD_SUPERVISADA = "idUnidadSupervisada";
	public static final String SESION_ID_ACTIVIDAD = "idActividad";
	public static final String SESION_ESTADO_RHO = "RHO";
	public static final String DOMINIO_ESTADO_RHO = "ESTADO_RHO";
	public static final String CODIGO_VIGENTE_ESTADO_RHO = "RV";
	public static final String DOMINIO_TIPO_ESTABLECIMIENTO = "TIPO_ESTABLECIMIENTO";
	public static final String ACTIVIDAD_ESTACION_SERVICIO_GRIFO = "050";
	/* OSINE_SFS-598 - RSIS 06 - Inicio */
	
	public static final String TIPO_TANQUE_INICIAL="ESTACIONARIO";
	public static final String TIPO_INSTALACION_INICIAL="EN SUPERFICIE";
	
	public static final Long CAPACIDAD_ARCHIVO_CERTIFICADO_BYTE = 41943041L;
	public static final String CAPACIDAD_ARCHIVO_CERTIFICADO_MB ="40 MB";
	
	public static final String UNIDADES_MEDIDA_TANQUES="TANQUES";
	public static final String UNIDADES_MEDIDA_CERTIFICADOS ="CERTIFICADOS";
	public static final String UNIDADES_MEDIDA_AREA_PROCESO ="AREA_PROCESO";
	 public static final String CONSTANTE_INACTIVO = "0";
	/* OSINE_SFS-598 - RSIS 18 - Fin */
	/* OSINE_SFS-598 - RSIS 21 - Inicio */
	public static final String DOMINIO_TIPO_ELEMENTO_AREA_PROCESO="ELEMENTO_AREAPROCESO"; 
	public static final String DOMINIO_TIPO_SIST_ENVAS_AREA_PROCESO="SISTEMA_ENVASADO";
	public static final String PRODUCTOS_AREA_PROCESO ="AREA_PROCESO";
	/* OSINE_SFS-598 - RSIS 21 - Fin */
	/* OSINE_SFS-598 - RSIS 02 - Inicio */
    public static final String PERSONAL_UNIDAD_ORGANICA_DIVISION = "PERSONAL_UNIDAD_ORGANICA_DIVISION";
    public static final String PERSONAL_SIGLA_UNIDAD_ORGANICA_DIVISION = "PERSONAL_SIGLA_UNIDAD_ORGANICA_DIVISION";
    public static final String PERSONAL_DESCRIPCION_UNIDAD_ORGANICA_DIVISION = "PERSONAL_DESCRIPCION_UNIDAD_ORGANICA_DIVISION";
    public static final String PERSONAL_DESCRIPCION_UNIDAD_ORGANICA = "PERSONAL_DESCRIPCION_UNIDAD_ORGANICA";
    
    /* OSINE_SFS-598 - RSIS26 - Inicio */
    public static final String DOMINIO_UBICACION_ASPERSOR = "UBICACION_ASPERSOR";
    public static final String CODIGO_UBICACION_ASPERSOR_PLATAFORMA_ENVASADO = "UASP01";
    public static final String CODIGO_UBICACION_ASPERSOR_ZONA_CARGA = "UASP02";
    public static final String CODIGO_UBICACION_ASPERSOR_ZONA_DESCARGA = "UASP03";
    public static final String CODIGO_UBICACION_ASPERSOR_TANQUE = "UASP04";
   
    public static final String ASPERSOR_TIPO_TANQUE = "TANQUES";
    
    /* OSINE_SFS-598 - RSIS26 - Fin */
    
    /* OSINE_SFS-598 - RSIS26 - Inicio */
    // --> Tanque Constantes
    public static final String DOMINIO_APERTURA_VALVULA = "APERTURA_VALVULA";
    public static final String DOMINIO_SISTEMA_ACTIVACION = "SISTEMA_ACTIVACION";
    public static final String DOMINIO_COLOR = "COLOR";
    public static final String CODIGO_SISTEMA_ACTIVACION_RADIADOR_PILOTO = "SA01";
    public static final String ACTIVO = "ACTIVO";
    public static final String INACTIVO = "INACTIVO";
    public static final String ESTADO_ACTIVO = "1";
    public static final String ESTADO_INACTIVO = "0";
    /* OSINE_SFS-598 - Fin */
    public static final Long ID_ENTIDAD_GFHL=new Long(1);
    public static final Long ID_ENTIDAD_GO=new Long(2);
    public static final String UNIDAD_ORGANICA_COD_DEP_SIGA_GFHL = "H";
    public static final String UNIDAD_ORGANICA_SIGLA_GFHL = "GH";
    public static final String UNIDAD_ORGANICA_COD_DEP_SIGA_GO = "GOPH";
    public static final String UNIDAD_ORGANICA_SIGLA_GO = "GO";
    
    public static final String CONSTANTE_ACTIVO = "1";
    
    /* OSINE_SFS-598 - RSIS 26 - Inicio */
    public static final String APERTURA_VALVULA_MAN = "MAN";
    public static final String APERTURA_VALVULA_REM = "REM";
    public static final String APERTURA_VALVULA_AUT = "AUT";
    /* OSINE_SFS-598 - RSIS 26 - Inicio */
    
    /* OSINE_SFS-598 - RSIS 24 - Inicio */
    public static final String SESION_LISTA_BOMBA = "LISTA_BOMBA";
    public static final String DOMINIO_TIPO_BOMBA = "TIPO_BOMBA";
    public static final String DOMINIO_TIPO_MOTOR = "TIPO_MOTOR";
    public static final String DOMINIO_TIPO_MATERIAL = "TIPO_MATERIAL";
 
    
    public static final String TIPO_BOMBA_INICIAL = "CENTRIFUGA HORIZONTAL";
    public static final String TIPO_MOTOR_INICIAL = "DIESEL";
    public static final String UM_POTENCIA_INICIAL = "HP";
    public static final String TIPO_MATERIAL_INICIAL = "CONCRETO";
    public static final String IDENTIFICADOR_POTENCIA_MOTOR = "POTENCIA_MOTOR";
    
    public static final String UM_CAUDAL_NOMINAL = "GPM";
    public static final String UM_PRESION_NOMINAL = "PSI";
    public static final String UM_VELOCIDAD_MOTOR = "RPM";
    public static final String UM_METROS3 = "m3";
   
   
    /* OSINE_SFS-598 - RSIS 24 - Fin */
    
    /* OSINE_SFS-598 - RSIS 28 - Inicio */
    public static final String CODIGO_UBICACION_ROCIADOR_CUARTO_BOMBAS_CONTRA_INCENDIO = "URO01";
    public static final String CODIGO_UBICACION_ROCIADOR_PLATAFORMA_ENVASADO = "URO02";
    public static final String DOMINIO_UBICACION_ROCIADOR = "UBICACION_ROCIADOR";
    public static final String CUARTO_BOMBAS_CONTRA_INCENDIO = "CUARTO DE BOMBAS CONTRA INCENDIO";
    public static final String PLATAFORMA_ENVASADO = "PLATAFORMA DE ENVASADO";
    public static final String COLOR_ROCIADOR = "COLOR";
    public static final String SESION_LISTA_ROCIADOR = "LISTA_ROCIADOR";
   
    public static final String VALOR_RADIO1_INICIAL = "1";
    public static final String VALOR_RADIO2_INICIAL = "0";
    public static final String UM_TEMPERATURA = "°C";
    /* OSINE_SFS-598 - RSIS 28 - Fin */
     
    /* OSINE_SFS-598 - RSIS 24 - Inicio */
    public static final String SESION_LISTA_ALMACEN_AGUA = "LISTA_ALMACENAMIENTO";
    public static final String ESPACIO = " ";
    public static final String ABREVITURA_POTENCIA_MOTOR_HP = "HP";
    /* OSINE_SFS-598 - RSIS 24 - Fin */
    
    /* RSIS9 - Inicio*/
    public static final String DOMINIO_TIPO_VIA = "TIPO_VIA";
    public static final String DOMINIO_TIPO_DIRECCION = "TIPO_DIRECCION";
    public static final String DOMINIO_TIPO_COORDENADA = "TIPO_COORDENADA";
    public static final String COL_ID_UNIDAD_SUPERVISADA = "idUnidadSupervisada";
    /* RSIS9 - Fin*/

    // REQF-001 - BITMINDS - Inicio
    public static final String DOMINIO_TIPO_ESTADO_TANCL = "TIPO_ESTADO_TANCL";
    public static final String CODIGO_TIPO_ESTADO_TANCL_OPERATIVO = "TETCL-01";
    public static final String CODIGO_TIPO_ESTADO_TANCL_OPERATIVOPARCIAL = "TETCL-02";
    public static final String CODIGO_TIPO_ESTADO_TANCL_INOPERATIVO = "TETCL-03";
    public static final String DOMINIO_TIPO_TANQUE_TANCL = "TIPO_TANQUE_TANCL";
    public static final String CODIGO_TIPO_TANQUE_TANCL_CILINDRICO = "TTTCL-01";
    public static final String CODIGO_TIPO_TANQUE_TANCL_ELIPTICO = "TTTCL-02";
    public static final String CODIGO_TIPO_TANQUE_TANCL_RECTANGULAR = "TTTCL-03";
    public static final String CODIGO_TIPO_TANQUE_TANCL_CUADRADO = "TTTCL-04";
    public static final String DOMINIO_TIPO_ESTADO_PRODUCTO = "TIPO_ESTADO_PRODUCTO";
    public static final String CODIGO_TIPO_ESTADO_PRODUCTO_OPERATIVO = "TEPROD-01";
    public static final String CODIGO_TIPO_ESTADO_PRODUCTO_INOPERATIVO = "TEPROD-02";
    public static final String DOMINIO_TIPO_PARED = "TIPO_PARED";
    public static final String DOMINIO_TIPO_MATERIAL_TANQUE_CL = "TIPO_MAT_TANQUECL";
    public static final String DOMINIO_TIPO_INSTALACION_TANQUE_CL = "TIPO_INSTALACION";
    // REQF-001 - BITMINDS - Fin
    // REQF-002 - BITMINDS - Inicio
    public static final String DOMINIO_TIPO_ESTADO_TANGLP = "TIPO_ESTADO_TANGLP";
    public static final String CODIGO_TIPO_ESTADO_TANGLP_OPERATIVO = "TETGLP-01";
    public static final String ABREVIATURA_UM_CAPACIDAD = "gal.,L";
    public static final String DOMINIO_TIPO_TANQUE_GLP = "TIPO_TANQUE_GLP";
    public static final String ABREVIATURA_TIPO_TANQUE_GLP_UM_LONGITUD_DIAMETRO="m,cm";
    public static final String DOMINIO_TIPO_ACERO = "TIPO_ACERO";
    public static final String ABREVIATURA_TIPO_ACERO_UM_ESPESOR="mm";
    public static final String DOMINIO_TIPO_NORMA_DISENIOFABRICACION = "TIPO_NORMA_DISFAB";
    public static final String DOMINIO_TIPO_CERTIFICADOR = "TIPO_CERTIFICADOR";
    public static final String DOMINIO_TIPO_INSTALACION_TANQUE_GLP = "TIPO_INSTALACION";
    // REQF-002 - BITMINDS - Fin
    // REQF-005 - BITMINDS - Inicio
    public static final String DOMINIO_TIPO_ESTADO_CILGNV = "TIPO_ESTADO_CILGNV";
    public static final String CODIGO_TIPO_ESTADO_CILGNV_OPERATIVO = "TECGNV-01";
    public static final String ABREVIATURA_UNIDAD_MEDIDA_CILGNV = "gal.";
    public static final String DOMINIO_PAIS = "PAIS";
    public static final String DOMINIO_TIPO_CILINDRO_CILGNV = "TIPO_CILINDRO_CILGNV";
    public static final String DOMINIO_TIPO_MATERIAL_CILGNV = "TIPO_MATERIAL_CILGNV";
    public static final String DOMINIO_TIPO_RES_RPRB_CILGNV = "TIPO_RES_RPRB_CILGNV";
    public static final String DOMINIO_CANT_MAX_CIL_X_MOD_CILGNV = "CANT_MAX_CIL_CILGNV";
    public static final String CODIGO_CANT_MAX_CIL_X_MOD_CILGNV = "CMCCGNV";
    // REQF-005 - BITMINDS - Fin
    // REQF-006 - BITMINDS - Inicio
    public static final String DOMINIO_TIPO_ESTADO_CILCL = "TIPO_ESTADO_CILCL";
    public static final String CODIGO_TIPO_ESTADO_CILCL_OPERATIVO = "TECCL-01";
    // REQF-006 - BITMINDS - Fin
    // REQF-007 - BITMINDS - Inicio
    public static final String DOMINIO_UNID_OPER_COMP_ALMA = "UNID_OPER_COMP_ALMA";
    // REQF-007 - BITMINDS - Fin

    public static String getFecha() {
        Date today = new Date();
        SimpleDateFormat DATE_FORMAT = new SimpleDateFormat("dd/MM/yyyy");
        String prefix = DATE_FORMAT.format(today);
        Constantes.fecha=prefix;
        return Constantes.fecha;
    }
    public static String getUsuario(HttpServletRequest request) {
        String usuario = ((String) request.getSession().getAttribute("j_username"));
        Constantes.usuario=usuario;
        return Constantes.usuario;
    }
    public static Long getIdPersonal(HttpServletRequest request) {
        Long idPersonal = (Long) request.getSession().getAttribute("idPersonal");
        Constantes.idPersonal=idPersonal;
        return Constantes.idPersonal;
    } 
    public static String getIdentificadorRol(HttpServletRequest request) {
        String identificadorRol = (String) request.getSession().getAttribute("identificadorRol");
        Constantes.identificadorRol=identificadorRol;
        return Constantes.identificadorRol;
    } 
    public static Long getIdPersonalSIGED(HttpServletRequest request) {
        Constantes.idPersonalSIGED=(Long) request.getSession().getAttribute("idPersonalSiged");
        return Constantes.idPersonalSIGED;
    } 
    public static String getTerminal() throws UnknownHostException{
        return Inet4Address.getLocalHost().getHostAddress();
    }
    public static UsuarioDTO getUsuarioDTO(HttpServletRequest request) throws UnknownHostException{
        UsuarioDTO retorno=new UsuarioDTO();
        retorno.setCodigo(getUsuario(request));
        retorno.setTerminal(getTerminal());
        return retorno;
    }    
    /* OSINE_SFS-598 - RSIS 02 - Fin */
    
   
    /************************************COMPONENTE DESPACHO***************************************/
    /* OSINE_SFS-598 - RSIS 15 - Inicio */
    /*********SECCION ISLA***********/
	public static final String SESION_LISTA_ISLA = "LISTA_ISL";
	public static final String DOMINIO_RADIO_GIRO = "RADIO_GIRO";
	public static final String TEXTO_LADO1 = "Un Lado";
	public static final String TEXTO_LADO2 = "Dos Lados";
	public static final String ESTADO_MECANICO_SI = "SI";
	public static final String ESTADO_MECANICO_NO = "NO";
	public static final String ESTADO_ELECTRICO_SI = "SI";
	public static final String ESTADO_ELECTRICO_NO = "NO";
	
	public static final String UN_LADO = "UN LADO";
	public static final String LADO1 = "LADO 1";
	public static final String LADO2 = "DOS LADOS";
	public static final String LADO_1 = "LADO 1";
	public static final String LADO_2 = "LADO 2";
	public static final String UM_RADIO_GIRO = "m";
	
	/*OSINE_SFS-598 - RSIS 16 - Inicio */
	public static final String DOMINIO_LADO = "LADO";
	
	public static final String DOMINIO_TIPO_DESPACHO = "TIPO_DESPACHO";
	public static final String DESCRIPCION_SURTIDOR = "SURTIDOR";
	public static final String DESCRIPCION_DISPENSADOR = "DISPENSADOR";
	
	/*OSINE_SFS-598 - RSIS 17 - Inicio */
	public static final String CODIGO_LADO1 = "LAD01";
	public static final String CODIGO_LADO2 = "LAD02";
	
	/* OSINE_SFS-598 - RSIS 8 - Inicio */
	public static final String DOMINIO_TIPO_DOCUMENTO = "TIPO_DOCUMENTO";
	public static final String APLICACION_SGLSS = "SGLSS";
	public static final String DOMINIO_TIPO_CONTACTO = "TIPO_CONTACTO";
	public static final String DOMINIO_TIPO_REPRESENTANTE = "TIPO_REPRESENTANTE";
	public static final String REPRESENTANTE_LEGAL = "LEGAL";
	public static final String DATO_CONTACTO = "DAT.CONT";
	public static final Integer TAMANO_MINIMO = 0;
	/* OSINE_SFS-598 - RSIS 8 - Fin */	
	/* OSINE_SFS-598 - RSIS 10 - Inicio */
	public static final String ID_PRINCIPAL_DATO_CONTACTO = "1";
	/* OSINE_SFS-598 - RSIS 10 - Fin */
}

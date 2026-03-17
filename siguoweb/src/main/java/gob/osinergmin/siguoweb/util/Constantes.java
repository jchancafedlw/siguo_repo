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
import gob.osinergmin.mdicommon.domain.dto.UsuarioDTO;

import java.net.Inet4Address;
import java.net.UnknownHostException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

import javax.servlet.http.HttpServletRequest;

public class Constantes {
	
	public static final String CONSTANTE_ESTADO_ACTIVO = "1";
	public static final String CONSTANTE_ESTADO_INACTIVO = "0";
	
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
	public static final String ACCION_ELIMINAR = "eliminar";
	public static final String ESTADO_VIGENTE = "Vigente";
	public static final String ESTADO_NO_VIGENTE = "No Vigente";
	public static final String APPLICACION_SPACE_SIGUO="SIGUO";
	public static final String CONSTANTE_ARCHIVO_CRITERIO = "archivoCriterio";
    
	/* OSINE_SFS-598 - RSIS 06 - Fin */
	public static final String ACCION_TIPO_NUEVO = "IN";
	public static final String ACCION_TIPO_MODIFICAR = "MO";
	public static final String ACCION_TIPO_ELIMINAR = "EL";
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
    public static final String ESTADO_TODOS = "X";
    public static final String VALOR_SI = "S";
    public static final String VALOR_NO = "N";
    
    public String getESTADO_ACTIVO(){
		return ESTADO_ACTIVO;
	}
    
    public String getESTADO_INACTIVO(){
		return ESTADO_INACTIVO;
	}
    
    public String getESTADO_TODOS(){
		return ESTADO_TODOS;
	}
    
    public String getVALOR_SI(){
		return VALOR_SI;
	}
    
    public String getVALOR_NO(){
		return VALOR_NO;
	}
    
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
    
    public static final String DOMINIO_TIPO_ESTADO_CILGNC = "TIPO_ESTADO_CILGNC";
    public static final String CODIGO_TIPO_ESTADO_CILGNC_OPERATIVO = "TECGNC-01";
    public static final String DOMINIO_TIPO_RES_RPRB_CILGNC = "TIPO_RES_RPRB_CILGNC";
    public static final String DOMINIO_TIPO_CILINDRO_CILGNC = "TIPO_CILINDRO_CILGNC";
    public static final String DOMINIO_TIPO_MATERIAL_CILGNC = "TIPO_MATERIAL_CILGNC";
    
    
    // REQF-001 - TECHERA - Inicio
//    public static final String DOMINIO_TIPO_MATERIAL_CILGNC = "TIPO_MATERIAL_CILGNC";
//    public static final String DOMINIO_TIPO_CILINDRO_CILGNC = "TIPO_CILINDRO_CILGNC";
    
//    public static final String DOMINIO_TIPO_RES_RPRB_CILGNC = "TIPO_RES_RPRB_CILGNC";
//    public static final String DOMINIO_TIPO_ESTADO_CILGNC = "TIPO_ESTADO_CILGNC";
//    public static final String CODIGO_CANT_MAX_CIL_X_MOD_CILGNC = "CMCCGNC";
//    public static final String CODIGO_TIPO_ESTADO_CILGNC_OPERATIVO = "TECGNC-01";
//    public static final String ABREVIATURA_UNIDAD_MEDIDA_CILGNC = "gal.";
    // REQF-001 - TECHERA - Fin
    
    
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
    
    public static String getFechaNew() {
        Date today = new Date();
        SimpleDateFormat sdf = new SimpleDateFormat("dd 'de' MMMM 'de' yyyy", new Locale("es", "PE"));
        String fechaFormateada = sdf.format(today);

        Constantes.fecha = "Lima, " + fechaFormateada;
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
	public static final String DOMINIO_CANT_MAXIMA_REG_RACK = "CANT_MAXIMA_REG_RACK";
	public static final Long VALOR_CANT_MAXIMA_REG_RACK_TEMP = new Long(3);
	public static final String CODIGO_TINS01 = "TINS01";
	public static final String UM_PRESION="PSI";
	public static final String UM_PRESION_CILINDRO="PSI,MPA,BAR";
	public static final Integer CANTIDAD_ANIOS_SUMAR = new Integer(5);
	public static final String DOMINIO_RAN_CAP_TOT_TANQ_GLP = "RAN_CAP_TOT_TANQ_GLP";
	public static final String DOMINIO_ORG_INS_ACR_INACAL = "ORG_INS_ACR_INACAL";
	public static final String DOMINIO_CANT_ANIOS_SUM_FEC_PROX_REPRUEBA = "CANT_ANIOS_SUM_REP";
	public static final String DOMINIO_CAPACIDAD_MAXIMA_CILINDRO_CL = "CAP_MAX_CILINDRO_CL";
	
	public static final String APLICACION_SIGUO = "SIGUO";
	public static final String FECHA_MINIMA = "01/01/1000";
	
	public static final String NOMBRE_SI = "Sí";
    public static final String NOMBRE_NO = "No";
	public static final String NOMBRE_ESTADO_ACTIVO = "Activo";
    public static final String NOMBRE_ESTADO_INACTIVO = "Inactivo";
    
    public String getNOMBRE_SI(){
		return NOMBRE_SI;
	}
    
    public String getNOMBRE_NO(){
		return NOMBRE_NO;
	}
    
    public String getNOMBRE_ESTADO_ACTIVO(){
		return NOMBRE_ESTADO_ACTIVO;
	}
	
	public String getNOMBRE_ESTADO_INACTIVO(){
		return NOMBRE_ESTADO_INACTIVO;
	}
	
	public static final String CODIGO_TIPO_OPERACION_INVENTARIO_COMBUSTIBLES_MODIFICACION = "M";
	
	public static final String CONSTANTE_CODIGO_TANQUE_CL_ESTADO_OPERATIVO = "1381";
    public static final String CONSTANTE_CODIGO_TANQUE_CL_ESTADO_OPERATIVO_PARCIAL = "1382";
    public static final String CONSTANTE_CODIGO_TANQUE_CL_ESTADO_INOPERATIVO = "1383";
    public static final String CONSTANTE_CODIGO_TANQUE_CL_ESTADO_PRODUCTO_OPERATIVO = "1388";
    public static final String CONSTANTE_CODIGO_TANQUE_CL_ESTADO_PRODUCTO_INOPERATIVO = "1389";
    public static final String CONSTANTE_CODIGO_TANQUE_CL_ESTADO_PRODUCTO_ABANDONO = "1390";
    public static final String CONSTANTE_CODIGO_TANQUE_CL_ESTADO_PRODUCTO_MANTENIMIENTO = "1391";
	
    //constante de código de color por defecto de los productos
    public static final String DOMINIO_COLOR_POR_DEFECTO_PRODUCTO = "CO_COL_DEF_PRODUCTO";
    public static final String CODIDO_COLOR_POR_DEFECTO_PRODUCTO = "CP";
    
	//constantes de tipos de niveles de existencia de combustible
	public static final String DOMINIO_TIPOS_NIVEL_EXISTENCIA_COMBUSTIBLE = "TIP_NIVEL_EXIST_COMB";
	public static final String CODIGO_TIPO_NIVEL_EXISTENCIA_COMBUSTIBLE_POR_DEPARTAMENTO = "1D";
	public static final String CODIGO_TIPO_NIVEL_EXISTENCIA_COMBUSTIBLE_POR_PROVINCIA = "2P";
	public static final String CODIGO_TIPO_NIVEL_EXISTENCIA_COMBUSTIBLE_POR_DISTRITO = "3X";
	public static final String CODIGO_TIPO_NIVEL_EXISTENCIA_COMBUSTIBLE_POR_ZONA_GEOGRAFICA = "4Z";
	public static final String CODIGO_TIPO_NIVEL_EXISTENCIA_COMBUSTIBLE_POR_EVP = "5E";
	public static final String CODIGO_TIPO_NIVEL_EXISTENCIA_COMBUSTIBLE_POR_COMPARTIMIENTO = "6C";
	
	public String getCODIGO_TIPO_NIVEL_EXISTENCIA_COMBUSTIBLE_POR_DEPARTAMENTO(){
		return CODIGO_TIPO_NIVEL_EXISTENCIA_COMBUSTIBLE_POR_DEPARTAMENTO;
	}
	
	public String getCODIGO_TIPO_NIVEL_EXISTENCIA_COMBUSTIBLE_POR_PROVINCIA(){
		return CODIGO_TIPO_NIVEL_EXISTENCIA_COMBUSTIBLE_POR_PROVINCIA;
	}
	
	public String getCODIGO_TIPO_NIVEL_EXISTENCIA_COMBUSTIBLE_POR_DISTRITO(){
		return CODIGO_TIPO_NIVEL_EXISTENCIA_COMBUSTIBLE_POR_DISTRITO;
	}
	
	public String getCODIGO_TIPO_NIVEL_EXISTENCIA_COMBUSTIBLE_POR_ZONA_GEOGRAFICA(){
		return CODIGO_TIPO_NIVEL_EXISTENCIA_COMBUSTIBLE_POR_ZONA_GEOGRAFICA;
	}
	
	public String getCODIGO_TIPO_NIVEL_EXISTENCIA_COMBUSTIBLE_POR_EVP(){
		return CODIGO_TIPO_NIVEL_EXISTENCIA_COMBUSTIBLE_POR_EVP;
	}
	
	public String getCODIGO_TIPO_NIVEL_EXISTENCIA_COMBUSTIBLE_POR_COMPARTIMIENTO(){
		return CODIGO_TIPO_NIVEL_EXISTENCIA_COMBUSTIBLE_POR_COMPARTIMIENTO;
	}
	
	//constantes de tipos de umbral de alertas por nivel de existencia de combustible
	public static final String DOMINIO_TIPOS_UMBRAL_ALERTAS_NIVEL_EXISTENCIA_COMBUSTIBLE = "TIP_UMB_ALE_EXI_COMB";
	public static final String CODIGO_TIPO_UMBRAL_ALERTAS_NIVEL_EXISTENCIA_COMBUSTIBLE_NUMERO = "1N";
	public static final String CODIGO_TIPO_UMBRAL_ALERTAS_NIVEL_EXISTENCIA_COMBUSTIBLE_PORCENTAJE = "2P";
	
	public String getCODIGO_TIPO_UMBRAL_ALERTAS_NIVEL_EXISTENCIA_COMBUSTIBLE_NUMERO(){
		return CODIGO_TIPO_UMBRAL_ALERTAS_NIVEL_EXISTENCIA_COMBUSTIBLE_NUMERO;
	}
	
	public String getCODIGO_TIPO_UMBRAL_ALERTAS_NIVEL_EXISTENCIA_COMBUSTIBLE_PORCENTAJE(){
		return CODIGO_TIPO_UMBRAL_ALERTAS_NIVEL_EXISTENCIA_COMBUSTIBLE_PORCENTAJE;
	}
	
	//constantes de riesgos por nivel de existencia de combustible
	public static final String DOMINIO_RIESGOS_NIVEL_EXISTENCIA_COMBUSTIBLE = "RIESGO_NIV_EXIS_COMB";
	public static final String CODIGO_RIESGO_NIVEL_EXISTENCIA_COMBUSTIBLE_ALTO = "1A";
	public static final String CODIGO_RIESGO_NIVEL_EXISTENCIA_COMBUSTIBLE_MEDIO = "2M";
	public static final String CODIGO_RIESGO_NIVEL_EXISTENCIA_COMBUSTIBLE_BAJO = "3B";
	public static final String CODIGO_NIVEL_EXISTENCIA_COMBUSTIBLE_ADECUADO = "4O";
	public static final String NOMBRE_NIVEL_EXISTENCIA_COMBUSTIBLE_RIESGO_ALTO = "NIVEL CON RIESGO ALTO";
	public static final String NOMBRE_NIVEL_EXISTENCIA_COMBUSTIBLE_RIESGO_MEDIO = "NIVEL CON RIESGO MEDIO";
	public static final String NOMBRE_NIVEL_EXISTENCIA_COMBUSTIBLE_RIESGO_BAJO = "NIVEL CON RIESGO BAJO";
	public static final String NOMBRE_NIVEL_EXISTENCIA_COMBUSTIBLE_ADECUADO = "NIVEL ADECUADO";
	
	public String getCODIGO_RIESGO_NIVEL_EXISTENCIA_COMBUSTIBLE_ALTO(){
		return CODIGO_RIESGO_NIVEL_EXISTENCIA_COMBUSTIBLE_ALTO;
	}
	
	public String getCODIGO_RIESGO_NIVEL_EXISTENCIA_COMBUSTIBLE_MEDIO(){
		return CODIGO_RIESGO_NIVEL_EXISTENCIA_COMBUSTIBLE_MEDIO;
	}
	
	public String getCODIGO_RIESGO_NIVEL_EXISTENCIA_COMBUSTIBLE_BAJO(){
		return CODIGO_RIESGO_NIVEL_EXISTENCIA_COMBUSTIBLE_BAJO;
	}
	
	public String getCODIGO_NIVEL_EXISTENCIA_COMBUSTIBLE_ADECUADO(){
		return CODIGO_NIVEL_EXISTENCIA_COMBUSTIBLE_ADECUADO;
	}
	
	public String getNOMBRE_NIVEL_EXISTENCIA_COMBUSTIBLE_RIESGO_ALTO(){
		return NOMBRE_NIVEL_EXISTENCIA_COMBUSTIBLE_RIESGO_ALTO;
	}
	
	public String getNOMBRE_NIVEL_EXISTENCIA_COMBUSTIBLE_RIESGO_MEDIO(){
		return NOMBRE_NIVEL_EXISTENCIA_COMBUSTIBLE_RIESGO_MEDIO;
	}
	
	public String getNOMBRE_NIVEL_EXISTENCIA_COMBUSTIBLE_RIESGO_BAJO(){
		return NOMBRE_NIVEL_EXISTENCIA_COMBUSTIBLE_RIESGO_BAJO;
	}
	
	public String getNOMBRE_NIVEL_EXISTENCIA_COMBUSTIBLE_ADECUADO(){
		return NOMBRE_NIVEL_EXISTENCIA_COMBUSTIBLE_ADECUADO;
	}
	
	//constantes de riesgos por nivel de existencia de combustible
	public static final String DOMINIO_FRECUENCIAS_ENVIO_EMAILS_ALERTA_NIVEL_EXISTENCIA_COMBUSTIBLE = "FREC_ALER_EXIST_COMB";
	public static final String CODIGO_FRECUENCIA_ENVIO_EMAILS_ALERTA_NIVEL_EXISTENCIA_COMBUSTIBLE_DIARIA = "1D";
	public static final String CODIGO_FRECUENCIA_ENVIO_EMAILS_ALERTA_NIVEL_EXISTENCIA_COMBUSTIBLE_SEMANAL = "2S";
	public static final String CODIGO_FRECUENCIA_ENVIO_EMAILS_ALERTA_NIVEL_EXISTENCIA_COMBUSTIBLE_MENSUAL = "3M";
	
	public String getCODIGO_FRECUENCIA_ENVIO_EMAILS_ALERTA_NIVEL_EXISTENCIA_COMBUSTIBLE_DIARIA(){
		return CODIGO_FRECUENCIA_ENVIO_EMAILS_ALERTA_NIVEL_EXISTENCIA_COMBUSTIBLE_DIARIA;
	}
	
	public String getCODIGO_FRECUENCIA_ENVIO_EMAILS_ALERTA_NIVEL_EXISTENCIA_COMBUSTIBLE_SEMANAL(){
		return CODIGO_FRECUENCIA_ENVIO_EMAILS_ALERTA_NIVEL_EXISTENCIA_COMBUSTIBLE_SEMANAL;
	}
	
	public String getCODIGO_FRECUENCIA_ENVIO_EMAILS_ALERTA_NIVEL_EXISTENCIA_COMBUSTIBLE_MENSUAL(){
		return CODIGO_FRECUENCIA_ENVIO_EMAILS_ALERTA_NIVEL_EXISTENCIA_COMBUSTIBLE_MENSUAL;
	}
	
	//constantes de tipos de reporte del RIC
	public static final String DOMINIO_TIPOS_REPORTE_RIC = "TIPO_REPORTE_RIC";
	public static final String CODIGO_TIPO_REPORTE_RIC_CONSULTA_REGISTROS_DIARIOS = "1R";
	public static final String CODIGO_TIPO_REPORTE_RIC_REGISTROS_HORA_CORTE_FUERA_RANGO = "2H";
	public static final String CODIGO_TIPO_REPORTE_RIC_RANKING_MODIFICACIONES_RIC = "3M";
	public static final String CODIGO_TIPO_REPORTE_RIC_RANKING_MENSAJES_CONFIRMACION_HORA_CORTE_RIC = "4H";
	public static final String CODIGO_TIPO_REPORTE_RIC_MODIFICACIONES_CAPACIDAD_COMPRA_SCOP = "5S";
	
	public String getCODIGO_TIPO_REPORTE_RIC_CONSULTA_REGISTROS_DIARIOS(){
		return CODIGO_TIPO_REPORTE_RIC_CONSULTA_REGISTROS_DIARIOS;
	}
	
	public String getCODIGO_TIPO_REPORTE_RIC_REGISTROS_HORA_CORTE_FUERA_RANGO(){
		return CODIGO_TIPO_REPORTE_RIC_REGISTROS_HORA_CORTE_FUERA_RANGO;
	}
	
	public String getCODIGO_TIPO_REPORTE_RIC_RANKING_MODIFICACIONES_RIC(){
		return CODIGO_TIPO_REPORTE_RIC_RANKING_MODIFICACIONES_RIC;
	}
	
	public String getCODIGO_TIPO_REPORTE_RIC_RANKING_MENSAJES_CONFIRMACION_HORA_CORTE_RIC(){
		return CODIGO_TIPO_REPORTE_RIC_RANKING_MENSAJES_CONFIRMACION_HORA_CORTE_RIC;
	}
	
	public String getCODIGO_TIPO_REPORTE_RIC_MODIFICACIONES_CAPACIDAD_COMPRA_SCOP(){
		return CODIGO_TIPO_REPORTE_RIC_MODIFICACIONES_CAPACIDAD_COMPRA_SCOP;
	}
	
	//constantes de tipos de umbral de alertas por nivel de existencia de combustible
	public static final String DOMINIO_UMBRALES_DEFAULT_NIVELES_EXISTENCIA_COMBUSTIBLE = "UMB_DEF_NIV_EXI_COMB";
	public static final String CODIGO_UMBRAL_DEFAULT_NIVELES_EXISTENCIA_COMBUSTIBLE_RIESGO_ALTO = "RA";
	public static final String CODIGO_UMBRAL_DEFAULT_NIVELES_EXISTENCIA_COMBUSTIBLE_RIESGO_MEDIO = "RM";
	public static final String CODIGO_UMBRAL_DEFAULT_NIVELES_EXISTENCIA_COMBUSTIBLE_RIESGO_BAJO = "RB";
	
	//otras constantes de dominios del RIC
	public static final String DOMINIO_CANALES_REGISTRO_INVENTARIO_COMBUSTIBLES = "CANAL_REG_INV_COMB";
    public static final String DOMINIO_TIPOS_OPERACION_INVENTARIO_COMBUSTIBLES = "TIPO_OPER_INV_COMB";
    
    //otras constantes de dominios del SIGUO
    public static final String DOMINIO_TIPOS_DIRECCION = "TIPO_DIRECCION";
    public static final String CODIGO_TIPO_DIRECCION_INSTALACION = "TDIR02";
    public static final String DOMINIO_ESTADOS_PRODUCTO_COMPARTIMIENTO = "TIPO_ESTADO_PRODUCTO";
    public static final String CODIGO_ESTADO_PRODUCTO_COMPARTIMIENTO_OPERATIVO = "TEPROD-01";
    public static final String DOMINIO_ESTADOS_TANQUE_CL = "TIPO_ESTADO_TANCL";
    public static final String CODIGO_ESTADO_TANQUE_CL_OPERATIVO = "TETCL-01";
    public static final String CODIGO_ESTADO_TANQUE_CL_OPERATIVO_PARCIAL = "TETCL-02";
    
    //constantes de extensiones de archivos
  	public static final String EXTENSION_ARCHIVO_PDF = "pdf";
  	public static final String EXTENSION_ARCHIVO_DOC = "doc";
  	public static final String EXTENSION_ARCHIVO_DOCX = "docx";
  	public static final String EXTENSION_ARCHIVO_XLS = "xls";
  	public static final String EXTENSION_ARCHIVO_XLSX = "xlsx";
  	public static final String EXTENSION_ARCHIVO_TXT = "txt";
  	public static final String EXTENSION_ARCHIVO_ZIP = "zip";
  	public static final String EXTENSION_ARCHIVO_RAR = "rar";
  	public static final String EXTENSION_ARCHIVO_XML = "xml";
  	public static final String EXTENSION_ARCHIVO_JPG = "jpg";
  	public static final String EXTENSION_ARCHIVO_JPEG = "jpeg";
  	public static final String EXTENSION_ARCHIVO_BMP = "bmp";
  	public static final String EXTENSION_ARCHIVO_PNG = "png";
  	public static final String EXTENSION_ARCHIVO_GIF = "gif";
  	public static final String EXTENSION_ARCHIVO_JASPER = "jrxml";
  	
  	public String getEXTENSION_ARCHIVO_PDF(){
		return EXTENSION_ARCHIVO_PDF;
	}
  	
  	public String getEXTENSION_ARCHIVO_DOC(){
		return EXTENSION_ARCHIVO_DOC;
	}
  	
  	public String getEXTENSION_ARCHIVO_DOCX(){
		return EXTENSION_ARCHIVO_DOCX;
	}
  	
  	public String getEXTENSION_ARCHIVO_XLS(){
		return EXTENSION_ARCHIVO_XLS;
	}
  	
  	public String getEXTENSION_ARCHIVO_XLSX(){
		return EXTENSION_ARCHIVO_XLSX;
	}
  	
  	public String getEXTENSION_ARCHIVO_TXT(){
		return EXTENSION_ARCHIVO_TXT;
	}
  	
  	public String getEXTENSION_ARCHIVO_ZIP(){
		return EXTENSION_ARCHIVO_ZIP;
	}
  	
  	public String getEXTENSION_ARCHIVO_RAR(){
		return EXTENSION_ARCHIVO_RAR;
	}
  	
  	public String getEXTENSION_ARCHIVO_XML(){
		return EXTENSION_ARCHIVO_XML;
	}
  	
  	public String getEXTENSION_ARCHIVO_JPG(){
		return EXTENSION_ARCHIVO_JPG;
	}
  	
  	public String getEXTENSION_ARCHIVO_JPEG(){
		return EXTENSION_ARCHIVO_JPEG;
	}
  	
  	public String getEXTENSION_ARCHIVO_BMP(){
		return EXTENSION_ARCHIVO_BMP;
	}
  	
  	public String getEXTENSION_ARCHIVO_PNG(){
		return EXTENSION_ARCHIVO_PNG;
	}
  	
  	public String getEXTENSION_ARCHIVO_GIF(){
		return EXTENSION_ARCHIVO_GIF;
	}
  	
  	public String getEXTENSION_ARCHIVO_JASPER(){
		return EXTENSION_ARCHIVO_JASPER;
	}
  	
  	//constantes de tipo de confirmación de registro diario por unidad supervisada
  	public static String CODIGO_TIPO_CONFIRMACION_REGISTRO_DIARIO_INVENTARIO_COMBUSTIBLES_UNIDAD_SUPERVISADA_POR_HORA_CORTE = "H";
  	public static String NOMBRE_TIPO_CONFIRMACION_REGISTRO_DIARIO_INVENTARIO_COMBUSTIBLES_UNIDAD_SUPERVISADA_POR_HORA_CORTE = "Por hora de corte";
  	//constantes de aplicación de prueba de hermeticidad 
  	public static String TIPO_INSTALACION_APLICA_PRUEBA_HERMETICIDAD = "APLICA_PRUEB_HERMET";
  	public static String PARAMETRO_APLICA_FECHA_HERMETICIDAD_SI = "S";
  	public static String PARAMETRO_APLICA_FECHA_HERMETICIDAD_NO = "N";
  	//constantes de aplicación de listado de empresas acreditados por el INACAL.
  	public static String DOMINIO_TIPO_PRUEBA = "TIPO_PRUEBA";
  	public static String CODIGO_TPGLP = "TPGLP";
  	public static final String APPLICACION_SIBAD = "SIBAD";
  	
  	//constantes de operaciones de modificación de capacidad de compra en el SCOP
  	public static final String DOMINIO_TIPOS_OPERACION_MODIFICACION_CAPACIDAD_COMPRA_UO = "TIPO_OPERACION_MODIFICACION_CAPACIDAD_COMPRA_UO";
  	public static final String CODIGO_TIPO_OPERACION_MODIFICACION_CAPACIDAD_COMPRA_UO_BLOQUEO = "B";
  	public static final String CODIGO_TIPO_OPERACION_MODIFICACION_CAPACIDAD_COMPRA_UO_DESBLOQUEO = "D";
  	public static final String DOMINIO_ESTADOS_OPERACION_MODIFICACION_CAPACIDAD_COMPRA_UO = "ESTADO_OPERACION_MODIFICACION_CAPACIDAD_COMPRA_UO";
  	public static final String CODIGO_ESTADO_OPERACION_MODIFICACION_CAPACIDAD_COMPRA_UO_REGISTRADO = "R";
  	public static final String CODIGO_ESTADO_OPERACION_MODIFICACION_CAPACIDAD_COMPRA_UO_LEVANTADO = "L";
  	public static final String DOMINIO_ESTADOS_CAUSAL_BLOQUEO_CAPACIDAD_COMPRA_UO = "ESTADO_CAUSAL_BLOQUEO_CAPACIDAD_COMPRA_UO";
  	public static final String CODIGO_ESTADO_CAUSAL_BLOQUEO_CAPACIDAD_COMPRA_UO_ACTIVA = "A";
  	public static final String CODIGO_ESTADO_CAUSAL_BLOQUEO_CAPACIDAD_COMPRA_UO_SUBSANADA = "S";
  	
  	
  	public static final String DOMINIO_TIPO_TANQUE_ESTACIONARIO_GNL = "TIPO_TANQUE_EST_GNL";
  	public static final String DOMINIO_TIPO_INST_TANQUE_GNL = "TIPO_INST_TANQUE_GNL";
  	public static final String DOMINIO_TIPO_CAB_TANQUE_GNL = "TIPO_CAB_TANQUE_GNL";
  	public static final String DOMINIO_TIPO_MAT_TANQUE_EST_GNL_REC_INTERIOR = "TIPO_MAT_TAN_ERI_GNL";
  	public static final String DOMINIO_TIPO_MAT_TANQUE_EST_GNL_REC_EXTERIOR = "TIPO_MAT_TAN_ERE_GNL";
  	
  	public static final String DOMINIO_TIPO_MAT_TANQUE_MOV_GNL_REC_INTERIOR = "TIPO_MAT_TAN_MRI_GNL";
  	public static final String DOMINIO_TIPO_MAT_TANQUE_MOV_GNL_REC_EXTERIOR = "TIPO_MAT_TAN_MRE_GNL";
  	
//  	public static final String DOMINIO_TIPO_MAT_TANQUE_GNL = "TIPO_MAT_TANQUE_GNL";
  	public static final String DOMINIO_TIPO_CERT_TANQUE_GNL = "TIPO_CERT_TANQUE_GNL";
  	public static final String DOMINIO_EQUIP_TANQUE_EST_GNL = "EQUIP_TANQUE_EST_GNL";
  	public static final String DOMINIO_EQUIP_TANQUE_MOV_GNL = "EQUIP_TANQUE_MOV_GNL";
  	
  	public static final String DOMINIO_EQUIP_TANQUE_EST_GNL_B = "EQUIP_TANQUE_EST_GNL";
  	public static final String DOMINIO_EQUIP_TANQUE_MOV_GNL_B = "EQUIP_TANQUE_MOV_GNL";
  	
  	public static final String DOMINIO_UNID_OPER_COMP_ALMA_TANQUE_EST_GNL = "TANQUES ESTACIONARIOS DE GNL";
  	public static final String DOMINIO_UNID_OPER_COMP_ALMA_TANQUE_MOV_GNL = "TANQUES MOVILES DE GNL";
  	public static final String DOMINIO_UNID_OPER_COMP_ALMA_CILINDRO_GNV_C = "CILINDROS GNV-C";
  	public static final String DOMINIO_UNID_OPER_COMP_ALMA_CILINDRO_GNC = "CILINDROS GNC";
  	
  	
  	public static final String DOMINIO_ESTADO_TANQUE_GLP_PLANT_ENV = "ESTADO_TANQUE_GLP_PE";
  	public static final String DOMINIO_TIPO_TANQUE_GLP_PLANT_ENV = "TIPO_TANQUE_GLP_PE";
  	public static final String DOMINIO_TIPO_CABEZAL_GLP_PLANT_ENV = "TICAB_TANQUE_GLP_PE";
  	public static final String DOMINIO_FORMA_MONTAJE_GLP_PLANT_ENV = "FOMO_TANQUE_GLP_PE";
  	public static final String DOMINIO_NORMA_DISENO_GLP_PLANT_ENV = "NODI_TANQUE_GLP_PE";
  	public static final String DOMINIO_RADIAGRAFIADO_LONG_GLP_PLANT_ENV = "RALO_TANQUE_GLP_PE";
  	public static final String DOMINIO_RADIAGRAFIADO_CIRC_GLP_PLANT_ENV = "RACI_TANQUE_GLP_PE";
  	public static final String DOMINIO_CERTIFICADOR_TANQUE_GLP_PLANT_ENV = "CERT_TANQUE_GLP_PE";
  	public static final String DOMINIO_EQUIPAMIENTO_TANQUE_GLP_PLANT_ENV = "EQUIP_TANQUE_GLP_PE";
  	public static final String DOMINIO_ACCESORIOS_TANQUE_GLP_PLANT_ENV = "ACC_TANQUE_GLP_PE";
  	
  //AFC
  	public static final String TIPOS_DIAMETRO_TANQUES_GLP_PLANTAS_ENVASADORAS = "DIAMETRO_TIPO_GLP_PE"; 
  	public static final String UNIDAD_MEDIDA_SUPERFICIE_TANQUES_GLP_PLANTAS_ENVASADORAS = "UNI_MED_SUP_GLP_PE"; 
  	//AFC
  	
  	public static final String EQUIPAMIENTO_TANQUE_GLP_PLANTA_ENV_MEDIDOR_FIJO = "EQUIPTAGLPPE-01";
  	public static final String EQUIPAMIENTO_TANQUE_GLP_PLANTA_ENV_MEDIDOR_VARIABLE = "EQUIPTAGLPPE-02";
  	public static final String EQUIPAMIENTO_TANQUE_GLP_PLANTA_ENV_TERMOMETRO = "EQUIPTAGLPPE-03";
  	public static final String EQUIPAMIENTO_TANQUE_GLP_PLANTA_ENV_MANOMETRO_CALIBRADO = "EQUIPTAGLPPE-04";
  	public static final String EQUIPAMIENTO_TANQUE_GLP_PLANTA_ENV_VALVULA_SEGURIDAD = "EQUIPTAGLPPE-05";
  	public static final String EQUIPAMIENTO_TANQUE_GLP_PLANTA_ENV_ENTRADA_VAPOR = "EQUIPTAGLPPE-06";
  	public static final String EQUIPAMIENTO_TANQUE_GLP_PLANTA_ENV_SALIDA_VAPOR = "EQUIPTAGLPPE-07";
  	public static final String EQUIPAMIENTO_TANQUE_GLP_PLANTA_ENV_ENTRADA_LIQUIDO = "EQUIPTAGLPPE-08";
  	public static final String EQUIPAMIENTO_TANQUE_GLP_PLANTA_ENV_SALIDA_LIQUIDO = "EQUIPTAGLPPE-09";

  	public static final String EQUIPAMIENTO_TANQUE_GLP_PLANTA_ENV_ENTRADA_SALIDA_VAPOR = "EQUIPTAGLPPE-10";
  	public static final String EQUIPAMIENTO_TANQUE_GLP_PLANTA_ENV_ENTRADA_SALIDA_LIQUIDO = "EQUIPTAGLPPE-11";
  	
  	public static final String ACCESORIO_TANQUE_GLP_PLANTA_ENV_VALVULA_INTERNA = "ACCTAGLPPE-01";
  	public static final String ACCESORIO_TANQUE_GLP_PLANTA_ENV_VALVULA_CIERRE_POSITIVO = "ACCTAGLPPE-02";
  	public static final String ACCESORIO_TANQUE_GLP_PLANTA_ENV_VALVULA_EXCESO_FLUJO = "ACCTAGLPPE-03";
  	public static final String ACCESORIO_TANQUE_GLP_PLANTA_ENV_VALVULA_CHECK = "ACCTAGLPPE-04";
  	public static final String ACCESORIO_TANQUE_GLP_PLANTA_ENV_VALVULA_CIERRE_EMERGENCIA = "ACCTAGLPPE-05";
  	public static final String ACCESORIO_TANQUE_GLP_PLANTA_ENV_VALVULA_LLENADO_DOBLE_CHECK = "ACCTAGLPPE-06";
	public static final String ACCESORIO_TANQUE_GLP_PLANTA_ENV_MULTIVALVULA = "ACCTAGLPPE-07";
  	public static final String ACCESORIO_TANQUE_GLP_PLANTA_ENV_VALVULA_EXCESO_FLUJO_EXTRACCION_LIQUIDO = "ACCTAGLPPE-08";
  	
  	public static final String DOMINIO_ESTADO_TANQUE_GLP_UNIDAD_TRAN = "ESTADO_TANQUE_GLP_UT";
  	public static final String DOMINIO_TIPO_TANQUE_GLP_UNIDAD_TRAN = "TIPO_TANQUE_GLP_UT";
  	public static final String DOMINIO_TIPO_CABEZAL_GLP_UNIDAD_TRAN = "TICAB_TANQUE_GLP_UT";
  	public static final String DOMINIO_UBICACION_MONHOLE_GLP_UNIDAD_TRAN = "UBIMON_TANQUE_GLP_UT";
  	public static final String DOMINIO_EQUIPAMIENTO_TANQUE_GLP_UNIDAD_TRAN = "EQUIP_TANQUE_GLP_UT";
  	public static final String DOMINIO_ACCESORIOS_TANQUE_GLP_UNIDAD_TRAN = "ACC_TANQUE_GLP_UT";
  	public static final String DOMINIO_FORMA_MONTAJE_TANQUE_GLP_UNIDAD_TRAN = "FORMON_TANQUE_GLP_UT";//AFC

  	public static final String EQUIPAMIENTO_TANQUE_GLP_UNIDAD_TRAN_VALVULA_ALIVIO = "EQUIPTAGLPUT-01";
  	public static final String EQUIPAMIENTO_TANQUE_GLP_UNIDAD_TRAN_INGRESO_VAPOR = "EQUIPTAGLPUT-02";
  	public static final String EQUIPAMIENTO_TANQUE_GLP_UNIDAD_TRAN_SALIDA_VAPOR = "EQUIPTAGLPUT-03";
  	public static final String EQUIPAMIENTO_TANQUE_GLP_UNIDAD_TRAN_INGRESO_LIQUIDO = "EQUIPTAGLPUT-04";
  	public static final String EQUIPAMIENTO_TANQUE_GLP_UNIDAD_TRAN_SALIDA_LIQUIDO = "EQUIPTAGLPUT-05";
  	public static final String EQUIPAMIENTO_TANQUE_GLP_UNIDAD_TRAN_VALVULA_EXCESO_FLUJO = "EQUIPTAGLPUT-06";
  	public static final String EQUIPAMIENTO_TANQUE_GLP_UNIDAD_TRAN_MANOMETRO = "EQUIPTAGLPUT-07";
  	public static final String EQUIPAMIENTO_TANQUE_GLP_UNIDAD_TRAN_MEDIDOR_VOLUMEN = "EQUIPTAGLPUT-08";
  	public static final String EQUIPAMIENTO_TANQUE_GLP_UNIDAD_TRAN_MEDIDOR_NIVEL_FIJO = "EQUIPTAGLPUT-09";
  	public static final String EQUIPAMIENTO_TANQUE_GLP_UNIDAD_TRAN_TERMOMETRO = "EQUIPTAGLPUT-10";

  	public static final String ACCESORIO_TANQUE_GLP_UNIDAD_TRAN_VALVULA_CIERRE_POSITIVO = "ACCTAGLPUT-01";
  	public static final String ACCESORIO_TANQUE_GLP_UNIDAD_TRAN_VALVULA_CHECK = "ACCTAGLPUT-02";
  	public static final String ACCESORIO_TANQUE_GLP_UNIDAD_TRAN_VALVULA_EXCESO_FLUJO = "ACCTAGLPUT-03";
  	public static final String ACCESORIO_TANQUE_GLP_UNIDAD_TRAN_VALVULA_INTERNA = "ACCTAGLPUT-04";

  	
  	public static final String DOMINIO_ESTADO_TANQUE_GLP_CONSUMIDOR_DIR = "ESTADO_TANQUE_GLP_CD";
  	public static final String DOMINIO_TIPO_TANQUE_GLP_CONSUMIDOR_DIR = "TIPO_TANQUE_GLP_CD";
  	public static final String DOMINIO_TIPO_CABEZAL_TANQUE_GLP_CONSUMIDOR_DIR = "TICAB_TANQUE_GLP_CD";
  	public static final String DOMINIO_FORMA_MONTAJE_TANQUE_GLP_CONSUMIDOR_DIR = "FOMA_TANQUE_GLP_CD";
  	public static final String DOMINIO_EQUIPAMIENTO_TANQUE_GLP_CONSUMIDOR_DIR = "EQUIP_TANQUE_GLP_CD";
  	
  	public static final String EQUIPAMIENTO_TANQUE_GLP_CONSUMIDOR_DIR_MEDIDOR_VARIABLE_FLOT = "EQUIPTAGLPCD-01";
  	public static final String EQUIPAMIENTO_TANQUE_GLP_CONSUMIDOR_DIR_VALVULA_TERMOMETRO = "EQUIPTAGLPCD-02";
  	public static final String EQUIPAMIENTO_TANQUE_GLP_CONSUMIDOR_DIR_VALVULA_MANOMETRO = "EQUIPTAGLPCD-03";
  	public static final String EQUIPAMIENTO_TANQUE_GLP_CONSUMIDOR_DIR_VALVULA_INGRESO_LIQ = "EQUIPTAGLPCD-04";
  	public static final String EQUIPAMIENTO_TANQUE_GLP_CONSUMIDOR_DIR_VALVULA_INGRESO_VAP = "EQUIPTAGLPCD-05";
  	public static final String EQUIPAMIENTO_TANQUE_GLP_CONSUMIDOR_DIR_VALVULA_SALIDA_LIQ = "EQUIPTAGLPCD-06";
  	public static final String EQUIPAMIENTO_TANQUE_GLP_CONSUMIDOR_DIR_VALVULA_SALIDA_VAP = "EQUIPTAGLPCD-07";
  	public static final String EQUIPAMIENTO_TANQUE_GLP_CONSUMIDOR_DIR_VALVULA_SEG_INTE_TIPO_RESORTE = "EQUIPTAGLPCD-08";
	public static final String EQUIPAMIENTO_TANQUE_GLP_CONSUMIDOR_DIR_MULTIVALVULA = "EQUIPTAGLPCD-10";

  	//public static final String EQUIPAMIENTO_TANQUE_GLP_CONSUMIDOR_DIR_TERMOMETRO = "EQUIPTAGLPCD-09";
  	
  	
	public static final String DOMINIO_EQUIPAMIENTO_TANQUE_GLP_GASOCENTRO = "EQUIP_TANQUE_GLP_GC";
	public static final String DOMINIO_ACCESORIO_TANQUE_GLP_CONSUMIDOR_DIR = "ACCES_TANQUE_GLP_CD";

	public static final String EQUIPAMIENTO_TANQUE_GLP_GASOCENTRO_MEDIDOR_NIVEL_LOC = "EQUIPTAGLPGC-01";
  	public static final String EQUIPAMIENTO_TANQUE_GLP_GASOCENTRO_TERMOMETRO = "EQUIPTAGLPGC-02";
  	public static final String EQUIPAMIENTO_TANQUE_GLP_GASOCENTRO_VALVULA_MANOMETRO = "EQUIPTAGLPGC-03";
  	public static final String EQUIPAMIENTO_TANQUE_GLP_GASOCENTRO_VALVULA_EXCESO = "EQUIPTAGLPGC-04";
  	public static final String EQUIPAMIENTO_TANQUE_GLP_GASOCENTRO_VALVULA_INGRESO_VAP = "EQUIPTAGLPGC-05";
  	public static final String EQUIPAMIENTO_TANQUE_GLP_GASOCENTRO_VALVULA_SALIDA_VAP = "EQUIPTAGLPGC-06";
  	public static final String EQUIPAMIENTO_TANQUE_GLP_GASOCENTRO_VALVULA_INGRESO_LIQ = "EQUIPTAGLPGC-07";
  	public static final String EQUIPAMIENTO_TANQUE_GLP_GASOCENTRO_VALVULA_SALIDA_LIQ = "EQUIPTAGLPGC-08";
	public static final String EQUIPAMIENTO_TANQUE_GLP_GASOCENTRO_VALVULA_SEGURIDAD = "EQUIPTAGLPGC-09";
  	
	
  	public static final String TIPO_TANQUE_ESTACIONARIO_GNL = "EST";
  	public static final String TIPO_TANQUE_MOVIL_GNL = "MOV";
  	

  	public static final String CODIGO_ACTIVIDAD_VEHICULO_TRANS_GNV = "609";
  	public static final String CODIGO_ACTIVIDAD_UNIDAD_MOVIL_GNC = "652";
  	
  	public static final String TIPO_CILINDRO_GNC_TIPO_1 = "TCCGNC-01";
  	public static final Integer FLAG_REGISTRO_FINALIZADO = 1;
  	public static final String FLAG_ULTIMA_VERSION = "1";
  	public static final String FLAG_SINCRONIZADO_SI = "1";
  	
  	public static final String EMPRESA_TIPO_PRUEBA_REPRUEBA_CILINDRO_GNC = "REPRUEBA CILINDRO GNC";
  	public static final String EMPRESA_TIPO_PRUEBA_REPRUEBA_CILINDRO_GNV = "REPRUEBA CILINDRO GNV";
  	public static final Integer NUMERO_EQUIPAMIENTO_DEFAULT = 1;
	public static final String DOMINIO_TIPO_PROPIETARIO_TANQUE_GLP_CONSUMIDOR_DIR = "PROP_TANQUE_GLP_CD";
	public static final String DOMINIO_ACCESORIO_TANQUE_GLP_GASOCENTRO = "ACCES_TANQUE_GLP_GC";
	
	//para exportacion
	public static final String TIPO_EXPORTACION_FICHA_TECNICA_TANQUE_GLP = "fichaTecnicaTanqueGlp";
}

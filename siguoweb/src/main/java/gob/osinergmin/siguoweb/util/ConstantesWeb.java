package gob.osinergmin.siguoweb.util;

/**
 * Clase utilitaria que permite gestionar las constantes de retorno a paginas
 *
 * @author cflorian
 * @version 1.0
 * @see
 */
public class ConstantesWeb {

    public static final int VV_EXITO = 0;
    public static final int VV_ERROR = 1;
    public static final String VV_MENSAJE = "mensaje";
    public static final String VV_FILTRO = "filtro";
    public static final String VV_LISTADO = "listado";
    public static final String VV_CUENTA = "cuenta";
    public static final String FORMATO_FECHA_GENERAL = "dd/MM/yyyy";
    public static final String VV_RESULTADO = "resultado";
    public static final String EXTENSION_JS = ".js";
    public static final String EXTENSION_CSS = ".css";
    public static final String RUTA_SCRIPT = "/javascript/";
    public static final String RUTA_STYLE = "/stylesheets/";
    /* OSINE_SFS-598 - RSIS 18 - Inicio */
    public static final String SUCCESS = "SUCCESS";
    public static final String ERROR = "ERROR";
    public static final String RESTRICT="RESTRICT";
    public static final String ASSOCIATED="ASSOCIATED";
    public static final String ERROR_ACTIVIDAD="ERROR ACTIVIDAD";

    /* OSINE_SFS-598 - RSIS 18 - Fin */
    public static final Integer MAX_RESULT_AUTOCOMPLETE_DIRECCIONES_UNIDAD = 5;
    public static final Integer MAX_RESULT_RAZON_SOCIAL_PROPIETARIO = 5;

    private ConstantesWeb() {
    }

    public static class Navegacion {
		
		/* Fancytree */
		public static final String PAGE_REQUISITOS_FRM_SELECT_ACTIVIDADES="unidadSupervisada/common/actividad/popupBusqActividad";
		
        /* OSINE_SFS-598 - RSIS 2 - Fin */
        public static final String PAGE_SIGUO_VISTA_DESAUTORIZADA="common/unauthorized";

        /* OSINE_SFS-598 - RSIS 2 - Fin */
        public static final String PAGE_CABECERA = "/WEB-INF/views/estructura/cabecera.jsp";
        public static final String PAGE_PIE_DE_PAGINA = "/WEB-INF/views/estructura/piepagina.jsp";
        public static final String PAGE_PRINCIPAL = "principal";//
        public static final String PAGE_MANTENIMIENTO_MAESTRO_COLUMNA = "mantenimientos/tablasMaestras/maestroColumna";//
        public static final String POPUP_MANT_MAESTRO_TABLA = "mantenimientos/tablasMaestras/edicion";
        public static final String PAGE_UNIDAD_SUPERVISADA_BUSQUEDA ="unidadSupervisada/mantenimiento/busqueda";
        public static final String PAGE_UNIDAD_SUPERVISADA_NUEVO = "unidadSupervisada/mantenimiento/unidadSupervisada";
        public static final String PAGE_UNIDAD_SUPERVISADA_EDITAR = "unidadSupervisada/mantenimiento/unidadSupervisada";
        public static final String PAGE_UNIDAD_SUPERVISADA_DETALLE = "unidadSupervisada/mantenimiento/unidadSupervisada";
        public static final String PAGE_MANTENIMIENTO_MAESTRO_TABLA = "mantenimientos/tablasMaestras/maestroTabla";
        public static final String PAGE_MANTENIMIENTO_MAESTRO_TABLA_NUEVO = "mantenimientos/tablasMaestras/nuevaTabla";
        public static final String PAGE_MANTENIMIENTO_MAESTRO_TABLA_EDITAR = "mantenimientos/tablasMaestras/editarTabla";
        public static final String PAGE_MANTENIMIENTO_MAESTRO_COLUMNA_NUEVO = "mantenimientos/tablasMaestras/nuevaColumna";
        public static final String PAGE_MANTENIMIENTO_MAESTRO_COLUMNA_EDITAR = "mantenimientos/tablasMaestras/editarColumna";
        public static final String PAGE_MANTENIMIENTO_MAESTRO_TABLA_DETALLE = "mantenimientos/tablasMaestras/detalleTabla";
        public static final String PAGE_MANTENIMIENTO_MAESTRO_COLUMNA_DETALLE = "mantenimientos/tablasMaestras/detalleColumna";
        public static final String PAGE_MANTENIMIENTO_MODULO_CARGA_RUTAS = "mantenimientos/modulos/busquedaRuta";
        public static final String PAGE_MANTENIMIENTO_MODULO_NUEVO = "mantenimientos/modulos/creacion";
        public static final String PAGE_MANTENIMIENTO_MODULO = "mantenimientos/modulos/busqueda";
        public static final String PAGE_MANTENIMIENTO_MODULO_EDITAR = "mantenimientos/modulos/edicion";
        public static final String PAGE_MANTENIMIENTO_MODULO_DETALLE = "mantenimientos/modulos/detalle";
        public static final String PAGE_PERMISO_RIC_MASIVO_BUSQUEDA ="permisoRicMasivo/mantenimiento/busqueda";
        
        public static final String PAGE_MANTENIMIENTO_PERMISOS_ROLES ="permisosRoles/mantenimiento/busqueda";

        
        /* OSINE_SFS-598 - RSIS 04 - Inicio */
        public static final String PAGE_CONTENIDO = "unidadSupervisada/mantenimiento/modulo";
        public static final String PAGE_MANTENIMIENTO_DATOS_GENERALES = "mantenimientos/datosGenerales/datosGenerales";
        public static final String PAGE_MANTENIMIENTO_PRUEBA_HERMETICIDAD = "mantenimientos/pruebaHermeticidad/pruebaHermeticidad";
        public static final String PAGE_FRM_RESULTADO_PRUEBA_HERMETICIDAD = "mantenimientos/pruebaHermeticidad/frmResultadoPruebaHermeticidad";
        public static final String PAGE_INSPECCION_MANTENIMIENTO_LIMPIEZA= "mantenimientos/programaInsManLimp/programaInsManLimp";
        public static final String PAGE_REVISION_INSPECCION_MANTENIMIENTO_LIMPIEZA= "mantenimientos/programaInsManLimp/frmRevision";
        public static final String PAGE_MANTENIMIENTO_REPRUEBA_GNV = "mantenimientos/repruebaGnv/repruebaGnv";
        public static final String PAGE_FRM_REPRUEBA_CILINDROS_GNV = "mantenimientos/repruebaGnv/frmRepruebaCilindrosGNV";
        
        public static final String PAGE_EMPRESA_BANDERA = "mantenimientos/empresaBandera/empresaBandera";
        public static final String PAGE_MANTENIMIENTO_EMPRESA_BANDERA = "mantenimientos/empresaBandera/mantenimientoEmpresaBandera";
        public static final String PAGE_NUEVA_UNIDAD_SUPERVISADA = "unidadSupervisada/mantenimiento/dialogCreacionUnidadSupervisada";
        /* OSINE_SFS-598 - RSIS 04 - Fin */
        /* OSINE_SFS-598 - RSIS 26 - Inicio */
        public static final String PAGE_VALVULA_ACTUACION = "mantenimientos/valvulaActuacion/tabValvulaActuacion";
        public static final String PAGE_DETALLE_VALVULA_ACTUACION = "mantenimientos/valvulaActuacion/mantenimientoValvulaActuacion";
        /* OSINE_SFS-598 - RSIS 26 - Fin */
        /* OSINE_SFS-598 - RSIS 27 - Inicio */
        public static final String PAGE_ASPERSOR = "mantenimientos/aspersor/aspersor";
        public static final String PAGE_MANTENIMIENTO_ASPERSOR = "mantenimientos/aspersor/mantenimientoAspersor";
        /* OSINE_SFS-598 - RSIS 27 - Fin */
        /* OSINE_SFS-598 - RSIS 27 - Inicio */
        public static final String PAGE_DIRECCION_AGENTE = "mantenimientos/direccionAgente/direccionAgente";
        public static final String PAGE_MANTENIMIENTO_DIRECCION_AGENTE = "mantenimientos/direccionAgente/mantenimientoDireccionAgente";
        /* OSINE_SFS-598 - RSIS 27 - Fin */
        /* OSINE_SFS-598 - RSIS 11 - Inicio */
        public static final String PAGE_MANTENIMIENTO_ALMACENAMIENTO = "mantenimientos/almacenamiento/almacenamientos";
        public static final String PAGE_ABRIR_MANTENIMIENTO_ALMACENAMIENTO = "mantenimientos/almacenamiento/mantenimientoAlmacenamiento";
        public static final String PAGE_ABRIR_MANTENIMIENTO_COMPARTIMIENTO = "mantenimientos/almacenamiento/mantenimientoCompartimiento";
        public static final String PAGE_ABRIR_MANTENIMIENTO_PRODUCTO = "mantenimientos/almacenamiento/mantenimientoProductoCompartimiento";
        public static final String PAGE_ABRIR_BUSQUEDA_PRODUCTO = "mantenimientos/almacenamiento/buscarProductoAsociado";
        public static final String PAGE_ABRIR_BUSQUEDA_PRODUCTO_MC = "mantenimientos/almacenamiento/buscarProductoAsociadoMC";
        /* OSINE_SFS-598 - RSIS 11 - Fin */
        /* OSINE_SFS-598 - RSIS 18 - Inicio */
        public static final String PAGE_MANTENIMIENTO_TANQUE = "mantenimientos/almacenamientoProcesos/tanques";
        public static final String PAGE_ABRIR_MANTENIMIENTO_TANQUE = "mantenimientos/almacenamientoProcesos/mantenimientoTanques";
        public static final String PAGE_ABRIR_MANTENIMIENTO_CERTIFICADO_TANQUE = "mantenimientos/almacenamientoProcesos/mantenimientoCertificados";
        /* OSINE_SFS-598 - RSIS 18 - Fin */
        /* OSINE_SFS-598 - RSIS 21 - Inicio */
        public static final String PAGE_MANTENIMIENTO_AREA_PROCESO = "mantenimientos/almacenamientoProcesos/areaProceso";
        public static final String PAGE_MANTENIMIENTO_ELEMENTO_AREA_PROCESO = "mantenimientos/almacenamientoProcesos/mantenimientoElementoAreaProceso";
        /* OSINE_SFS-598 - RSIS 21 - Fin */
        public static final String PAGE_MODULO_FOTOS_UNIDAD="unidadSupervisada/modulos/fotos";

        public static final String PAGE_EMPRESA_SUPERVISADA = "mantenimientos/empresaSupervisada/dialog/busqueda";

        /* OSINE_SFS-598 - RSIS 24 - Inicio */
        public static final String PAGE_CONSULTA_BOMBAS = "mantenimientos/sistemaContraIncendio/bombasContraIncendios";
        public static final String PAGE_MANTENIMIENTO_BOMBA = "mantenimientos/sistemaContraIncendio/mantenimientoBomba";
        /* OSINE_SFS-598 - RSIS 24 - Fin */

        /* OSINE_SFS-598 - RSIS 25 - Inicio */
        public static final String PAGE_CONSULTA_ALMACENAMIENTO_AGUA = "mantenimientos/sistemaContraIncendio/almacenamientoAgua";
        public static final String PAGE_MANTENIMIENTO_ALMACENAMIENTO_AGUA = "mantenimientos/sistemaContraIncendio/mantenimientoAlmacenamientoAgua";
        /* OSINE_SFS-598 - RSIS 25 - Fin */


        /* OSINE_SFS-598 - RSIS 28 - Inicio */
        public static final String PAGE_CONSULTA_ROCIADORES = "mantenimientos/sistemaContraIncendio/rociadores";
        public static final String PAGE_MANTENIMIENTO_ROCIADORES = "mantenimientos/sistemaContraIncendio/mantenimientoRociadores";

        /* OSINE_SFS-598 - RSIS 28 - Fin */

        /* OSINE_SFS-598 - RSIS 29 - Inicio */
        public static final String PAGE_ABRIR_MANTENIMIENTO_EQUIPO_CONTRA_INCENDIO = "mantenimientos/equipoContraIncendio/mantEquipoContraIncendio";

        /* OSINE_SFS-598 - RSIS 29 - Fin */

        /* OSINE_SFS-598 - RSIS 15 - Inicio */
        public static final String PAGE_MANTENIMIENTO_ISLA = "mantenimientos/despacho/islas";
        public static final String PAGE_ABRIR_MANTENIMIENTO_ISLA = "mantenimientos/despacho/mantenimientoIslas";
        public static final String PAGE_ABRIR_EDITAR_ISLA = "mantenimientos/despacho/mantenimientoEditarIslas";
        public static final String PAGE_ABRIR_CONSULTA_ISLA = "mantenimientos/despacho/mantenimientoConsultaIslas";
        /* OSINE_SFS-598 - RSIS 15 - Fin */

        /* OSINE_SFS-598 - RSIS 16 - Inicio */
        public static final String PAGE_MANTENIMIENTO_DETALLE_ISLA = "mantenimientos/despacho/detalleIsla/detalleIsla";
        //public static final String PAGE_ABRIR_MANTENIMIENTO_DETALLEISLA = "mantenimientos/despacho/detalleIsla/mantenimientoDetalleIsla";
        public static final String PAGE_ABRIR_EDITAR_DETALLEISLA = "mantenimientos/despacho/detalleIsla/mantenimientoEditarDetalleIsla";
        /* OSINE_SFS-598 - RSIS 16 - Fin */

        /* OSINE_SFS-598 - RSIS 17 - Inicio */
        public static final String PAGE_MANTENIMIENTO_DETALLE_ISLA_PRODUCTO = "mantenimientos/despacho/detalleIslaProducto/productoAsociado";
        public static final String PAGE_ABRIR_BUSQUEDA_PRODUCTOS = "mantenimientos/despacho/buscarProductos";

        /* OSINE_SFS-598 - RSIS 17 - Fin */




        /* OSINE_SFS-598 - RSIS 8 - Inicio */
        public static final String PAGE_MANTENIMIENTO_REPRESENTANTES_LEGALES = "mantenimientos/representantesLegales/representantesLegales";
        /* OSINE_SFS-598 - RSIS 8 - Fin */

        /* OSINE_SFS-598 - RSIS 10 - Inicio */
        public static final String PAGE_MANTENIMIENTO_DATOS_CONTACTO = "mantenimientos/datosContacto/datosContacto";
        /* OSINE_SFS-598 - RSIS 10 - Fin */

        // REQF-003 - BITMINDS - Inicio
        public static final String PAGE_ABRIR_TANQUEGLP = "mantenimientos/tanqueGlp/tanqueGlp";
        public static final String PAGE_ABRIR_MANTENIMIENTO_TANQUEGLP = "mantenimientos/tanqueGlp/mantenimientoTanqueGlp";
        // REQF-003 - BITMINDS - Fin
        // REQF-005 - BITMINDS - Inicio
        public static final String PAGE_ABRIR_CILINDROGNV = "mantenimientos/cilindroGnv/cilindroGnv";
        public static final String PAGE_ABRIR_MODULO_CILINDROGNV = "mantenimientos/cilindroGnv/moduloCilindroGnv";
        public static final String PAGE_ABRIR_MANTENIMIENTO_CILINDROGNV = "mantenimientos/cilindroGnv/mantenimientoCilindroGnv";
        // REQF-005 - BITMINDS - Final
        
        // REQF-001 - TECHERA - Inicio
        public static final String PAGE_ABRIR_CILINDROGNC = "mantenimientos/cilindroGnc/cilindroGnc";
        public static final String PAGE_ABRIR_MODULO_CILINDROGNC = "mantenimientos/cilindroGnc/moduloCilindroGnc";
        public static final String PAGE_ABRIR_MANTENIMIENTO_CILINDROGNC = "mantenimientos/cilindroGnc/mantenimientoCilindroGnc";
        // REQF-001 - TECHERA - FIN

        // REQF-006 - BITMINDS - Inicio
        public static final String PAGE_ABRIR_CILINDROCL = "mantenimientos/cilindroCl/cilindroCl";
        public static final String PAGE_ABRIR_MANTENIMIENTO_CILINDROCL = "mantenimientos/cilindroCl/mantenimientoCilindroCl";
        public static final String PAGE_ABRIR_BUSCARPRODUCTO_CILINDROCL = "mantenimientos/cilindroCl/buscarProducto";
        public static final String PAGE_ABRIR_DIALOG_JUSTIFICACION_PERMISO_EVP = "permisoRicMasivo/mantenimiento/dialogJustificacionPermisoEvp";
        public static final String PAGE_ABRIR_DIALOG_BUSCAR_UNIDAD_SUPERVISADA = "permisoRicMasivo/mantenimiento/dialogBuscarUnidadSupervisada";
        public static final String PAGE_ABRIR_MANTENIMIENTO_GRUPOCILINDROCL = "mantenimientos/cilindroCl/mantenimientoGrupoCilindroCl";
        // REQF-006 - BITMINDS - Fin
        // REQF-007 - BITMINDS - Inicio
        public static final String PAGE_ABRIR_DIALOG_EXPORTAR_EXCEL = "unidadSupervisada/mantenimiento/dialogExportarExcel";
        // REQF-007 - BITMINDS - Fin
        
        public static final String PAGE_PANEL_CONTROL_INVENTARIO_COMBUSTIBLES = "inventarioCombustibles/panelControl/panelControl";
        public static final String PAGE_CONSULTA_RIC = "inventarioCombustibles/consultaRic/consultaRic";
        
        public static final String PAGE_ABRIR_TANQUE_ESTACIONARIO_GNL = "mantenimientos/tanqueGnl/tanqueEstacionarioGnl";
        public static final String PAGE_ABRIR_MANTENIMIENTO_TANQUE_ESTACIONARIO_GNL = "mantenimientos/tanqueGnl/mantenimientoTanqueEstacionarioGnl";
        
        public static final String PAGE_ABRIR_TANQUE_MOVIL_GNL = "mantenimientos/tanqueGnl/tanqueMovilGnl";
        public static final String PAGE_ABRIR_MANTENIMIENTO_TANQUE_MOVIL_GNL = "mantenimientos/tanqueGnl/mantenimientoTanqueMovilGnl";
        
        public static final String PAGE_ABRIR_TANQUE_GLP_PLANTA_ENVASADORA = "mantenimientos/tanqueGlpPlantaEnv/tanqueGlpPlantaEnv";
        public static final String PAGE_ABRIR_MANTENIMIENTO_TANQUE_GLP_PLANTA_ENVASADORA = "mantenimientos/tanqueGlpPlantaEnv/mantenimientoTanqueGlpPlantaEnv";
        public static final String PAGE_ABRIR_ACCESORIO_TANQUE_GLP_PLANTA_ENVASADORA = "mantenimientos/tanqueGlpPlantaEnv/accesorioTanqueGlpPlantaEnv";
        public static final String PAGE_ABRIR_MANTENIMIENTO_EQUIPAMIENTO_TANQUE_GLP_PLANTA_ENVASADORA = "mantenimientos/tanqueGlpPlantaEnv/mantenimientoEquipamientoTanqueGlpPlantaEnv";
        public static final String PAGE_ABRIR_MANTENIMIENTO_ACCESORIO_TANQUE_GLP_PLANTA_ENVASADORA = "mantenimientos/tanqueGlpPlantaEnv/mantenimientoAccesorioTanqueGlpPlantaEnv";
        
        public static final String PAGE_ABRIR_MANTENIMIENTO_INSPECCION_TANQUE_GLP_PLANTA_ENVASADORA = "mantenimientos/tanqueGlpPlantaEnv/InsTanqueGlpPlantaEnv"; //AFC
        public static final String PAGE_ABRIR_DIALOG_INSPECCION_TANQUE_GLP_PLANTA_ENVASADORA = "mantenimientos/tanqueGlpPlantaEnv/frmResultadoPruebaGLP"; //AFC

        public static final String PAGE_ABRIR_TANQUE_GLP_UNIDAD_TRANSPORTE = "mantenimientos/tanqueGlpUnidadTran/tanqueGlpUnidadTran";
        public static final String PAGE_ABRIR_MANTENIMIENTO_TANQUE_GLP_UNIDAD_TRANSPORTE = "mantenimientos/tanqueGlpUnidadTran/mantenimientoTanqueGlpUnidadTran";
        public static final String PAGE_ABRIR_ACCESORIO_TANQUE_GLP_UNIDAD_TRANSPORTE = "mantenimientos/tanqueGlpUnidadTran/accesorioTanqueGlpUnidadTran";
        public static final String PAGE_ABRIR_MANTENIMIENTO_EQUIPAMIENTO_TANQUE_GLP_UNIDAD_TRANSPORTE = "mantenimientos/tanqueGlpUnidadTran/mantenimientoEquipamientoTanqueGlpUnidadTran";
        public static final String PAGE_ABRIR_MANTENIMIENTO_ACCESORIO_TANQUE_GLP_UNIDAD_TRANSPORTE = "mantenimientos/tanqueGlpUnidadTran/mantenimientoAccesorioTanqueGlpUnidadTran";
    
        public static final String PAGE_ABRIR_TANQUE_GLP_CONSUMIDOR_DIRECTO = "mantenimientos/tanqueGlpConsumidorDir/tanqueGlpConsumidorDir";
        public static final String PAGE_ABRIR_MANTENIMIENTO_TANQUE_GLP_CONSUMIDOR_DIRECTO = "mantenimientos/tanqueGlpConsumidorDir/mantenimientoTanqueGlpConsumidorDir";
        public static final String PAGE_ABRIR_ACCESORIO_TANQUE_GLP_CONSUMIDOR_DIRECTO = "mantenimientos/tanqueGlpConsumidorDir/accesorioTanqueGlpConsumidorDir";
        public static final String PAGE_ABRIR_MANTENIMIENTO_EQUIPAMIENTO_TANQUE_GLP_CONSUMIDOR_DIRECTO = "mantenimientos/tanqueGlpConsumidorDir/mantenimientoEquipamientoTanqueGlpConsumidorDir";
        public static final String PAGE_ABRIR_MANTENIMIENTO_ACCESORIO_TANQUE_GLP_CONSUMIDOR_DIRECTO = "mantenimientos/tanqueGlpConsumidorDir/mantenimientoAccesorioTanqueGlpConsumidorDir";

		
        
    }
    /* OSINE_SFS-598 - RSIS 18 - Inicio */

    public static final String ESTADO_ACTIVO = "1";
    public static final String CONSTANTE_INACTIVO = "0";

    public static class mensajes{
        public static final String MSG_OPERATION_SUCCESS_CREATE="Se registr&oacute; satisfactoriamente.";
        public static final String MSG_OPERATION_SUCCESS_UPDATE="Se actualiz&oacute; el registro satisfactoriamente.";
        public static final String MSG_OPERATION_SUCCESS_DELETE="Se elimin&oacute; el registro satisfactoriamente.";
        public static final String MSG_OPERATION_SUCCESS_CARGAR_DOCUMENTO="Se guard&oacute; satisfactoriamente el documento seleccionado.";

        public static final String MSG_OPERATION_ERROR_LISTAR="Error al listar datos.";
        public static final String MSG_OPERATION_ERROR_CREATE="Error al insertar el registro.";
        public static final String MSG_OPERATION_ERROR_UPDATE="Error al modificar el registro.";
        public static final String MSG_OPERATION_ERROR_UPDATE_NUMERO_COMPARTIMIENTO="Error al modificar el registro. Ya existe un registro con ese n&uacutemero de compartimiento.";

        public static final String MSG_OPERATION_ERROR_DELETE="Error al eliminar el registro.";
        public static final String MSG_OPERATION_ERROR_CAPACIDAD_CILINDROS="Error obtener las capacidades de los cilindros.";
        public static final String MSG_OPERATION_ERROR_SISTEMAS_ENVASADO="Error obtener los sistemas de envasado.";
        public static final String MSG_OPERATION_ERROR_CREATE_UPDATE_LISTA_CILINDRO="Error guardar &oacute; actualizar lista de cilindros.";
        public static final String MSG_OPERATION_ERROR_CREATE_UPDATE_LISTA_ENVASADO="Error guardar &oacute; actualizar lista de sistemas de envasado.";
        public static final String MSG_OPERATION_ERROR_CARGAR_DOCUMENTO="Error al cargar documento.";
        public static final String MSG_OPERATION_RESTRICT_CERTIFICADO="El Tanque a Eliminar tiene un(os) Certificado(s) Registrado(s). "+
                "Si elimina el Tanque, tambien se eliminar&aacute;n su(s) Certificado(s). ¿Ud. est&aacute; seguro de eliminar este registro?";

        // REQF-005 - BITMINDS - Inicio
        public static final String MSG_OPERATION_ERROR_CREATE_CILINDROGNV = "Error al insertar, Módulo seleccionado contiene el máximo de cilindros permitido";
        public static final String MSG_OPERATION_ERROR_DELETE_CILINDROGNV = "Error al eliminar, Módulo seleccionado contiene cilindros";
        // REQF-005 - BITMINDS - Fin
        
        // REQF-001 - TECHERA - Inicio
        public static final String MSG_OPERATION_ERROR_CREATE_CILINDROGNC = "Error al insertar, Módulo seleccionado contiene el máximo de cilindros permitido";
        public static final String MSG_OPERATION_ERROR_DELETE_CILINDROGNC = "Error al eliminar, Módulo seleccionado contiene cilindros";
        // REQF-001 - TECHERA - FIN

        /*INICIO DESPACHO ISLAS*/
        public static final String MSG_OPERATION_RESTRICT_ISLAS_DETALLE="La isla a Eliminar tiene un(os) <strong>Tipo(s) de Despacho</strong> Registrado(s)."+
                "¿Ud. est&aacute; seguro de eliminar este registro?";
        public static final String MSG_OPERATION_RESTRICT_ISLAS_PRODUCTOS="La isla a Eliminar tiene un(os) <strong>Tipo(s) de Despacho Registrado(s) y Producto(s)</strong>."+
                "Si elimina la Isla, se eliminarán estos datos. ¿Ud. est&aacute; seguro de eliminar este registro?";
        public static final String MSG_OPERATION_RESTRICT_DETALLE_PRODUCTOS="El Tipo de Despacho Seleccionado tiene Producto(s) asociados. "+
                "Si elimina el Tipo de Despacho, tambi&eacute;n se eliminar&aacute;n su(s) Producto(s). ¿Ud. est&aacute; seguro de eliminar este registro?";
        public static final String MSG_OPERATION_RESTRICT_UPD_ISLAS_DETALLE="La isla a cambiar a Un Lado tiene un(os) <strong>Tipo(s) de Despacho</strong> Registrado(s)."+
                "¿Ud. est&aacute; seguro de eliminar todas las <strong>mangueras del Lado2</strong>?";
        public static final String MSG_OPERATION_RESTRICT_UPD_DETALLE_PRODUCTOS="La isla a cambiar a Un Lado tiene un(os) <strong>Tipo(s) de Despacho</strong> Registrado(s)."+
                "¿Ud. est&aacute; seguro de eliminar todas las <strong>mangueras de Lado2 junto con su(s) respectivo(s) Producto(s)</strong>?";
        /*FIN DESPACHO ISLAS*/

        public static final String MSG_OPERATION_RESTRICT_COMPARTIMIENTO="El Tanque a Eliminar tiene un(os) Compartimiento(s) Registrado(s). "+
                "Si elimina el Tanque, tambien se eliminar&aacute;n su(s) Compartimiento(s). ¿Ud. est&aacute; seguro de eliminar este registro?";
        public static final String MSG_OPERATION_RESTRICT_COMPARTIMIENTO_PRODUCTO="El Tanque a Eliminar tiene un(os) Compartimiento(s) con Producto(s) Registrado(s). "+
                "Si elimina el Tanque, tambien se eliminar&aacute;n su(s) Compartimiento(s) con su(s) respectivo(s) Producto(s). ¿Ud. est&aacute; seguro de eliminar este registro?";
        public static final String MSG_OPERATION_RESTRICT_PRODUCTO="El Compartimiento a Eliminar tiene un Producto Registrado. "+
                "Si elimina el Compartimiento, tambien se eliminar&aacute; su Producto. ¿Ud. est&aacute; seguro de eliminar este registro?";

        public static final String MSG_OPERATION_RESTRICT_DIRECCION_AGENTE="La Unidad Operativa solo puede tener una Direccion Legal";
        
        public static final String MSG_VALIDACION_CANTIDAD_MAXIMA_REGISTRAR_RACK="No puede registrar m&aacute;s de 3 Racks de cilindros GLP..";
        
        public static final String MSG_VALIDACION_MODULO_CERO_CILINDRO = "No se puede agregar nuevos modulos de cilindros GNV si existen modulos que tienen cero (0) cilindros de GNV registrados.";
        
        public static final String MSG_VALIDACION_MODULO_CERO_CILINDRO_GNC = "No se puede agregar nuevos modulos de cilindros GNC si existen modulos que tienen cero (0) cilindros de GNC registrados.";
        
        public static final String MSG_VALIDACION_ACCESORIO_TANQUE_EXISTE = "El Accesorio / Subaccesorio seleccionado ya se encuentra registrado";
        
        public static final String MSG_VALIDACION_NUMERO_TANQUE_EXISTE= "Error: El número del tanque ya existe.";
    }
    /* OSINE_SFS-598 - RSIS 18 - Fin */
}
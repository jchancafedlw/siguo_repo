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
    
    public static final Integer MAX_RESULT_AUTOCOMPLETE_DIRECCIONES_UNIDAD = 5;
    public static final Integer MAX_RESULT_RAZON_SOCIAL_PROPIETARIO = 5;
    
    private ConstantesWeb() {
    }

    public static class Navegacion {

        public static final String PAGE_CABECERA = "/WEB-INF/views/estructura/cabecera.jsp";
        public static final String PAGE_PIE_DE_PAGINA = "/WEB-INF/views/estructura/piepagina.jsp";
        public static final String PAGE_PRINCIPAL = "principal";// 
        public static final String PAGE_MANTENIMIENTO_MAESTRO_COLUMNA = "mantenimientos/tablasMaestras/maestroColumna";// 
        public static final String POPUP_MANT_MAESTRO_TABLA = "mantenimientos/tablasMaestras/edicion";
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
        
        
        public static final String PAGE_MODULO_FOTOS_UNIDAD="unidadSupervisada/modulos/fotos";
        
        public static final String PAGE_EMPRESA_SUPERVISADA = "mantenimientos/empresaSupervisada/dialog/busqueda";
        
    }
}

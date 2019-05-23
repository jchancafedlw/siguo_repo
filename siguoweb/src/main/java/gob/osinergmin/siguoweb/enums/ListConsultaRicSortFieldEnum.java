package gob.osinergmin.siguoweb.enums;

public enum ListConsultaRicSortFieldEnum {

	ID_HISTORIAL_REGISTRO_DIARIO_INVENTARIO_COMBUSTIBLES("t.idHistorialRegistroDiarioInventarioCombustibles", "idHistorialRegistroDiarioInventarioCombustibles"),
	ID_REGISTRO_DIARIO_INVENTARIO_COMBUSTIBLES("t.idRegistroDiarioInventarioCombustibles", "idRegistroDiarioInventarioCombustibles"),
	ID_CONFIRMACION_REGISTRO_DIARIO_INVENTARIO_COMBUSTIBLES_UNIDAD_SUPERVISADA("t.idConfirmacionRegistroDiarioInventarioCombustiblesUnidadSupervisada", "idConfirmacionRegistroDiarioInventarioCombustiblesUnidadSupervisada"),
    ID_TIPO_OPERACION_MAESTRO("t.tipoOperacionMaestro.idMaestroColumna", "idTipoOperacionMaestro"),
    FECHA_CORTE_REGISTRO_DIARIO_INVENTARIO_COMBUSTIBLES("t.fechaCorteRegistroDiarioInventarioCombustibles", "fechaCorteRegistroDiarioInventarioCombustibles"),
    FECHA_CORTE_PRODUCTO_TIPO_OPERACION_REGISTRO_DIARIO_INVENTARIO_COMBUSTIBLES("TRUNC(t.fechaCorteRegistroDiarioInventarioCombustibles), t.registroDiarioInventarioCombustibles.producto.nombreLargo, t.tipoOperacionMaestro.descripcion", "fechaCorteProductoTipoOperacionRegistroDiarioInventarioCombustibles"),
    FECHA_REGISTRO_DIARIO_INVENTARIO_COMBUSTIBLES("t.fechaRegistroDiarioInventarioCombustibles", "fechaRegistroDiarioInventarioCombustibles"),
    USUARIO_REGISTRO_DIARIO_INVENTARIO_COMBUSTIBLES("t.usuarioRegistroDiarioInventarioCombustibles", "usuarioRegistroDiarioInventarioCombustibles"),
    ESTADO_HISTORIAL_REGISTRO_DIARIO_INVENTARIO_COMBUSTIBLES("t.estadoHistorialRegistroDiarioInventarioCombustibles", "estadoHistorialRegistroDiarioInventarioCombustibles"),
    NOMBRE_ESTADO_HISTORIAL_REGISTRO_DIARIO_INVENTARIO_COMBUSTIBLES("t.estadoHistorialRegistroDiarioInventarioCombustibles", "nombreEstadoHistorialRegistroDiarioInventarioCombustibles"),
    NUMERO_ACTUAL_CONFIRMACIONES_REGISTRO_DIARIO_INVENTARIO_COMBUSTIBLES_UNIDAD_SUPERVISADA("t.numeroActualConfirmacionesRegistroDiarioInventarioCombustiblesUnidadSupervisada", "numeroActualConfirmacionesRegistroDiarioInventarioCombustiblesUnidadSupervisada"),;
        
    String sortField;
    String key;

    ListConsultaRicSortFieldEnum(String sortField, String key) {
        this.sortField = sortField;
        this.key = key;
    }

    public String getSortField() {
        return sortField;
    }

    public String getKey() {
        return key;
    }

    public static ListConsultaRicSortFieldEnum fromValue(String sortField) {
        if (sortField != null && !sortField.isEmpty()) {
            for (ListConsultaRicSortFieldEnum listConsultaRicSortFieldEnum : ListConsultaRicSortFieldEnum.values()) {
                if (listConsultaRicSortFieldEnum.getSortField() == sortField) {
                    return listConsultaRicSortFieldEnum;
                }
            }
        }
        return null;
    }

    public static ListConsultaRicSortFieldEnum fromKey(String key) {
        if (key != null && !key.isEmpty()) {
            for (ListConsultaRicSortFieldEnum listConsultaRicSortFieldEnum : ListConsultaRicSortFieldEnum.values()) {
                if (listConsultaRicSortFieldEnum.getKey().equalsIgnoreCase(key)) {
                    return listConsultaRicSortFieldEnum;
                }
            }
        }
        return null;
    }
    
}

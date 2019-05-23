package gob.osinergmin.siguoweb.enums;

public enum ListMaestroColumnaSortFieldEnum {

    ID_MAESTRO_COLUMNA("t.idMaestroColumna", "idMaestroColumna"),
    APLICACION_MAESTRO_COLUMNA("t.aplicacion", "aplicacionMaestroColumna"),
    DOMINIO_MAESTRO_COLUMNA("t.dominio", "dominioMaestroColumna"),
    CODIGO_MAESTRO_COLUMNA("t.codigo", "codigoMaestroColumna"),
    DESCRIPCION_MAESTRO_COLUMNA("t.descripcion", "descripcionMaestroColumna"),
    ESTADO_MAESTRO_COLUMNA("t.estado", "estadoMaestroColumna");
    
    String sortField;
    String key;

    ListMaestroColumnaSortFieldEnum(String sortField, String key) {
        this.sortField = sortField;
        this.key = key;
    }

    public String getSortField() {
        return sortField;
    }

    public String getKey() {
        return key;
    }

    public static ListMaestroColumnaSortFieldEnum fromValue(String sortField) {
        if (sortField != null && !sortField.isEmpty()) {
            for (ListMaestroColumnaSortFieldEnum listMaestroColumnaSortFieldEnum : ListMaestroColumnaSortFieldEnum.values()) {
                if (listMaestroColumnaSortFieldEnum.getSortField() == sortField) {
                    return listMaestroColumnaSortFieldEnum;
                }
            }
        }
        return null;
    }

    public static ListMaestroColumnaSortFieldEnum fromKey(String key) {
        if (key != null && !key.isEmpty()) {
            for (ListMaestroColumnaSortFieldEnum listMaestroColumnaSortFieldEnum : ListMaestroColumnaSortFieldEnum.values()) {
                if (listMaestroColumnaSortFieldEnum.getKey().equalsIgnoreCase(key)) {
                    return listMaestroColumnaSortFieldEnum;
                }
            }
        }
        return null;
    }
    
}

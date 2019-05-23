package gob.osinergmin.siguoweb.enums;

public enum ListUnidadSupervisadaSortFieldEnum {

    ID_UNIDAD_SUPERVISADA("t.idUnidadSupervisada", "idUnidadSupervisada"),
    NOMBRE_UNIDAD_SUPERVISADA("t.nombreUnidad", "nombreUnidadSupervisada"),
    ESTADO_UNIDAD_SUPERVISADA("t.estado", "estadoUnidadSupervisada");
    
    String sortField;
    String key;

    ListUnidadSupervisadaSortFieldEnum(String sortField, String key) {
        this.sortField = sortField;
        this.key = key;
    }

    public String getSortField() {
        return sortField;
    }

    public String getKey() {
        return key;
    }

    public static ListUnidadSupervisadaSortFieldEnum fromValue(String sortField) {
        if (sortField != null && !sortField.isEmpty()) {
            for (ListUnidadSupervisadaSortFieldEnum listUnidadSupervisadaSortFieldEnum : ListUnidadSupervisadaSortFieldEnum.values()) {
                if (listUnidadSupervisadaSortFieldEnum.getSortField() == sortField) {
                    return listUnidadSupervisadaSortFieldEnum;
                }
            }
        }
        return null;
    }

    public static ListUnidadSupervisadaSortFieldEnum fromKey(String key) {
        if (key != null && !key.isEmpty()) {
            for (ListUnidadSupervisadaSortFieldEnum listUnidadSupervisadaSortFieldEnum : ListUnidadSupervisadaSortFieldEnum.values()) {
                if (listUnidadSupervisadaSortFieldEnum.getKey().equalsIgnoreCase(key)) {
                    return listUnidadSupervisadaSortFieldEnum;
                }
            }
        }
        return null;
    }
    
}

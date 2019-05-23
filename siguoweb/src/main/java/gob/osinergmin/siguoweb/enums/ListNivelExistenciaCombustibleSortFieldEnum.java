package gob.osinergmin.siguoweb.enums;

public enum ListNivelExistenciaCombustibleSortFieldEnum {

    ID_NIVEL_EXISTENCIA_COMBUSTIBLES("t.idNivelExistenciaCombustible", "idNivelExistenciaCombustible"),
    ID_TIPO_NIVEL_EXISTENCIA_COMBUSTIBLES_MAESTRO("t.tipoNivelExistenciaCombustibleMaestro.idTipoNivelExistenciaCombustibleMaestro", "idTipoNivelExistenciaCombustibleMaestro"),
    ID_ZONA_GEOGRAFICA("t.zonaGeografica.idZonaGeografica", "idZonaGeografica"),
    NOMBRE_ZONA_GEOGRAFICA("t.zonaGeografica.nombreZonaGeografica", "nombreZonaGeografica"),
    ID_UNIDAD_SUPERVISADA("t.unidadSupervisada.idUnidadSupervisada", "idUnidadSupervisada"),
    NOMBRE_UNIDAD_SUPERVISADA("t.unidadSupervisada.nombreUnidad", "nombreUnidadSupervisada"),
    ID_PRODUCTO("t.producto.idProducto", "idProducto"),
    ID_ALMACENAMIENTO("t.almacenamiento.idAlmacenamiento", "idAlmacenamiento"),
    ID_COMPARTIMIENTO("t.compartimiento.idCompartimiento", "idCompartimiento"),
    ESTADO_NIVEL_EXISTENCIA_COMBUSTIBLES("t.estadoNivelExistenciaCombustible", "estadoNivelExistenciaCombustible");
    
    String sortField;
    String key;

    ListNivelExistenciaCombustibleSortFieldEnum(String sortField, String key) {
        this.sortField = sortField;
        this.key = key;
    }

    public String getSortField() {
        return sortField;
    }

    public String getKey() {
        return key;
    }

    public static ListNivelExistenciaCombustibleSortFieldEnum fromValue(String sortField) {
        if (sortField != null && !sortField.isEmpty()) {
            for (ListNivelExistenciaCombustibleSortFieldEnum listNivelExistenciaCombustibleSortFieldEnum : ListNivelExistenciaCombustibleSortFieldEnum.values()) {
                if (listNivelExistenciaCombustibleSortFieldEnum.getSortField() == sortField) {
                    return listNivelExistenciaCombustibleSortFieldEnum;
                }
            }
        }
        return null;
    }

    public static ListNivelExistenciaCombustibleSortFieldEnum fromKey(String key) {
        if (key != null && !key.isEmpty()) {
            for (ListNivelExistenciaCombustibleSortFieldEnum listNivelExistenciaCombustibleSortFieldEnum : ListNivelExistenciaCombustibleSortFieldEnum.values()) {
                if (listNivelExistenciaCombustibleSortFieldEnum.getKey().equalsIgnoreCase(key)) {
                    return listNivelExistenciaCombustibleSortFieldEnum;
                }
            }
        }
        return null;
    }
    
}

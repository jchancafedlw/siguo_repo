package gob.osinergmin.siguoweb.enums;

public enum ListZonaGeograficaSortFieldEnum {

    ID_ZONA_GEOGRAFICA("t.idZonaGeografica", "idZonaGeografica"),
    NOMBRE_ZONA_GEOGRAFICA("t.nombreZonaGeografica", "nombreZonaGeografica"),
    ESTADO_ZONA_GEOGRAFICA("t.estadoZonaGeografica", "estadoZonaGeografica");
    
    String sortField;
    String key;

    ListZonaGeograficaSortFieldEnum(String sortField, String key) {
        this.sortField = sortField;
        this.key = key;
    }

    public String getSortField() {
        return sortField;
    }

    public String getKey() {
        return key;
    }

    public static ListZonaGeograficaSortFieldEnum fromValue(String sortField) {
        if (sortField != null && !sortField.isEmpty()) {
            for (ListZonaGeograficaSortFieldEnum listZonaGeograficaSortFieldEnum : ListZonaGeograficaSortFieldEnum.values()) {
                if (listZonaGeograficaSortFieldEnum.getSortField() == sortField) {
                    return listZonaGeograficaSortFieldEnum;
                }
            }
        }
        return null;
    }

    public static ListZonaGeograficaSortFieldEnum fromKey(String key) {
        if (key != null && !key.isEmpty()) {
            for (ListZonaGeograficaSortFieldEnum listZonaGeograficaSortFieldEnum : ListZonaGeograficaSortFieldEnum.values()) {
                if (listZonaGeograficaSortFieldEnum.getKey().equalsIgnoreCase(key)) {
                    return listZonaGeograficaSortFieldEnum;
                }
            }
        }
        return null;
    }
    
}

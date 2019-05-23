package gob.osinergmin.siguoweb.enums;

public enum ListUbigeoSortFieldEnum {

    CODIGO_UBIGEO("t.mdiUbigeoPK.idDepartamento, t.mdiUbigeoPK.idProvincia, t.mdiUbigeoPK.idDistrito", "codigoUbigeo"),
    CODIGO_DEPARTAMENTO_UBIGEO("t.mdiUbigeoPK.idDepartamento", "codigoDepartamentoUbigeo"),
    CODIGO_PROVINCIA_UBIGEO("t.mdiUbigeoPK.idProvincia", "codigoProvinciaUbigeo"),
    CODIGO_DISTRITO_UBIGEO("t.mdiUbigeoPK.idDistrito", "codigoDistritoUbigeo"),
    NOMBRE_UBIGEO("t.nombre", "nombreUbigeo"),
    ESTADO_UBIGEO("t.estado", "estadoUbigeo");
    
    String sortField;
    String key;

    ListUbigeoSortFieldEnum(String sortField, String key) {
        this.sortField = sortField;
        this.key = key;
    }

    public String getSortField() {
        return sortField;
    }

    public String getKey() {
        return key;
    }

    public static ListUbigeoSortFieldEnum fromValue(String sortField) {
        if (sortField != null && !sortField.isEmpty()) {
            for (ListUbigeoSortFieldEnum listUbigeoSortFieldEnum : ListUbigeoSortFieldEnum.values()) {
                if (listUbigeoSortFieldEnum.getSortField() == sortField) {
                    return listUbigeoSortFieldEnum;
                }
            }
        }
        return null;
    }

    public static ListUbigeoSortFieldEnum fromKey(String key) {
        if (key != null && !key.isEmpty()) {
            for (ListUbigeoSortFieldEnum listUbigeoSortFieldEnum : ListUbigeoSortFieldEnum.values()) {
                if (listUbigeoSortFieldEnum.getKey().equalsIgnoreCase(key)) {
                    return listUbigeoSortFieldEnum;
                }
            }
        }
        return null;
    }
    
}

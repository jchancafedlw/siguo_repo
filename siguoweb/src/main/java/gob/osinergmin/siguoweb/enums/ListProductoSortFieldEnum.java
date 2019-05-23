package gob.osinergmin.siguoweb.enums;

public enum ListProductoSortFieldEnum {

    ID_PRODUCTO("t.idProducto", "idProducto"),
    NOMBRE_LARGO_PRODUCTO("t.nombreLargo", "nombreLargoProducto"),
    NOMBRE_CORTO_PRODUCTO("t.nombreCorto", "nombreCortoProducto"),
    CODIGO_PRODUCTO("t.codigo", "codigoProducto"),
    ESTADO_PRODUCTO("t.estado", "estadoProducto");
    
    String sortField;
    String key;

    ListProductoSortFieldEnum(String sortField, String key) {
        this.sortField = sortField;
        this.key = key;
    }

    public String getSortField() {
        return sortField;
    }

    public String getKey() {
        return key;
    }

    public static ListProductoSortFieldEnum fromValue(String sortField) {
        if (sortField != null && !sortField.isEmpty()) {
            for (ListProductoSortFieldEnum listProductoSortFieldEnum : ListProductoSortFieldEnum.values()) {
                if (listProductoSortFieldEnum.getSortField() == sortField) {
                    return listProductoSortFieldEnum;
                }
            }
        }
        return null;
    }

    public static ListProductoSortFieldEnum fromKey(String key) {
        if (key != null && !key.isEmpty()) {
            for (ListProductoSortFieldEnum listProductoSortFieldEnum : ListProductoSortFieldEnum.values()) {
                if (listProductoSortFieldEnum.getKey().equalsIgnoreCase(key)) {
                    return listProductoSortFieldEnum;
                }
            }
        }
        return null;
    }
    
}

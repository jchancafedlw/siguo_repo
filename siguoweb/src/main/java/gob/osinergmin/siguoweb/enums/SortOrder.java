package gob.osinergmin.siguoweb.enums;

public enum SortOrder {

    ASC("asc"),
    DESC("desc");
    String order;

    SortOrder(String order) {
        this.order = order;
    }

    public String getOrder() {
        return order;
    }

    public static SortOrder fromValue(String order) {
        if (order != null && !order.isEmpty()) {
            for (SortOrder sortOrder : SortOrder.values()) {
                if (sortOrder.getOrder().equalsIgnoreCase(order)) {
                    return sortOrder;
                }
            }
        }
        return null;
    }
}

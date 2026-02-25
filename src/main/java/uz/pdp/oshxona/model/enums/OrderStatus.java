package uz.pdp.oshxona.model.enums;

public enum OrderStatus {
    CREATED,
    CANCELED,
    ACCEPTED,
    DONE;

    public static String statusText(OrderStatus status) {
        return switch (status) {
            case DONE -> "Yetkazilgan✅";
            case CANCELED -> "Qabul qilinmagan❌";
            case CREATED -> "Jarayonda...🕑";
            case ACCEPTED -> "Tayyorlanmoqda...🧑‍🍳";
        };
    }

}
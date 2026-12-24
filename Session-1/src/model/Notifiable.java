package model;

public interface Notifiable {
    void sendNotification(String message);

    default String notificationChannel() {
        return "SMS";
    }

    static boolean isMessageValid(String message) {
        return message != null && !message.isBlank();
    }
}

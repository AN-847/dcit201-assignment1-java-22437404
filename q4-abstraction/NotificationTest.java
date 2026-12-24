// Name: Apoga Nelly | Student ID: 22437404 | Question 4
public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        service.add(new SmsNotification("0241234567",
                "This is a short SMS message for the students."));
        service.add(new SmsNotification("0551234567",
                "This SMS message is deliberately longer than one hundred and sixty characters. "
                + "It is used to test that the cost is charged for every 160 characters or part of 160 characters."));
        service.add(new EmailNotification("nelly@example.com", "Your lecture has been moved."));
        service.add(new PushNotification("tok_123456789", "A new notice is available."));
        service.add(new EmailNotification("wrong-email", "This recipient is invalid."));

        double total = service.sendAll();
        System.out.printf("Total cost: GHS %.2f%n", total);

        service.scheduleAll("2026-12-22 08:00");
    }
}

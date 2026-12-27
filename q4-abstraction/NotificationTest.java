// Name: Teye-Wayo Mavis Marteykie
// Student ID: 22443766
// Question 4: Abstraction - Test Program

public class NotificationTest {
    public static void main(String[] args) {
        System.out.println("=== Q4: Student Notification Service Test ===");

        NotificationService service = new NotificationService();

        String longSms = "Reminder: Your DCIT 201 OOP assignment is due soon. "
                + "Please ensure all four folders are pushed to your public GitHub repository, "
                + "verify your README.md is complete, and upload the downloaded ZIP to Sakai before the deadline.";

        service.add(new SmsNotification("0241234567", "Class moved to Room NNB 2."));
        service.add(new SmsNotification("0559876543", longSms));
        service.add(new EmailNotification("student@ug.edu.gh", "Your midterm results have been posted."));
        service.add(new PushNotification("tok_abc1234567", "New lecture slides uploaded."));
        service.add(new SmsNotification("12345", "This should fail validation."));

        double totalCost = service.sendAll();
        System.out.printf("%nTotal Cost of valid notifications: GHS %.2f%n", totalCost);

        System.out.println("\nScheduling valid Schedulable notifications:");
        service.scheduleAll("2026-12-28 08:00");
    }
}
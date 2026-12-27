// Name: Teye-Wayo Mavis Marteykie
// Student ID: 22443766
// Question 4: Abstraction (Student Notification Service)

public class EmailNotification extends Notification implements Schedulable {
    public EmailNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "Email";
    }

    @Override
    public boolean isValidRecipient() {
        String r = getRecipient();
        if (r == null) {
            return false;
        }
        int atIndex = r.indexOf('@');
        return atIndex >= 0 && r.indexOf('.', atIndex + 1) > atIndex;
    }

    @Override
    public double getCost() {
        return 0.0;
    }

    @Override
    public String schedule(String dateTime) {
        return "[Email] Scheduled for " + getRecipient() + " at " + dateTime;
    }
}
// Name: Asamoah Edwin Mantey | Student ID: 22446821 | Question 4
public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();
        service.add(new SmsNotification("0594465113", "Lectures start on Monday."));
        service.add(new SmsNotification("0550329028", "Reminder: register your courses. ".repeat(6)));
        service.add(new EmailNotification("student@st.ug.edu.gh", "Your results are now available on the portal."));
        service.add(new PushNotification("tok_abc12345", "Class moved to Room 2."));
        service.add(new EmailNotification("wrong.address", "This should fail."));

        double total = service.sendAll();
        System.out.printf("Total cost: GHS %.2f%n", total);
        service.scheduleAll("2027-01-15 08:00");
    }
}

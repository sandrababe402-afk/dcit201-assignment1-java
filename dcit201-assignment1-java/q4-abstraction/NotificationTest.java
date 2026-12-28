// Name: YOUR_NAME | Student ID: STUDENT_ID | Question 4
public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        service.add(new SmsNotification("0241234567", "Class is at 8am."));
        service.add(new SmsNotification("0209876543", "Reminder: ".repeat(20)));
        service.add(new EmailNotification("ama@st.ug.edu.gh", "Your results are now available on the portal."));
        service.add(new EmailNotification("kofi.ug.edu", "This address has no @ sign."));
        service.add(new PushNotification("tok_abc12345", "New assignment posted."));
        service.add(new PushNotification("tok_1", "This token is too short."));

        double total = service.sendAll();
        System.out.printf("Total cost: GHS %.2f%n", total);
        service.scheduleAll("2027-01-11 08:00");
    }
}

/*
 * Name: Anass Abdallah
 * Student ID: 22486389
 * Question: 4
 */


public class NotificationTest {

    public static void main(String[] args) {

        NotificationService service = new NotificationService();

        service.add(new SmsNotification(
                "0505146849",
                "Lectures commence on Monday, 4th January." + " Please check your timetable and be present in class. Attendance will be taken!" ));

        service.add(new EmailNotification(
                "aanass001@st.ug.edu.gh",
                "Lectures commence on Monday, 4th January. Please check your timetable and be present in class. Attendance will be taken!"));

        service.add(new PushNotification(
                "tok_1234567890","DCIT 201 Lab Assignment 1 is due on Monday, 28th December. Please submit your work on time to meet the deadline."
        ));

        service.add(new SmsNotification(
                "0505146845",
                "Dear Computer Science students, the DCIT 201 lab on object-oriented programming "
+ "will cover encapsulation, inheritance, polymorphism and abstraction. "
+ "Bring your laptop when attending the tutorial class and ensure you have the necessary software installed."
        ));

        service.add(new EmailNotification(
                "student@example.com",
                "DCIT 211 Class has been cancelled!!"
        ));

        service.add(new PushNotification(
                "tok_9876543210",
                "Your course registration has been received successfully."
        ));

        service.add(new EmailNotification(
                "invalid-email",
                "Your application has been declined"
        ));

        double total = service.sendAll();

        System.out.printf("%nTotal Notification Cost: GHS %.2f%n", total);

        System.out.println("\n   SCHEDULING NOTIFICATIONS    ");

        service.scheduleAll("2026-12-28 08:00 AM");
    }
}

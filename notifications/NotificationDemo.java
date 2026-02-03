public class NotificationDemo {
        public static void main(String[] args) {
            Notification n1 = new Notification("Hello Base");
            Notification n2 = new EmailNotification("Hello Email", "MKuser@example.com");
            Notification n3 = new SecureEmailNotification("Hello Secure", "MKleader@example.com", true);

            System.out.println(n1.send());
            System.out.println(n2.send());
            System.out.println(n3.send());
        }
    }

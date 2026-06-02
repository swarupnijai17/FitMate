package fitmate.util;

import java.util.Properties;
import jakarta.mail.*;
import jakarta.mail.internet.*;

public class EmailUtil {

    // ✅ MUST MATCH THE GMAIL ACCOUNT USED TO CREATE APP PASSWORD
    private static final String FROM_EMAIL = "Your email";
    private static final String APP_PASSWORD = "Password"; // 16-char APP PASSWORD

    // =========================
    // SEND RESET PASSWORD MAIL
    // =========================
    public static boolean sendPasswordEmail(String toEmail, String newPassword) {

        Session session = createSession();

        try {
            Message message = new MimeMessage(session);
            message.setFrom(new InternetAddress(FROM_EMAIL));
            message.setRecipients(
                    Message.RecipientType.TO,
                    InternetAddress.parse(toEmail)
            );
            message.setSubject("FitMate Password Reset");

            message.setText(
                "Hello,\n\n"
              + "Your FitMate password has been reset.\n\n"
              + "Temporary Password: " + newPassword + "\n\n"
              + "Please log in and change your password.\n\n"
              + "— FitMate Team"
            );

            Transport.send(message);
            return true;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // =================
    // SEND OTP EMAIL
    // =================
    public static boolean sendOTP(String toEmail, String otp) {

        Session session = createSession();

        try {
            Message message = new MimeMessage(session);
            message.setFrom(new InternetAddress(FROM_EMAIL));
            message.setRecipients(
                    Message.RecipientType.TO,
                    InternetAddress.parse(toEmail)
            );
            message.setSubject("FitMate OTP Verification");

            message.setText(
                "Hello,\n\n"
              + "Your OTP for resetting FitMate password is:\n\n"
              + otp + "\n\n"
              + "This OTP is valid for this session only.\n\n"
              + "— FitMate Team"
            );

            Transport.send(message);
            return true;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // =========================
    // COMMON SMTP CONFIG
    // =========================
    private static Session createSession() {

        Properties props = new Properties();
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");
        props.put("mail.smtp.host", "smtp.gmail.com");
        props.put("mail.smtp.port", "587");

        Session session = Session.getInstance(props,
            new Authenticator() {
                @Override
                protected PasswordAuthentication getPasswordAuthentication() {
                    return new PasswordAuthentication(FROM_EMAIL, APP_PASSWORD);
                }
            }
        );

        session.setDebug(true); // 🔍 keep for testing
        return session;
    }

    // ==========
    // TEST ONLY
    // ==========
    public static void main(String[] args) {
        boolean sent = sendOTP("your_test_email@gmail.com", "654321");
        System.out.println("Mail sent: " + sent);
    }
}

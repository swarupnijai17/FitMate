package fitmate.dao;

import fitmate.database.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class ForgotPasswordDAO {

    // 🔹 Check if email exists
    public static boolean emailExists(String email) {

        String sql = "SELECT 1 FROM users WHERE email = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, email);
            return ps.executeQuery().next();

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // 🔹 Update password after OTP verification
    public static boolean updatePassword(String email, String newPassword) {

        String sql = "UPDATE users SET password = ? WHERE email = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, newPassword);
            ps.setString(2, email);
            ps.executeUpdate();
            return true;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}

package Config;

import java.sql.*;
import javax.swing.JOptionPane;


/**
 *
 * @author najwan mursyidan
 */


public class koneksi {
    Connection cn;
    public static Connection bukakoneksi() {
        try {
            String url = System.getenv("PET_FAMILY_DB_URL");
            String user = System.getenv("PET_FAMILY_DB_USER");
            String password = System.getenv("PET_FAMILY_DB_PASSWORD");

            if (url == null || url.isBlank()
                    || user == null || user.isBlank()
                    || password == null || password.isBlank()) {
                throw new SQLException("Set PET_FAMILY_DB_URL, PET_FAMILY_DB_USER, and PET_FAMILY_DB_PASSWORD.");
            }

            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection cn = DriverManager.getConnection(url, user, password);
            return cn;
        } catch (ClassNotFoundException | SQLException e) {
            JOptionPane.showMessageDialog(null, e);
            return null;
        }
    }
}
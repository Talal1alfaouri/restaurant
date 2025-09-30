package cafe.management.system;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {
    private static Connection connection;

    // إعدادات اتصال XAMPP MySQL الافتراضية
    private static final String DB_URL = "jdbc:mysql://localhost:3306/rms";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "";  // كلمة المرور فارغة في XAMPP افتراضياً

    public static Connection getConnection() {
        try {
            if (connection == null || connection.isClosed()) {
                Class.forName("com.mysql.cj.jdbc.Driver");  // استخدام درايفر MySQL الحديث
                connection = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
                System.out.println("تم الاتصال بقاعدة البيانات بنجاح!");
            }
        } catch (ClassNotFoundException e) {
            System.err.println("خطأ: لم يتم العثور على درايفر MySQL!");
            e.printStackTrace();
        } catch (SQLException e) {
            System.err.println("خطأ في الاتصال بقاعدة البيانات!");
            e.printStackTrace();
        }
        return connection;
    }

    public static void closeConnection() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
                System.out.println("تم إغلاق الاتصال بقاعدة البيانات.");
            }
        } catch (SQLException e) {
            System.err.println("خطأ في إغلاق الاتصال!");
            e.printStackTrace();
        }
    }
}
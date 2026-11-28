package ketnoi;

import java.sql.Connection;
import java.sql.DriverManager;

public class ketnoisql {

    private static final String HOST = "localhost";
    private static final String PORT = "1433";
    private static final String DB   = "QlSach";
    private static final String USER = "sa";
    private static final String PASS = "123";

    public static Connection getConnection() throws Exception {
        try {
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
        } catch (ClassNotFoundException e) {
            throw new Exception("Không tìm thấy driver SQL Server. Hãy kiểm tra sqljdbc4-3.0.jar trong WEB-INF/lib.");
        }

        String url = "jdbc:sqlserver://" + HOST + ":" + PORT
                   + ";databaseName=" + DB + ";loginTimeout=15";

        return DriverManager.getConnection(url, USER, PASS);
    }
}
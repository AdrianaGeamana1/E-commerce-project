package siit.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DataBaseManager {

    public static Connection getPostgreSqlDataSourceConnection() throws SQLException {
        //config ca sa va conectati la Postgre
        String url = "";
        String user = "";
        String password = "";
        return DriverManager.getConnection(url, user, password);

    }


}

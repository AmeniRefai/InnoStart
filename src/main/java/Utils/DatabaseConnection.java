
package Utils;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {

    private static final String URL = "jdbc:mysql://localhost:3306/business_et_entrepreneuriat";
    private static final String USER = "root";
    private static final String PASS = "";

    private static Connection cnx;

    public static Connection getInstance() {
        if (cnx == null) {
            try {
                cnx = DriverManager.getConnection(URL, USER, PASS);
                System.out.println("Connexion MySQL OK ✔");
            } catch (SQLException e) {
                System.out.println("Erreur connexion MySQL ❌");
                e.printStackTrace();
            }
        }
        return cnx;
    }
}


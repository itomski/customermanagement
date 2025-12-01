package de.gfn.customermanagement;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseUtils {

    // TODO: Zugangsdaten aus einer Datei einlesen
    private static final String DB_HOST = "localhost";
    private static final String DB_PORT = "8889"; // Standard 3306
    private static final String DB_NAME = "customermanagement";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "root"; // XAMP Standard ""

    private DatabaseUtils() {
    }

    public static Connection getConnection() throws SQLException {
        final String DSN = "jdbc:mysql://" + DB_HOST + ":" + DB_PORT + "/" + DB_NAME;
        return DriverManager.getConnection(DSN, DB_USER, DB_PASSWORD);
    }
}

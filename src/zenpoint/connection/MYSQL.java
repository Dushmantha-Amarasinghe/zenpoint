package zenpoint.connection;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Properties;
import java.util.logging.Level;
import java.util.logging.Logger;

public class MYSQL {

    private static final String DATABASE = "zenpoint";
    private static Connection connection;

    static {
        try {
            Properties config = new Properties();
            try (FileInputStream in = new FileInputStream(new File(System.getProperty("user.dir"), "mysql.cnf"))) {
                config.load(in);
            }
            Class.forName("com.mysql.cj.jdbc.Driver");
            connection = DriverManager.getConnection(
                    "jdbc:mysql://" + value(config, "host", "127.0.0.1") + ":" + value(config, "port", "3306") + "/" + DATABASE,
                    value(config, "user", ""),
                    value(config, "password", ""));
        } catch (IOException | SQLException | ClassNotFoundException e) {
            Logger.getLogger(MYSQL.class.getName()).log(Level.SEVERE, null, e);
        }
    }

    private static String value(Properties config, String key, String fallback) {
        String v = config.getProperty(key, fallback).trim();
        if (v.length() >= 2 && ((v.startsWith("\"") && v.endsWith("\"")) || (v.startsWith("'") && v.endsWith("'")))) {
            v = v.substring(1, v.length() - 1);
        }
        return v;
    }

    public static ResultSet executeSearch(String query, Object... params) throws SQLException {
        PreparedStatement statement = connection.prepareStatement(query);
        bind(statement, params);
        statement.closeOnCompletion();
        return statement.executeQuery();
    }

    public static void executeIUD(String query, Object... params) {
        try (PreparedStatement statement = connection.prepareStatement(query)) {
            bind(statement, params);
            statement.executeUpdate();
        } catch (SQLException ex) {
            Logger.getLogger(MYSQL.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    private static void bind(PreparedStatement statement, Object[] params) throws SQLException {
        for (int i = 0; i < params.length; i++) {
            statement.setObject(i + 1, params[i]);
        }
    }
}

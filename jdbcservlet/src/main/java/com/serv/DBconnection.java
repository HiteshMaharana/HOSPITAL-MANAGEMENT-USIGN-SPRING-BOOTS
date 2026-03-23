
package com.serv;

import java.sql.Connection;
import java.sql.DriverManager;
class DBConnection {

    public static Connection getConnection() {

        Connection con = null;

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/jspuserdb",
                    "root",
                    "Puppun@2005"
            );

        } catch (Exception e) {
            e.printStackTrace();
        }

        return con;
    }
}
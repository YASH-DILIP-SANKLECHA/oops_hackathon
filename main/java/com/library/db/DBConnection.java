package com.library.db;

import java.sql.Connection;
import java.sql.DriverManager;


// database connection
public class DBConnection
{
    public static Connection getConnection(String dbName)
    {
        Connection con = null;

        try
        {
            Class.forName("com.mysql.cj.jdbc.Driver");

            con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/" + dbName,
                    "root",
                    "");
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }

        return con;
    }
}

package com.cli;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Client {
	public static void main(String[] args) throws ClassNotFoundException, SQLException {
     Class.forName("com.mysql.cj.jdbc.Driver");

	Connection con = DriverManager.getConnection(
			"jdbc:mysql://localhost:8081/gestion_clients",
			"root","root_pwd"
);
    Statement stmt = con.createStatement();
    ResultSet rs = stmt.executeQuery("SELECT*FROM Client") ;
    while(rs.next()) {
    	System.out.println(rs.getInt("id"));
    	System.out.println(rs.getString("nom"));
    	System.out.println(rs.getString("prenom"));
    	System.out.println(rs.getInt("age"));

    	
    }
    rs.close();
    stmt.close();
    con.close();

}
}
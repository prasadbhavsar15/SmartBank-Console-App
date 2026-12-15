package banki_Management_System;

import java.sql.Connection;
import java.sql.DriverManager;

public class ConnectioDB 
{
	String driver = "oracle.jdbc.OracleDriver";
	String url = "jdbc:oracle:thin:@localhost:1521:FREE";
	String user = "prasad";
	String password = "prasad";
	
	Connection getcon()
	{
		Connection con = null;
		try 
		{
			Class.forName(driver);
			 con = DriverManager.getConnection(url, user, password);
//			 System.out.println("Database Connected");			
		}
		catch (Exception e) 
		{
			e.printStackTrace();
		}
		return con ;
	}
}

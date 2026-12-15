package banki_Management_System;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class Admin_Login 
{
	ConnectioDB c = new ConnectioDB();
	Scanner sc = new Scanner(System.in);
	Connection con = c.getcon();
	public void login()
	{
		System.out.println("Login Consol\n");
		System.out.println("---------------------------");
		try
		{
			PreparedStatement pstmt = con.prepareStatement("SELECT * FROM BMSADMINLOGIN WHERE USERNAME = ? AND PASSWORD = ?");
			
			System.out.print("Enter Your Username :"); String username = sc.nextLine();
			System.out.print("Enter Your Password :"); String password = sc.nextLine();
			
			pstmt.setString(1, username);
			pstmt.setString(2, password);
			
			ResultSet rs = pstmt.executeQuery();
			
			if (rs.next())
			{
				System.out.println("\nLogin Sucessfull");
				Dashboard();
			}
			else
			{
				System.out.println("\nInvalid Credentials");
			}
			
		}
		catch (Exception e) 
		{
			e.printStackTrace();
		}
	}
	public void Dashboard()
	{
		Admin_login_Operation a= new Admin_login_Operation();
	
		System.out.println("\nWelcome Admin");
		System.out.println("\n------------------------------------------------------------------------------------------------------------------------------------");
		System.out.println("1.View All Customer 	2. Search Customer		3. View All Account				4. View All Transaction			5. Search Transaction");
		System.out.println("6.Freez Account		7. Unfreez Account		8. Close Customer Acoount			9. Daily Transaction Summury		10. Logout");
		System.out.println("\n------------------------------------------------------------------------------------------------------------------------------------");
		System.out.print("Enter Your Choice :");
		try 
		{
			int choice = Integer.parseInt(IO.readln());		
			
			switch (choice) 
			{
				case 1 ->
				{
					a.viewAllCustomer();
				}
				case 2 ->
				{
					a.searchCustomer();
					
				}
				case 3 ->
				{
					a.viewAllCustomer();
				}
				case 4 ->
				{
					a.viewAllTransaction();
				}
				case 5 ->
				{
					a.searchTransaction();
					
				}
				case 6 ->
				{
					a.freeze();					
				}
				case 7 ->
				{
					a.unfreeze();
				}
				case 8 ->
				{
					a.closeAccount();
				}
				case 9 ->
				{
					a.summury();
				}
				case 10 ->
				{
					System.out.println("Admin Logout Sucessfully");
				}
				default ->System.out.println("Invalid Choice ");
			}
		}
		catch (NumberFormatException e) 
		{
			System.out.println("Enter Number");
		}
	}

}

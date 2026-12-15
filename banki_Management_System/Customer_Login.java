package banki_Management_System;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class Customer_Login 
{
	ConnectioDB c = new ConnectioDB();
	Scanner sc = new Scanner(System.in);
	Connection con = c.getcon();
	int balance = 0;
	public void cutomerLogin()
	{
		try 
		{
			PreparedStatement pstmt = con.prepareStatement("select * from BMSCUSTOMERLOGIN where CUSTOMER_ID =?");
			System.out.print("Enter Customer ID (Provided by bank) :");
			String custid = sc.nextLine();
			String accno = null;
			
			
			pstmt.setString(1, custid);
			ResultSet rs = pstmt.executeQuery();
			if(rs.next())
			{
				accno =rs.getString(2);
				balance = rs.getInt(4);
				System.out.println("\n******************** WELLCOME "+rs.getString(3)+" ********************");
				System.out.println("Your Account Details :\n");
				System.out.println("Customer Number :"+rs.getString(1)+" | Account Number :"+rs.getString(2));
				System.out.println("Total Balance   :"+rs.getInt(4));
				System.out.println("Total Debit     :"+rs.getInt(5));
				System.out.println("Account Status  :"+rs.getString(6));
				System.out.println("\n******************** Thank You For Choosing Our Bank ********************");
				if (rs.getString(6).equalsIgnoreCase("unfreeze"))
				{
					System.out.println("\nWelcome DashBoard\n");
					aDashboard(accno );
				}
				else 
				{
					System.err.println("your Account is freeze you can't Perform any transaction");
				}
			}
			else
			{
				System.out.println("User Not Found :) !!");
			}
		}
		catch (Exception e) 
		{
			e.printStackTrace();
		}
	}
	
	public void aDashboard(String accno )
	{
		Customer_Login_Operations c = new Customer_Login_Operations();
	
		System.out.println("------------------------------------------------------------------------------------------------------------------------------------");
		System.out.println("1. Deposite Money		2. Withdraw Money		3. Transfer Money");
		System.out.println("4. Mini Statement		5. Update Profile		6. Close Account 	7. Logout ");
		System.out.println("\n------------------------------------------------------------------------------------------------------------------------------------");
		System.out.print("Enter Your Choice :");
		try 
		{
			int choice = Integer.parseInt(IO.readln());		
			
			switch (choice) 
			{
				case 1 ->
				{
					
					c.depositeMoney(accno);
				}
				case 2 ->
				{
					c.withdrawMoney(accno);					
				}
				case 3 ->
				{
					c.transferMoney(accno ,balance );				
				}
				case 4 ->
				{
					c.miniStatement(accno);
				}
				case 5 ->
				{
					c.updateInfo(accno);
					
				}
				case 6 ->
				{
					c.closeAcc(accno);
				}
				
				case 7 ->
				{
					System.out.println("User Logout Sucessfully");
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

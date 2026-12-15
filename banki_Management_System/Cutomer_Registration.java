package banki_Management_System;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class Cutomer_Registration 
{
	ConnectioDB c = new ConnectioDB();
	Connection con = c.getcon();
	Scanner sc = new Scanner(System.in);
	
	public void registerCustomer()
	{
		String phone , aadhar , pan , dob;
		int bal;
		try 
		{
			PreparedStatement pstmt = con.prepareStatement("Insert into BMSCUSTOMERREGISTRATION values ('CUST'||CUSTOMER_ID.NEXTVAL , 'SBI'||ACCOUNT_NO.NEXTVAL,?,?,?,?,?,?,?,?,?)");
			PreparedStatement pstmt1 = con.prepareStatement("insert into BMSTXNHISTORY values ('TXN'||TXN_ID.NEXTVAL,?,?,?,?, SYSDATE)");
			PreparedStatement pstmt2 = con.prepareStatement("select * from BMSCUSTOMERREGISTRATION WHERE NAME =?");
			PreparedStatement pstmt3 = con.prepareStatement("insert into BMSCUSTOMERLOGIN values(?,?,?,?,?,?)");
			
			System.out.print("Enter Your Name :");   
			String name = sc.nextLine();
			
			while(true)
			{
				System.out.print("Enter you Date Of Birth (yyyy-mm-dd) :"); 
				 dob = sc.nextLine();
				 if(dob.matches("\\d{4}-\\d{2}-\\d{2}"))
				 {
					 break;
				 }
				 System.err.println("please enter valid dob (yyyy-mm-dd)");
			}
			
			while (true)
			{
				System.out.print("Enter Phone Number :");
				phone = sc.nextLine();
				if(phone.matches("\\d{10}"))
				{
					break;
				}
				System.err.println("Please Enter Valid Phone Number");
			}
			
			System.out.print("Enter Your Email :");
			String email = sc.nextLine();
			
			System.out.print("Enter Your Address :");
			String add = sc.nextLine();
			
			while(true)
			{
				System.out.print("Enter Your Aadhar Number :");
				 aadhar = sc.nextLine();
				 if (aadhar.matches("\\d{12}"))
				 {
					 break;
				 }
				 System.err.println("Enter 12 Digit Aadhar Number");
			}
			
			while(true)
			{
				System.out.println("Enter PAN-Card Number :");
				 pan = sc.nextLine();
				if(pan.length()==10)
				{
					break;
				}
				System.err.println("Enter 10 Digit PAN No");
			}
			
			while(true)
			{
				System.out.println("Enter you Initial Deposit");
				try
				{
					 bal = Integer.parseInt( sc.nextLine());
					break;
				}
				catch(NumberFormatException e)
				{
					System.err.println("Enter Numeric Value");
				}
			}
			
			
			pstmt.setString(1, name);
			pstmt.setDate(2, java.sql.Date.valueOf(dob));
			pstmt.setString(3,phone);
			pstmt.setString(4,email);
			pstmt.setString(5,add);
			pstmt.setString(6,aadhar);
			pstmt.setString(7,pan);
			pstmt.setInt(8,bal);
			pstmt.setString(9, "unfreeze");
			
			int rowcount = pstmt.executeUpdate();
			if(rowcount==1)
			{
				System.out.println("Account Created..");
			}
			else
			{
				System.out.println("Account Not Created");
			}
			
			
			pstmt2.setString(1, name);
			ResultSet rs = pstmt2.executeQuery();
			String accno = null;
			String custId =null;
			if (rs.next())
			{
				custId = rs.getString(1);
				accno = rs.getString(2);
			}
			
			pstmt1.setString(1, accno);
			pstmt1.setString(2, "Deposite");
			pstmt1.setInt(3, bal);
			pstmt1.setString(4, "NULL");
			
			int count1 = pstmt1.executeUpdate();
			if(count1==1)
			{
				System.out.println("Transaction Sucessfull");
			}
			else
			{
				System.out.println("Ammount not deposited");
			}
			
			
			pstmt3.setString(1, custId);
			pstmt3.setString(2, accno);
			pstmt3.setString(3, name);
			pstmt3.setInt(4, bal);
			pstmt3.setInt(5, 0);
			pstmt3.setString(6, "unfreeze");
			int count2 = pstmt3.executeUpdate();
			if(count2==1)
			{
				System.out.println("Customer DashBoard Created");
			}
			else
			{
				System.out.println("Customer DashBoard Creation Failed");
			}
			
			
			
		} 
		catch (Exception e) 
		{
			e.printStackTrace();
		}
	}

}

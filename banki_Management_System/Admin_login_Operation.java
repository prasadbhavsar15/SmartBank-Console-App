package banki_Management_System;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;


public class Admin_login_Operation 
{
	Scanner sc = new Scanner(System.in);
	Admin_Login a= new Admin_Login();
	ConnectioDB c = new ConnectioDB();
	
	Connection con = c.getcon();
	
		
	public void viewAllCustomer()
	{
		try 
		{
			PreparedStatement pstmt = con.prepareStatement("select * from BMSCUSTOMERREGISTRATION");
			ResultSet rs = pstmt.executeQuery();
			while(rs.next())
			{
				System.out.println("Customer-ID: " + rs.getString(1) +" | Account-No: " + rs.getString(2) +" | Name: " + rs.getString(3) +" | DOB: " + rs.getDate(4) +" | Phone: " + rs.getString(5) +" | Email: " + rs.getString(6) +" | Address: " + rs.getString(7) +" | Aadhaar: " + rs.getString(8) +" | PAN: " + rs.getString(9) +" | Initial-Deposit: " + rs.getInt(10) +" | Account-Status: " + rs.getString(11));
			}
		} 
		catch (SQLException e) 
		{
			e.printStackTrace();
		}
		a.Dashboard();
	}
	
	
	public void searchCustomer()
	{
		try 
		{
			PreparedStatement pstmt1 = con.prepareStatement("select * from BMSCUSTOMERREGISTRATION where CUSTOMER_ID =? ");
			PreparedStatement pstmt2 = con.prepareStatement("select * from BMSCUSTOMERREGISTRATION where ACCOUNT_NO =? ");
			PreparedStatement pstmt3 = con.prepareStatement("select * from BMSCUSTOMERREGISTRATION where PH_NO =? ");
			PreparedStatement pstmt4 = con.prepareStatement("select * from BMSCUSTOMERREGISTRATION where EMAIL =? ");
			PreparedStatement pstmt5 = con.prepareStatement("select * from BMSCUSTOMERREGISTRATION where PAN_NO =? ");
			
			System.out.println("Search Customer data using");
			System.out.println("1. Customer ID \n2. Account No\n3. Phone No \n4. Email ID \n5. PAN-Card Number");
			System.out.println("---------------------------------------------------");
			System.out.print("Enter Choice :");
			int choice =Integer.parseInt(sc.nextLine());
			System.out.println("---------------------------------------------------------");
			switch(choice)
			{
				case 1->
				{
					System.out.print("Enter Customer ID :"); String custID = sc.nextLine();
					pstmt1.setString(1, custID);
					ResultSet rs = pstmt1.executeQuery();
					if(rs.next())
					{
						System.out.println("Customer-ID     :"+rs.getString(1)+" Account-No :"+rs.getString(2));
						System.out.println("Name            :"+rs.getString(3));
						System.out.println("DOB             :"+rs.getDate(4));
						System.out.println("Phone           :"+rs.getString(5));
						System.out.println("Email           :"+rs.getString(6));
						System.out.println("Address         :"+rs.getString(7));
						System.out.println("Addhar          :"+rs.getString(8));
						System.out.println("PAN             :"+rs.getString(9));
						System.out.println("Initial-Deposit :"+rs.getInt(10));
						System.err.println("Account-Status  :"+rs.getString(11));
					}
					
				}
				case 2->
				{
					System.out.print("Enter Account No :"); String custID = sc.nextLine();
					pstmt2.setString(1, custID);
					ResultSet rs = pstmt2.executeQuery();
					if(rs.next())
					{
						System.out.println("Customer-ID     :"+rs.getString(1)+" Account-No :"+rs.getString(2));
						System.out.println("Name            :"+rs.getString(3));
						System.out.println("DOB             :"+rs.getDate(4));
						System.out.println("Phone           :"+rs.getString(5));
						System.out.println("Email           :"+rs.getString(6));
						System.out.println("Address         :"+rs.getString(7));
						System.out.println("Addhar          :"+rs.getString(8));
						System.out.println("PAN             :"+rs.getString(9));
						System.out.println("Initial-Deposit :"+rs.getInt(10));
						System.err.println("Account-Status  :"+rs.getString(11));
					}
					
				}
				case 3->
				{
					System.out.print("Enter Phone No :"); String custID = sc.nextLine();
					pstmt3.setString(1, custID);
					ResultSet rs = pstmt3.executeQuery();
					if(rs.next())
					{
						System.out.println("Customer-ID     :"+rs.getString(1)+" Account-No :"+rs.getString(2));
						System.out.println("Name            :"+rs.getString(3));
						System.out.println("DOB             :"+rs.getDate(4));
						System.out.println("Phone           :"+rs.getString(5));
						System.out.println("Email           :"+rs.getString(6));
						System.out.println("Address         :"+rs.getString(7));
						System.out.println("Addhar          :"+rs.getString(8));
						System.out.println("PAN             :"+rs.getString(9));
						System.out.println("Initial-Deposit :"+rs.getInt(10));
						System.err.println("Account-Status  :"+rs.getString(11));
					}
					
				}
				case 4->
				{
					System.out.print("Enter Email ID :"); String custID = sc.nextLine();
					pstmt4.setString(1, custID);
					ResultSet rs = pstmt4.executeQuery();
					if(rs.next())
					{
						System.out.println("Customer-ID     :"+rs.getString(1)+" Account-No :"+rs.getString(2));
						System.out.println("Name            :"+rs.getString(3));
						System.out.println("DOB             :"+rs.getDate(4));
						System.out.println("Phone           :"+rs.getString(5));
						System.out.println("Email           :"+rs.getString(6));
						System.out.println("Address         :"+rs.getString(7));
						System.out.println("Addhar          :"+rs.getString(8));
						System.out.println("PAN             :"+rs.getString(9));
						System.out.println("Initial-Deposit :"+rs.getInt(10));
						System.err.println("Account-Status  :"+rs.getString(11));
					}
					
				}
				case 5->
				{
					System.out.print("Enter PAN NO :"); String custID = sc.nextLine();
					pstmt5.setString(1, custID);
					ResultSet rs = pstmt5.executeQuery();
					if(rs.next())
					{
						System.out.println("Customer-ID     :"+rs.getString(1)+" Account-No :"+rs.getString(2));
						System.out.println("Name            :"+rs.getString(3));
						System.out.println("DOB             :"+rs.getDate(4));
						System.out.println("Phone           :"+rs.getString(5));
						System.out.println("Email           :"+rs.getString(6));
						System.out.println("Address         :"+rs.getString(7));
						System.out.println("Addhar          :"+rs.getString(8));
						System.out.println("PAN             :"+rs.getString(9));
						System.out.println("Initial-Deposit :"+rs.getInt(10));
						System.err.println("Account-Status  :"+rs.getString(11));
					}
					
				}
				default -> System.out.println("Invalid Choice");
				
			}
			System.out.println("---------------------------------------------------------");
			
		}
		catch (Exception e) 
		{
			e.printStackTrace();
		}
		a.Dashboard();
	}
	
	public void freeze()
	{
		try 
		{
			PreparedStatement pstmt=con.prepareStatement("update BMSCUSTOMERREGISTRATION set STATUS = ? where ACCOUNT_NO = ?");
			PreparedStatement pstmt1=con.prepareStatement("update BMSCUSTOMERLOGIN set STATUS = ? where ACCOUNT_NO = ?");
			System.out.print("Enter Account Number TO Freeze Account :"); String accNo = sc.nextLine();
			pstmt.setString(1, "freeze");
			pstmt.setString(2, accNo);
			pstmt1.setString(1, "freeze");
			pstmt1.setString(2, accNo);
			System.out.print("Really Want to freez this account [y/n] :"); char choice = sc.nextLine().charAt(0);
			System.out.println("\n---------------------------------------------------");
			switch(choice)
			{
				case 'y','Y' ->
				{
					int count = pstmt.executeUpdate();	
					int count1 = pstmt1.executeUpdate();
					if (count>0 && count1>0)
					{
						System.out.println("Account Freeze");
					}
					else
					{
						System.out.println("Account Freezing Failed /n Try Again");
					}
				}
				case 'n','N' ->
				{
					System.out.println("Account can't Freeze");
					
				}
				default ->System.out.println("Invalid Command");
			}
			System.out.println("---------------------------------------------------");
			
		} 
		catch (Exception e) 
		{
			e.printStackTrace();
		}
		a.Dashboard();
	}
	
	public void unfreeze()
	{
		try 
		{
			PreparedStatement pstmt=con.prepareStatement("update BMSCUSTOMERREGISTRATION set STATUS = ? where ACCOUNT_NO = ?");
			PreparedStatement pstmt1=con.prepareStatement("update BMSCUSTOMERLOGIN set STATUS = ? where ACCOUNT_NO = ?");
			System.out.print("Enter Account Number TO Unfreeze Account :"); String accNo = sc.nextLine();
			pstmt.setString(1, "unfreeze");
			pstmt.setString(2, accNo);
			pstmt1.setString(1, "unfreeze");
			pstmt1.setString(2, accNo);
			System.out.print("Really Want to Unfreez this account [y/n] :"); char choice = sc.nextLine().charAt(0);
			System.out.println("\n---------------------------------------------------");
			switch(choice)
			{
				case 'y','Y' ->
				{
					int count = pstmt.executeUpdate();		
					int count1 = pstmt1.executeUpdate();
					if (count>0 && count1>0)
					{
						System.out.println("Account Unfreeze");
					}
					else
					{
						System.out.println("Account unfreezing Failed /n Try Again");
					}
				}
				case 'n','N' ->
				{
					System.out.println("Account can't Unfreeze");
					
				}
				default ->System.out.println("Invalid Command");
			}
			System.out.println("---------------------------------------------------");
			
		} 
		catch (Exception e) 
		{
			e.printStackTrace();
		}
		a.Dashboard();
	}
	
	
	public void viewAllTransaction()
	{
		try 
		{
			PreparedStatement pstmt = con.prepareStatement("select * from bmstxnhistory");
			ResultSet rs = pstmt.executeQuery();
			System.out.println("--------------------------------------\n");
			while(rs.next())
			{
				System.out.println("|TXN_ID : " + rs.getString(1) +" | Account-No : " + rs.getString(2) +" | TXN_TYPE : " + rs.getString(3) +" | AMOUNT : "+rs.getInt(4)+" | TARGET_ACC : " + rs.getString(5) +" | TXN_DATE: " + rs.getDate(6) );
			}
			System.out.println("\n--------------------------------------\n");
		} 
		catch (SQLException e) 
		{
			e.printStackTrace();
		}
		a.Dashboard();
	}
	
	public void searchTransaction()
	{
		try 
		{
			PreparedStatement pstmt = con.prepareStatement("select * from bmstxnhistory where ACCOUNT_NO=?");
			System.out.print("Enter Account NO :"); 
			String accno = sc.nextLine();
			pstmt.setString(1, accno);
			ResultSet rs = pstmt.executeQuery();
			int count =0;
			System.out.println("\n--------------------------------------");
			System.out.println("Account ["+accno+"] Transation Details!!\n");
			while(rs.next())
			{
				System.out.println("|TXN_ID : " + rs.getString(1) +" | Account-No : " + rs.getString(2) +" | TXN_TYPE : " + rs.getString(3) +" | AMOUNT : "+rs.getInt(4)+" | TARGET_ACC : " + rs.getString(5) +" | TXN_DATE: " + rs.getDate(6) );
				count +=1;
			}
			System.out.println("--------------------------------------");
			System.out.println("Total Transaction ->"+count);
			System.out.println("--------------------------------------\n");
		}
		catch (Exception e) 
		{
			e.printStackTrace();
		}
		a.Dashboard();
	}
	
	
	public void closeAccount()
	{
		try 
		{
			CallableStatement cstmt = con.prepareCall("{call bmsdelete(?)}");
			
			System.out.print("Enter Account Number :");
			String accno = sc.nextLine();
			cstmt.setString(1, accno);
			System.err.println("(NOTE : All Data Are Delete Permenantly From Database)");
			System.err.print(" DO YOU WANTS TO DELETE [Y,N] :");
			char choice = sc.nextLine().charAt(0);
			System.out.println("--------------------------------------");
			switch(choice)
			{
				case 'y','Y' ->
				{
					cstmt.execute();
					System.out.println("User Sucessfully Remove");
				}
				case 'n','N' ->	System.out.println("User Not Remove ");
				
				default ->System.out.println("Invalid Option");
			}
			System.out.println("--------------------------------------\n");
			
		}
		catch (Exception e) 
		{
			e.printStackTrace();
		}
		a.Dashboard();
	}
	
	public void summury()
	{
		try 
		{
			PreparedStatement pstmt = con.prepareStatement("select * from bmstxnhistory");
			ResultSet rs = pstmt.executeQuery();
			int count =0;
			int total=0;
			while(rs.next())
			{
				total+=rs.getInt(4);
				count+=1;
			}
			System.out.println("--------------------------------------");
			System.out.println("Count of  transactions is "+count);
			System.out.println("Total ammount transaction in bank is "+total+"/-");
			System.out.println("--------------------------------------");
		} catch (Exception e) 
		{
			e.printStackTrace();
		}
		a.Dashboard();
	}
}

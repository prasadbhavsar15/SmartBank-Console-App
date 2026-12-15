package banki_Management_System;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Savepoint;
import java.util.Scanner;


public class Customer_Login_Operations 
{
	Scanner sc = new Scanner(System.in);
	Customer_Login c = new Customer_Login();
	ConnectioDB cdb = new ConnectioDB();
	Connection con = cdb.getcon();
	
	public void depositeMoney(String accno)
	{
		try 
		{
			con.setAutoCommit(false);
			
			PreparedStatement pstmt1 = con.prepareStatement("update BMSCUSTOMERLOGIN set CREDIT = CREDIT+? where ACCOUNT_NO =?");
			PreparedStatement pstmt2 = con.prepareStatement("insert into BMSTXNHISTORY values ('TXN'||TXN_ID.NEXTVAL,?,?,?,?, SYSDATE)");
			
			System.out.print("Enter amount to deposite (Amount must be 0 < amt <= 10000) :");
			int amt =0;
			try
			{
				 amt = Integer.parseInt(sc.nextLine());
			}
			catch(NumberFormatException e)
			{
				System.out.println("Enter Numeric Amount!!!!");
				depositeMoney(accno);
			}
			if (amt > 0 && amt <=10000)
			{
				pstmt1.setInt(1, amt);
				pstmt1.setString(2, accno);
				
				pstmt2.setString(1, accno);
				pstmt2.setString(2, "Deposite");
				pstmt2.setInt(3, amt);
				pstmt2.setString(4, "NULL");
				Savepoint savepoint = con.setSavepoint();
				int count1 = pstmt1.executeUpdate();
				int count2 = pstmt2.executeUpdate();
				
				
				if (count1>0 && count2>0)
				{
					System.out.println(accno+" Dear User Your "+amt+" Deposited Sucesfull..");
					con.commit();
				}
				else
				{
					System.out.println(accno+" Dear User Your "+amt+" Not Deposite..");
					con.rollback(savepoint);
				}
				
			}
			else
			{
				System.out.println("Amount Not Valid Please Perform Again");
				depositeMoney(accno);
			}
			
		}
		catch (SQLException e) 
		{
			e.printStackTrace();
		}		
		c.aDashboard(accno);
	}
	
	
	public void withdrawMoney(String acc)
	{
		try 
		{
			con.setAutoCommit(false);
			PreparedStatement pstmt1 = con.prepareStatement("update BMSCUSTOMERLOGIN set CREDIT = CREDIT-? , DEBIT = DEBIT+? where ACCOUNT_NO =?");
			PreparedStatement pstmt2 = con.prepareStatement("insert into BMSTXNHISTORY values ('TXN'||TXN_ID.NEXTVAL,?,?,?,?, SYSDATE)");
			PreparedStatement pstmt3 = con.prepareStatement("select * from bmscustomerlogin where ACCOUNT_NO =?");
			
			System.out.println("Enter Withdrawal Amount :");
			int amt = 0;
			try
			{
				amt = Integer.parseInt(sc.nextLine());
			}
			catch(NumberFormatException e)
			{
				System.out.println("Enter Numeric Value!!");
				withdrawMoney(acc);
			}
			
			pstmt3.setString(1, acc);
			ResultSet rs = pstmt3.executeQuery();
			int total= 0;
			if(rs.next())
			{
				total=rs.getInt(4);
			}
			
			if(amt >= 1 && amt <= 10000)
			{
				if(amt<=total)
				{
					pstmt1.setInt(1, amt);
					pstmt1.setInt(2, amt);
					pstmt1.setString(3, acc);
					
					pstmt2.setString(1, acc);
					pstmt2.setString(2, "Withdraw");
					pstmt2.setInt(3, amt);
					pstmt2.setString(4, "NULL");
					int count1 = pstmt1.executeUpdate();
					int count2 = pstmt2.executeUpdate();
					Savepoint savepoint = con.setSavepoint();
					if(count1>0 && count2>0)
					{
						System.out.println(acc+" Dear User Your "+amt+" Withdrawal Sucessfull..");
						con.commit();
					}
					else 
					{
						System.out.println(acc+" Dear User Your "+amt+" Not Withdrawal.. Please try again");
						con.rollback(savepoint);
						withdrawMoney(acc);	
					}
				}
				else
				{
					System.out.println("Insufficient Balance");
					withdrawMoney(acc);
				}
			}
			else
			{
				System.out.println("withdrawal Amount between 1 to 10,000/- ");
				withdrawMoney(acc);
			}
		}
		catch (SQLException e) 
		{
			e.printStackTrace();
		}
		c.aDashboard(acc);
	}
	
	
	public void transferMoney(String accno , int balance)
	{
		try 
		{
			con.setAutoCommit(false);
			
			PreparedStatement pstmt1 = con.prepareStatement("SELECT * FROM BMSCUSTOMERLOGIN WHERE ACCOUNT_NO =?");
			PreparedStatement pstmt2 = con.prepareStatement("UPDATE BMSCUSTOMERLOGIN SET CREDIT = CREDIT-? , DEBIT = DEBIT+? where ACCOUNT_NO =?");
			PreparedStatement pstmt3 = con.prepareStatement("UPDATE BMSCUSTOMERLOGIN SET CREDIT = CREDIT+? WHERE ACCOUNT_NO =?");
			PreparedStatement pstmt4 = con.prepareStatement("insert into BMSTXNHISTORY values ('TXN'||TXN_ID.NEXTVAL,?,?,?,?, SYSDATE)");
			
			System.out.println("Enter Receiver Account Number :");
			String racc = sc.nextLine();
			pstmt1.setString(1, racc);
			ResultSet rs = pstmt1.executeQuery();
			if ( rs.next())
			{
				System.out.println("User Verified");
			}
			else
			{
				System.out.println("User Not Verified");
				transferMoney(accno, balance);
				return;
			}
			System.out.print("Enter Amount (Maximum transaction limit 10,000) :");
			int amt =0;
			try 
			{
				amt = Integer.parseInt(sc.nextLine());
			} 
			catch (NumberFormatException e) 
			{
				System.out.println("Enter Numeric Values");
				c.aDashboard(accno);
				return;
			}
			
			if ( amt >= 1 && amt <= 10000)
			{
				if (amt <= balance )
				{
					pstmt2.setInt(1, amt);
					pstmt2.setInt(2, amt);
					pstmt2.setString(3, accno);
					
					pstmt3.setInt(1, amt);
					pstmt3.setString(2, racc);
					
					pstmt4.setString(1, accno);
					pstmt4.setString(2, "Transfer");
					pstmt4.setInt(3, amt);
					pstmt4.setString(4, racc);
					
					Savepoint savepoint = con.setSavepoint();
					
					int count2 = pstmt2.executeUpdate();
					int count3 = pstmt3.executeUpdate();
					int count4 = pstmt4.executeUpdate();
					
					if(count2>0 && count3>0 && count4>0)
					{
						System.out.println(accno+" To "+racc+" Amount "+amt+" Transfer Sucessfully!!");
						con.commit();
					}
					else
					{
						System.out.println(accno+" To "+racc+" Amount "+amt+" Not Transfer!! \nPlease Try Again");
						con.rollback(savepoint);
					}
					
				}
				else
				{
					System.out.println("Insufficient Balance");
					return;
				}
			}
			else
			{
				System.out.println("Please Enter Amount between 1 to 10,000");
				transferMoney(accno, balance);
				return;
			}
		}
		catch (Exception e) 
		{
			e.printStackTrace();
		}

	}
	
	
	public void miniStatement(String accno)
	{
		boolean flag = false;
		try 
		{
			PreparedStatement pstmt = con.prepareStatement("SELECT * FROM BMSTXNHISTORY WHERE ACCOUNT_NO = ? ORDER BY TXN_DATE DESC, TO_NUMBER(SUBSTR(TXN_ID, 4)) DESC FETCH FIRST 10 ROWS ONLY");
			
			pstmt.setString(1, accno);
			ResultSet rs = pstmt.executeQuery();
			while (rs.next())
			{
				System.out.println("| TXN_ID :"+rs.getString(1)+" | ACCOUNT_NO :"+rs.getString(2)+" | TXN_TYPE :"+rs.getString(3)+" | AMOUNT :"+rs.getInt(4)+" | TARGET_ACC :"+rs.getString(5)+" | TXN_DATE :"+rs.getDate(6));
				flag = true;
			}
			
			if (flag==false)
			{
				System.out.println("No Transaction Available!!");
			}
		}
		catch (Exception e) 
		{
			e.printStackTrace();
		}
		c.aDashboard(accno);
	}
	
	public void updateInfo(String accno)
	{
		try 
		{
			con.setAutoCommit(false);
			System.out.println("NOTE : User can only update their PH-Number and Email !!!");
			PreparedStatement pstmt1 = con.prepareStatement("update bmscustomerregistration set PH_NO = ? where ACCOUNT_NO=?");
			PreparedStatement pstmt2 = con.prepareStatement("update bmscustomerregistration set EMAIL = ? where ACCOUNT_NO=?");
			System.out.println("1. Change Phone Number      2. Change Email Address");
			int choice =Integer.parseInt(sc.nextLine());
			switch(choice)
			{
				case 1 ->
				{
					String phone = null;
					while (true)
					{
						System.out.print("Enter New Phone Number :");
						 phone = sc.nextLine().trim();
						if (phone.matches("\\d{10}"))
						{
							break;
						}
						System.out.println("Enter valid Number please...");
					}
					pstmt1.setString(1, phone);
					pstmt1.setString(2, accno);
					int count = pstmt1.executeUpdate();
					if (count >0)
					{
						System.out.println("Your Contact +91 "+phone+" is Updated ");
						con.commit();
					}
					else
					{
						System.out.println("Your Contact Updation Failed");
						con.rollback();
					}
					
				}
				case 2 ->
				{
					System.out.println("Enter new Email :");
					String email = sc.nextLine();
					pstmt2.setString(1, email);
					pstmt2.setString(2, accno);
					int count = pstmt2.executeUpdate();
					if (count >0)
					{
						System.out.println("Your Contact "+email+" is Updated ");
						con.commit();
					}
					else
					{
						System.out.println("Your Contact Updation Failed");
						con.rollback();
					}
					
				}
			}
		} 
		catch (Exception e) 
		{
			e.printStackTrace();
		}
		c.aDashboard(accno);
	}
	
	public void closeAcc(String accno)
	{
		 
		try
		{
			con.setAutoCommit(false);
			PreparedStatement pstmt1 = con.prepareStatement("delete from bmscustomerregistration where ACCOUNT_NO=?");
			PreparedStatement pstmt2 = con.prepareStatement("delete from bmscustomerlogin where ACCOUNT_NO =?");
			

			System.err.println("(NOTE : All Data Are Delete Permenantly From Database)\nCollect Your Amount from Bank Withing 5 Working Days");
			System.err.print("\nDO YOU WANTS TO DELETE [Y,N] :");
			char choice = sc.nextLine().charAt(0);
			System.out.println("--------------------------------------");
			switch(choice)
			{
				case 'y','Y' ->
				{
					pstmt1.setString(1, accno);
					pstmt2.setString(1, accno);
					pstmt1.executeUpdate();
					pstmt2.executeUpdate();
					System.out.println("Account Close");
					System.out.println("Feel Free to Contact Bank if any query");
					con.commit();
				}
				case 'n','N' ->	System.out.println("Account not Closed ");
				
				default ->System.out.println("Invalid Option");
			}
			System.out.println("--------------------------------------\n");
			
		}
		catch (Exception e) 
		{
			e.printStackTrace();
		}
		System.exit(0);
		
	}
		

}

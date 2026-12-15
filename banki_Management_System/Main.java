package banki_Management_System;

public class Main 
{
	public static void main(String[] args) 
	{
//		ConnectioDB con = new ConnectioDB();
//		con.getcon();
		
		System.out.println("| Welcome to Consol Banking System | ");
		
		while(true)
		{
			System.out.println("\n1. Customer Registration		2. Customer Login \n3. Admin Login			4. Exit\n");
			System.out.println("----------------------------------------");
			System.out.print("Enter Your Choice :");
			try
			{
				int choice = Integer.parseInt(IO.readln()); 
				switch(choice)
				{
				case 1 ->
				{
					System.out.println("Customer Registration");	
					Cutomer_Registration c = new Cutomer_Registration();
					c.registerCustomer();
				}
				case 2 ->
				{
					System.out.println("Customer Login");		
					Customer_Login c = new Customer_Login();
					c.cutomerLogin();
				}
				case 3 ->
				{
					Admin_Login a = new Admin_Login();
					a.login();
				}
				case 4 ->
				{
					System.out.println("System Exiting\nThank You");
					System.exit(0);
				}
				default ->System.out.println("Enter valid choice");
				}
			}
			catch(NumberFormatException n)
			{
				System.err.println("Please Enter Number");
			}
		}
		
	}

}

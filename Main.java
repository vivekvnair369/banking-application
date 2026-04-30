package banking;

import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Scanner;

public class Main {

	public static void main(String[] args) 
	{
		Connection con = null;
		
		try {

			Class.forName("org.sqlite.JDBC");
			con=DriverManager.getConnection("jdbc:sqlite:C:\\Users\\vivek\\sqlite\\bank.db");

			Scanner s=new Scanner(System.in);
			database db=new database();
		while(true)
		{
			System.out.println(" 1.open new account \n 2.View account \n 3.update account \n 4.Close account \n 5.exit");
			System.out.print("enter the choice:");
			int choice=s.nextInt();
			
			
			if(choice==1)
			{
				System.out.println("Customer_id: ");
				int customer_id =s.nextInt();
				System.out.println("name: ");
				String name =s.next();
				System.out.println("address: ");
				String address =s.next();
				System.out.println("city: ");
				String city =s.next();
				System.out.println("Pincode: ");
				int pincode =s.nextInt();
				System.out.println("phoneno: ");
				long phoneno =s.nextLong();
				System.out.println("Initial_deposit: ");
				float initial_deposit =s.nextFloat();
			
				db.insert(con,customer_id,name,address,city,pincode,phoneno,initial_deposit);
			}
			if(choice==2)
			{
				db.view(con);
			}
			
			if(choice==3)
			{
				System.out.println("Enter the Customer_id to update: ");
				int customer_id =s.nextInt();
				
				System.out.println("enter the new city: ");
				String city =s.next();
				System.out.println("enter the new Pincode: ");
				int pincode =s.nextInt();
				System.out.println("enter the new Initial_deposit: ");
				float initial_deposit =s.nextFloat();

				db.update(con,customer_id,city,pincode,initial_deposit);
		}
			
			if(choice==4)
			{
				System.out.println("Enter the Customer_id to close the account: ");
				int customer_id =s.nextInt();
			
				db.delete(con,customer_id);
		}
			if(choice==5)
			{
				System.out.println("All Done");
				break;
			}
}
		s.close();
		con.close();
}catch(Exception e)
		{
	System.out.println(e);
		}
	}
}

		

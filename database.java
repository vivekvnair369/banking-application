package banking;

import java.sql.SQLException;
import java.sql.Connection;
import java.sql.Statement;
import java.sql.PreparedStatement;
import java.sql.ResultSet;


public class database 
{
	public void insert(Connection con,int customer_id,String name,String address,String city,int pincode,long phoneno,float initial_deposit)
	{
		try {
			String query="Insert into bank values (?,?,?,?,?,?,?)";
			PreparedStatement ps=con.prepareStatement(query);
			        ps.setInt(1, customer_id);
			        ps.setString(2,name);
			        ps.setString(3, address);
			        ps.setString(4,city);
			        ps.setInt(5, pincode);
			        ps.setLong(6, phoneno);
			        ps.setFloat(7, initial_deposit);
			ps.executeUpdate();
			System.out.println("New Account opened successfully");
			
		}catch (Exception e)
		{
			System.out.println(e);
		}
		
	}
	
	public void view(Connection con) 
	{
		try
		{
			String query="select*from bank";
			Statement Stmt=con.createStatement();
			ResultSet rs=Stmt.executeQuery(query);
			
			while(rs.next())
			{
				int customer_id=rs.getInt("customer_id");
				String name=rs.getString("name");
				String address=rs.getString("address");
				String city=rs.getString("city");
				int pincode=rs.getInt("pincode");
				long phoneno=rs.getLong("phoneno");
				float initial_deposit=rs.getFloat("initial_deposit");
				
				System.out.println("customer_id "+customer_id);
				System.out.println("name "+name);
				System.out.println("address "+address);
				System.out.println("city "+city);
				System.out.println("pincode "+pincode);
				System.out.println("phoneno "+phoneno);
				System.out.println("initial_deposit "+initial_deposit);
			}

		}catch(Exception e)
		{
			System.out.println(e);
		}
	}

	public void update(Connection con,int customer_id,String city,int pincode,float initial_deposit)
	{
		try
		{
			String query="Update bank set city=?,pincode=?,initial_deposit=? where customer_id=?";
			PreparedStatement ps=con.prepareStatement(query);
			
			
	        ps.setString(1,city);
	        ps.setInt(2, pincode);
	        ps.setFloat(3, initial_deposit);
	        ps.setInt(4, customer_id);
	        
	        int row=ps.executeUpdate();
	
	        if(row>0)
	        {
	        	System.out.println("Account updated successfully");
	        }
	        else
	        {
	        	System.out.println("No account in that customer_id");
	        }

	}catch(Exception e)
		{
		System.out.println(e);
		}
	}
	public void delete(Connection con,int customer_id)
	{
		try
		{
			String query="Delete from bank where customer_id=?";
			PreparedStatement ps=con.prepareStatement(query);
			
			ps.setInt(1,customer_id);
			
			int row=ps.executeUpdate();
			if(row>0)
			{
				System.out.println("The account closed successfully");
			}
			else
			{
				System.out.println("No account found in that customer_id");
			}
			
		}catch(Exception e)
		{
			System.out.println(e);
		}
	}	
}

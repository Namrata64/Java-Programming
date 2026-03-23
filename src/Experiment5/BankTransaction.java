package Experiment5;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
public class BankTransaction {
	   public static void main(String[] args) {
		   Connection con = null;
		          try {
		              Class.forName("com.mysql.cj.jdbc.Driver");
		              con = DriverManager.getConnection(
		                      "jdbc:mysql://localhost:3306/ accountsdb",
		                      "root",
		                      "root"
		              );
		              con.setAutoCommit(false);
		              int sender = 101;
		              int receiver = 102;
		              double amount = 2000;

		              PreparedStatement ps1 = con.prepareStatement(
		                 "UPDATE accounts SET balance = balance - ? WHERE account_no = ?"
		              );
		              ps1.setDouble(1, amount);
		              ps1.setInt(2, sender);
		              ps1.executeUpdate();
		              PreparedStatement ps2 = con.prepareStatement(
		                "UPDATE accounts SET balance = balance + ? WHERE account_no = ?"
		              );
		              ps2.setDouble(1, amount);
		              ps2.setInt(2, receiver);
		              ps2.executeUpdate();
		              con.commit();
		              System.out.println("Fund Transfer Successful");
		          }
		 catch (Exception e) {
		              try {
		            	  if (con != null) {
		            		  con.rollback();
		                      System.out.println("Transaction Failed. Rolled Back.");
		                  }
		              }
		              catch (SQLException ex) {
		            	  ex.printStackTrace();
		              }
		              e.printStackTrace();
		              }
		          finally {
		        	  try {
		        		  if (con != null) {
							con.close();
						  }
		              }
		 catch (Exception e) {
		                  e.printStackTrace();
		              }
		          }
		      }
		  }



package Experiment4;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
public class Product {
	   public static void main(String[] args) {
		   try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/productdb",
                    "root",
                    "root"
                    );
            Statement stmt = con.createStatement(); 
            String query = "SELECT * FROM Product";
    ResultSet rs = stmt.executeQuery(query);
    System.out.println("Product Details:");
    while (rs.next()) {
       int id = rs.getInt("product_id");
            String name = rs.getString("product_name");
            double price = rs.getDouble("price");
            int qty = rs.getInt("quantity");
                System.out.println(id + " | " + name + " | " + price + " | " + qty);
        }
    rs.close();
    stmt.close();
    con.close();
    }
		   catch (Exception e) {

            e.printStackTrace();
        }
    }
}






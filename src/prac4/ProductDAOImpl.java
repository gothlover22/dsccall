package prac4;

import java.rmi.server.UnicastRemoteObject;
import java.sql.*;
import java.util.*;

public class ProductDAOImpl extends UnicastRemoteObject implements ProductDAO {
    public ProductDAOImpl() throws java.rmi.RemoteException {}

    @Override
    public List<Product> getProducts() throws java.rmi.RemoteException {
        List<Product> list = new ArrayList<>();
        try {
			Class.forName("com.mysql.cj.jdbc.Driver");
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
        try (Connection conn = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/dsccp4", "root", "root")) {
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM product");
            while (rs.next()) {
                Product p = new Product(rs.getInt("product_id"),
                                        rs.getString("product_name"),
                                        rs.getDouble("product_price"));
                list.add(p);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
}

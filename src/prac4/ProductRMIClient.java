package prac4;

import java.rmi.Naming;
import java.util.List;

public class ProductRMIClient {
    public static void main(String[] args) {
        try {
            ProductDAO dao = (ProductDAO) Naming.lookup("rmi://localhost:3000/ProductDAO");
            List<Product> products = dao.getProducts();

            System.out.println("Products Available:");
            for (Product p : products) {
                System.out.println(p.getId() + " " + p.getName() + " - Rs." + p.getPrice());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}
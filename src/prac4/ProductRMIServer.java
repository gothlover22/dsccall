package prac4;

import java.rmi.Naming;
import java.rmi.registry.LocateRegistry;
public class ProductRMIServer {
	
	public static void main(String[] args) {
        try {
            LocateRegistry.createRegistry(3000);
            ProductDAO dao = new ProductDAOImpl();
            Naming.rebind("rmi://localhost:3000/ProductDAO", dao);
            System.out.println("Product RMI Server is running...");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
	

}
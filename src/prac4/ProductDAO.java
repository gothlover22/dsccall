package prac4;

import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.List;

public interface ProductDAO extends Remote {
    List<Product> getProducts() throws RemoteException;
}


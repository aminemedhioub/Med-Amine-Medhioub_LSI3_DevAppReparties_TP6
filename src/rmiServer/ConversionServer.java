package rmiServer;

import rmiService.ConversionImpl;
import java.rmi.Naming;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class ConversionServer {
    public static void main(String[] args) {
        try {
            Registry registry = LocateRegistry.createRegistry(1099);
            System.out.println("RMI Registry démarré sur le port 1099.");

            ConversionImpl service = new ConversionImpl();

            Naming.rebind("convert", service);

            System.out.println("Le service 'convert' est publié et prêt.");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

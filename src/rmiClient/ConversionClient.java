package rmiClient;

import rmiService.IConversion;
import java.rmi.Naming;

public class ConversionClient {
    public static void main(String[] args) {
        try {
            // Chercher l'objet distant dans le registre RMI
            IConversion conversion = (IConversion) Naming.lookup("rmi://localhost:1099/convert");

            // Appel de la méthode distante
            double montantEUR = 500;
            double montantTND = conversion.convertirMontant(montantEUR);

            System.out.println(montantEUR + " EUR = " + montantTND + " TND");

        } catch (Exception e) {
            System.out.println("Erreur lors de la connexion au serveur RMI :");
            e.printStackTrace();
        }
    }
}

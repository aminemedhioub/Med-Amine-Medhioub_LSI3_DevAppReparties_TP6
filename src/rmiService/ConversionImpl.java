package rmiService;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

public class ConversionImpl extends UnicastRemoteObject implements IConversion {

    private static final double TAUX_EUR_TO_TND = 3.2;

    public ConversionImpl() throws RemoteException {
        super();
    }

    @Override
    public double convertirMontant(double mt) throws RemoteException {
        double resultat = mt * TAUX_EUR_TO_TND;
        resultat = Math.round(resultat * 100.0) / 100.0;
        System.out.println("Serveur: Conversion demandée pour " + mt + " EUR -> " + resultat + " TND");
        return resultat;
    }
}

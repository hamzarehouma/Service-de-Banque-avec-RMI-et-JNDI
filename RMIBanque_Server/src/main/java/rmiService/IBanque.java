package rmiService;

import metier.Compte;
import java.rmi.Remote;
import java.rmi.RemoteException;

public interface IBanque extends Remote {
    // Création d'un compte (retourne un message)
    String creerCompte(Compte c) throws RemoteException;

    // Récupère l'info d'un compte par code
    String getInfoCompte(int code) throws RemoteException;
}

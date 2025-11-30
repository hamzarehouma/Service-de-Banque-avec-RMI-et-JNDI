package rmiService;

import metier.Compte;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class BanqueImpl extends UnicastRemoteObject implements IBanque {
    private static final long serialVersionUID = 1L;
    private final Map<Integer, Compte> comptes;

    public BanqueImpl() throws RemoteException {
        super(); // exporte automatiquement l'objet RMI
        comptes = new ConcurrentHashMap<>();
    }

    @Override
    public String creerCompte(Compte c) throws RemoteException {
        if (c == null) return "Compte null.";
        int code = c.getCode();
        if (comptes.containsKey(code)) {
            return "Erreur : le code " + code + " existe déjà.";
        }
        comptes.put(code, c);
        return "Compte créé avec succès : " + c.toString();
    }

    @Override
    public String getInfoCompte(int code) throws RemoteException {
        Compte c = comptes.get(code);
        if (c == null) return "Compte introuvable pour le code " + code;
        return c.toString();
    }
}

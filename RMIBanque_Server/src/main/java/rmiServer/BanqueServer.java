package rmiServer;

import rmiService.BanqueImpl;
import rmiService.IBanque;

import javax.naming.Context;
import javax.naming.InitialContext;
import javax.naming.NamingException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.util.Hashtable;

public class BanqueServer {
    public static void main(String[] args) {
        try {
            // 1) Démarrer le registre RMI local (si non déjà lancé)
            try {
                Registry reg = LocateRegistry.getRegistry(1099);
                reg.list(); // test connection
                System.out.println("Registre RMI déjà présent sur le port 1099.");
            } catch (Exception e) {
                LocateRegistry.createRegistry(1099);
                System.out.println("Registre RMI démarré sur le port 1099.");
            }

            // 2) Créer l'implémentation du service
            IBanque banque = new BanqueImpl();

            // 3) Configuration JNDI (optionnel ici car jndi.properties dans src)
            //    Mais on peut aussi injecter les props via Hashtable:
            Hashtable<String, String> env = new Hashtable<>();
            env.put(Context.INITIAL_CONTEXT_FACTORY, "com.sun.jndi.rmi.registry.RegistryContextFactory");
            env.put(Context.PROVIDER_URL, "rmi://localhost:1099");
            InitialContext ctx = new InitialContext(env);

            // 4) Faire le binding avec JNDI.
            //    Nom logique : "Banque" (lookup côté client avec ce nom)
            String jndiName = "Banque";
            // Utiliser rebind pour écraser si déjà existant
            ctx.rebind(jndiName, banque);

            System.out.println("Service IBanque enregistré via JNDI avec le nom : " + jndiName);
            System.out.println("Serveur RMI prêt.");
        } catch (NamingException ne) {
            ne.printStackTrace();
            System.err.println("Erreur JNDI : " + ne.getMessage());
        } catch (Exception ex) {
            ex.printStackTrace();
            System.err.println("Erreur serveur : " + ex.getMessage());
        }
    }
}

package rmiClient;

import metier.Compte;
import rmiService.IBanque;

import javax.naming.Context;
import javax.naming.InitialContext;
import java.util.Hashtable;

public class BanqueClient {
    public static void main(String[] args) {
        try {
            // 1) Configurer JNDI (option 1 : jndi.properties dans classpath du client)
            // Option explicit:
            Hashtable<String, String> env = new Hashtable<>();
            env.put(Context.INITIAL_CONTEXT_FACTORY, "com.sun.jndi.rmi.registry.RegistryContextFactory");
            env.put(Context.PROVIDER_URL, "rmi://localhost:1099");
            InitialContext ctx = new InitialContext(env);

            // 2) Lookup via JNDI
            String jndiName = "Banque";
            IBanque banque = (IBanque) ctx.lookup(jndiName);

            System.out.println("Objet distant IBanque obtenu via JNDI: " + banque);

            // 3) Tester les opérations distantes
            Compte c1 = new Compte(1001, 2500.0);
            String res1 = banque.creerCompte(c1);
            System.out.println("creerCompte => " + res1);

            String info = banque.getInfoCompte(1001);
            System.out.println("getInfoCompte(1001) => " + info);

            // Essayer un compte inexistant
            System.out.println("getInfoCompte(2000) => " + banque.getInfoCompte(2000));

        } catch (Exception e) {
            e.printStackTrace();
            System.err.println("Erreur client : " + e.getMessage());
        }
    }
}

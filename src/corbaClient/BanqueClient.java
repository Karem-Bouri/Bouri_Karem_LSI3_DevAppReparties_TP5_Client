package corbaClient;

import corbaBanque.*;
import javax.naming.Context;
import javax.naming.InitialContext;
import java.util.Hashtable;

public class BanqueClient {
    public static void main(String[] args) {

        try {
            // JNDI CORBA
            Hashtable<String, String> env = new Hashtable<>();
            env.put(Context.INITIAL_CONTEXT_FACTORY, "com.sun.jndi.cosnaming.CNCtxFactory");
            env.put(Context.PROVIDER_URL, "iiop://localhost:900");

            Context ctx = new InitialContext(env);

            System.out.println(">>> Lookup BanqueService...");
            Object obj = ctx.lookup("BanqueService");

            IBanqueRemote banque =
                    IBanqueRemoteHelper.narrow((org.omg.CORBA.Object) obj);

            System.out.println(">>> Connexion établie !");

            // Test
            banque.creerCompte(new Compte(1, 1500));
            banque.verser(1, 300);

            Compte c = banque.getCompte(1);
            System.out.println("Solde = " + c.solde);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}



package ma.entreprise.util;
import ma.entreprise.entities.Client;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class Test {
    public static void main(String[] args) {

        // Charge la config hibernate.cfg.xml
        SessionFactory sessionFactory = new Configuration().configure().buildSessionFactory();

        // Ouvre une session
        Session session = sessionFactory.openSession();

        // Commence une transaction
        session.beginTransaction();

        // Exemple : ajouter un bien
        Client c1 = new Client();
        c1.setNom("Malak");
        c1.setPrenom("el Mallouky");
        session.persist(c1);

        session.getTransaction().commit(); // valide
        session.close();
        sessionFactory.close();

        System.out.println("Bien ajouté !");
    }
}
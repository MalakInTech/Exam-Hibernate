package ma.entreprise.service;

import ma.entreprise.entities.Client;
import ma.entreprise.entities.Contrat;
import ma.entreprise.util.HibernateUtil;
import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.criterion.Restrictions;

import java.util.Date;
import java.util.List;

public class ContratService extends AbstractFacade<Contrat> {

    public ContratService(){
        super(Contrat.class);
    }

    // contrats par client
    public List<Contrat> contratsByClient(String cin) {
         Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        Criteria c = session.createCriteria(Contrat.class);
        c.createAlias("client", "cl");
        c.add(Restrictions.eq("cl.cin", cin));

        List<Contrat> list = c.list();

        tx.commit();
        return list;
    }

    public List<Contrat> contratsByAssurance(String type) {

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        Criteria c = session.createCriteria(Contrat.class);
        c.createAlias("assurance", "ass");
        c.add(Restrictions.eq("ass.type", type));

        List<Contrat> list = c.list();

        tx.commit();
        return list;
    }

    public List<Contrat> contratsActifs(Date date) {

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        Criteria c = session.createCriteria(Contrat.class);
        c.add(Restrictions.gt("dateFin", date));

        List<Contrat> list = c.list();

        tx.commit();
        return list;
    }
}

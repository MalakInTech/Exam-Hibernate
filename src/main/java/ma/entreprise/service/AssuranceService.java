package ma.entreprise.service;

import ma.entreprise.entities.Assurance;
import ma.entreprise.util.HibernateUtil;
import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.List;

public class AssuranceService extends AbstractFacade<Assurance> {

    public AssuranceService() {
        super(Assurance.class);
    }

    //Assurance par Type
    public List<Assurance> findByType(String type) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Query query = session.createQuery("FROM Assurance a WHERE a.type = :typ");
        query.setParameter("typ" , type);
        return query.list();
    }



}





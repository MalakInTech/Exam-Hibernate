package ma.entreprise.util;

import ma.entreprise.entities.Contrat;
import ma.entreprise.service.AssuranceService;
import ma.entreprise.service.ClientService;
import ma.entreprise.service.ContratService;

import java.util.Date;

public class TestContrat {
    public static void main(String[] args) {
        ContratService cs = new ContratService();
        AssuranceService as = new AssuranceService();
        ClientService cls = new ClientService();


        cs.create(new Contrat(new Date(), new Date(), Contrat.StatutContrat.ACTIF , as.findById(2), cls.findById(2) ));
        cs.create(new Contrat(new Date(), new Date(), Contrat.StatutContrat.SUSPENDU , as.findById(2), cls.findById(2) ));
        cs.create(new Contrat(new Date(), new Date(), Contrat.StatutContrat.RESILIE , as.findById(2), cls.findById(2) ));
        cs.create(new Contrat(new Date(), new Date(), Contrat.StatutContrat.RESILIE , as.findById(3), cls.findById(3) ));


        for(Contrat c : cs.contratsByClient("09967"))
            System.out.println(c.getClient() + ": " + c.getClient().getCin());

        for(Contrat c: cs.contratsByAssurance("Sante"))
            System.out.println(c.getAssurance()+" : "+c.getAssurance().getType());

        for (Contrat c : cs.contratsActifs(new Date()))
            System.out.println(c.getDateFin());
    }
}

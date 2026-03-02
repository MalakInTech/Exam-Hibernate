package ma.entreprise.util;

import ma.entreprise.entities.Assurance;
import ma.entreprise.service.AssuranceService;


public class TestAssurance {

    public static void main(String[] args) {
        AssuranceService as = new AssuranceService();

        as.create(new Assurance("Sante", 200.00, "santecouverture"));
        as.create(new Assurance("Medical", 400.00, "medicalcouverture"));
        for(Assurance a : as.findByType("Sante"))
            System.out.println(a.getCouverture());

    }
}

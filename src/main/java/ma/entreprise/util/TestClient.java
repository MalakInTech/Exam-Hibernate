package ma.entreprise.util;

import ma.entreprise.entities.Assurance;
import ma.entreprise.entities.Client;
import ma.entreprise.service.ClientService;
import ma.entreprise.service.ContratService;

public class TestClient {
    public static void main(String[] args) {
        ClientService cs = new ClientService();

        cs.create(new Client("09967", "Salma", "Rami", "salmarami@gmail.com", "06789595"));
        cs.create(new Client("09890", "marwa", "Rami", "marwarami@gmail.com", "067090095"));


    }
}


package ma.entreprise.service;

import ma.entreprise.entities.Assurance;
import ma.entreprise.entities.Client;

public class ClientService extends AbstractFacade<Client>{

    public ClientService(){
        super(Client.class);
    }
}

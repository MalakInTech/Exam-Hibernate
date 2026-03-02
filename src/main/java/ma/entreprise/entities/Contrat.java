package ma.entreprise.entities;


import javax.persistence.*;
import java.util.Date;

@Entity
public class Contrat {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Temporal(TemporalType.DATE)
    private Date dateDebut;

    @Temporal(TemporalType.DATE)
    private Date dateFin;

    @ManyToOne
    private Assurance assurance;

    @ManyToOne
    private Client client;


    public enum StatutContrat {
        ACTIF,
        SUSPENDU,
        RESILIE
    }

    private StatutContrat statut;

    public Contrat(){};

    public Contrat(Date dateDebut, Date dateFin,  StatutContrat statut, Assurance assurance, Client client){

        this.dateDebut = dateDebut;
        this.dateFin = dateFin;
        this.statut = statut;
        this.assurance = assurance;
        this.client = client;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public Date getDateDebut() {
        return dateDebut;
    }

    public void setDateDebut(Date dateDebut) {
        this.dateDebut = dateDebut;
    }

    public Date getDateFin() {
        return dateFin;
    }

    public void setDateFin(Date dateFin) {
        this.dateFin = dateFin;
    }

    public Assurance getAssurance() {
        return assurance;
    }

    public void setAssurance(Assurance assurance) {
        this.assurance = assurance;
    }

    public Client getClient() {
        return client;
    }

    public void setClient(Client client) {
        this.client = client;
    }

    public StatutContrat getStatut() {
        return statut;
    }

    public void setStatut(StatutContrat statut) {
        this.statut = statut;
    }
}

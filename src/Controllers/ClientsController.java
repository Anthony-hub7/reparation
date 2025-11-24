package Controllers;
import Models.Clients;

import java.util.List;


import Database.Database;

public class ClientsController {
    public Database db;

    public ClientsController (Database db){
        this.db=db;
    }

    public boolean ajouterClient(String nom, String prenom, String telephone, String adresse){
        try {
            Clients client = new Clients(db);
            client.setNom(nom);
            client.setPrenom(prenom);
            client.setTelephone(telephone);
            client.setAdresse(adresse);

            return client.insert();

        } catch (Exception e) {
            System.out.println("Erreur lors de l'ajout: " + e.getMessage());
            return false;
            // TODO: handle exception
        }
    }

    public boolean modifierClient(int id_client,String nom, String prenom, String telephone, String adresse){
        try {
             Clients client = new Clients(db);
            client.setId_client(id_client);
            client.setNom(nom);
            client.setPrenom(prenom);
            client.setTelephone(telephone);
            client.setAdresse(adresse);

            return client.update();

        } catch (Exception e) {
            System.out.println("Erreur lors de la modification : " + e.getMessage());
            // TODO: handle exception
            return false;
        }
    }

    public boolean supprimerClient(int id_client){
        try {
            Clients client = new Clients (db);
            client.setId_client(id_client);
            return client.delete();
        } catch (Exception e) {
            System.out.println("Erreur lors de la suppression : " +e.getMessage());
            return false;
            // TODO: handle exception
        }
    }

    public List<Clients> listeClient(){
        try {
            Clients client =  new Clients(db);
            return client.findAll();

        } catch (Exception e) {
            System.out.println("Erreur lors du listage" +e.getMessage());
            return null;
            
        }
    }
    public Clients chercherClient(){
        try {
            Clients client =  new Clients(db);
            return client.find();

        } catch (Exception e) {
            System.out.println("Erreur lors du listage" +e.getMessage());
            return null;
            
        }
    }
}

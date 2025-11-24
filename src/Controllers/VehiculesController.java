package Controllers;

import Models.Vehicules;
import Models.Clients;

import java.util.List;

import Database.Database;

public class VehiculesController {

    public Database db;

    public VehiculesController(Database db){
        this.db = db;
    }

    public boolean ajouterClientEtVehicule( String nom, String prenom, String telephone,String adresse,String immatriculation,String marque,String modele, String annee) {
        try {
            db.startTransaction();

            Clients client = new Clients(db);
            client.setNom(nom);
            client.setPrenom(prenom);
            client.setTelephone(telephone);
            client.setAdresse(adresse);

            if(!client.insert()){
                db.rollback();
                return false;
            }

            int id_client = db.lastId("clients", "id_client");

            Vehicules veh = new Vehicules(db);
            veh.setImmatriculation(immatriculation);
            veh.setMarque(marque);
            veh.setModele(modele);
            veh.setAnnee(annee);
            veh.setId_client(id_client);

            if(!veh.insert()){
                db.rollback();
                return false;
            }

            db.commit();
            return true;

        } catch (Exception e) {
            try { db.rollback(); } catch (Exception ignored){}
            System.out.println("Erreur : " + e.getMessage());
            return false;
        }
    }
    public List<Vehicules> listVehicules_reparation(){
        try {
            Vehicules vehicule = new Vehicules(db);
            return vehicule.listVehicule();
        } catch (Exception e) {
            System.out.println("Erreur recherche véhicule : " + e.getMessage());
            return null;
        }
    }

   public boolean modifierVehicule(int id_vehicule, String immatriculation, String marque, String modele, String annee, int id_client){
        try {
            Vehicules vehicule = new Vehicules(db);
            vehicule.setId_vehicule(id_vehicule);
            vehicule.setImmatriculation(immatriculation);
            vehicule.setMarque(marque);
            vehicule.setModele(modele);
            vehicule.setAnnee(annee);
            vehicule.setId_client(id_client);
            return vehicule.update();
        } catch (Exception e) {
            System.out.println("Erreur modification véhicule : " + e.getMessage());
            return false;
        }
    }

    public boolean supprimerClientEtVehicule(int id_client, int id_vehicule){
        try {
            db.startTransaction();

            Vehicules veh = new Vehicules(db);
            veh.setId_vehicule(id_vehicule);
            if(!veh.delete()){
                db.rollback();
                return false;
            }

            Clients client = new Clients(db);
            client.setId_client(id_client);
            if(!client.delete()){
                db.rollback();
                return false;
            }

            db.commit();
            return true;

        } catch (Exception e){
            try { 
                db.rollback(); 
            } catch (Exception ignored){

            }
            System.out.println("Erreur suppression : " + e.getMessage());
            return false;
        }
    }
    public boolean supprimerVehicule(int id_vehicule){
        try {
        Vehicules vehicule = new Vehicules(db);
        vehicule.setId_vehicule(id_vehicule);
        return vehicule.delete();

            
        } catch (Exception e) {
             System.out.println("Erreur suppression véhicule : " + e.getMessage());
            // TODO: handle exception
            return false;
        }
       
    }
   

    public List<Vehicules> listVehicule(){
        try {
            Vehicules vehicule = new Vehicules(db);
            return vehicule.findAll();
        } catch (Exception e) {
            System.out.println("Erreur lors du litage : " + e.getMessage());
            return null;
            // TODO: handle exception
        }
    }

    public Vehicules chercherVehicules(){
        try {
            Vehicules vehicule = new Vehicules(db);
            return vehicule.find();
        } catch (Exception e) {
            return null;
            // TODO: handle exception
        }
    }
}

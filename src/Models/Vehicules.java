package Models;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import Database.Database;

public class Vehicules{
    int id_vehicule;
    String immatriculation;
    String marque;
    String modele;
    String annee;
    int id_client;  
    Database db;
    Clients client;

    public Vehicules(Database db){
        this.db = db;
    }

    public Vehicules(){}

    public int getId_vehicule() {
        return id_vehicule;
    }

    public void setId_vehicule(int id_vehicule) {
        this.id_vehicule = id_vehicule;
    }

    public String getImmatriculation() {
        return immatriculation;
    }

    public void setImmatriculation(String immatriculation) {
        this.immatriculation = immatriculation;
    }

    public String getMarque() {
        return marque;
    }

    public void setMarque(String marque) {
        this.marque = marque;
    }

    public String getModele() {
        return modele;
    }

    public void setModele(String modele) {
        this.modele = modele;
    }

    public String getAnnee() {
        return annee;
    }

    public void setAnnee(String annee) {
        this.annee = annee;
    }

    public int getId_client() {
        return id_client;
    }

    public void setId_client(int id_client) {
        this.id_client = id_client;
    }

    public Database getDb() {
        return db;
    }

    public void setDb(Database db) {
        this.db = db;
    }
    public Clients getClient() {
        return client;
    }

    public void setClient(Clients client) {
        this.client = client;
    }


    
    public boolean insert() throws SQLException {
        String query = "INSERT INTO vehicules(imatriculation, marque, modele, annee, id_client) VALUES (?,?,?,?,?)";

        PreparedStatement state = this.db.prepare(query);
        state.setString(1, immatriculation);
        state.setString(2, marque);
        state.setString(3, modele);
        state.setString(4, annee);
        state.setInt(5, id_client);

        return this.db.execute(state);
    }

   
    public boolean update() throws SQLException {
        String query = "UPDATE vehicules SET imatriculation=?, marque=?, modele=?, annee=?, id_client=? WHERE id_vehicule=?";

        PreparedStatement state = this.db.prepare(query);
        state.setString(1, immatriculation);
        state.setString(2, marque);
        state.setString(3, modele);
        state.setString(4, annee);
        state.setInt(5, id_client);
        state.setInt(6, id_vehicule);

        return this.db.execute(state);
    }

    
    public boolean delete() throws SQLException {
        String query = "DELETE FROM vehicules WHERE id_vehicule = ?";

        PreparedStatement state = this.db.prepare(query);
        state.setInt(1, id_vehicule);

        return this.db.execute(state);
    }

    
    public List<Vehicules> findAll() throws SQLException {
        String query =
        "SELECT v.id_vehicule, v.imatriculation, v.marque, v.modele, v.annee, " +
        "c.id_client, c.nom, c.prenom, c.telephone, c.adresse " +
        "FROM vehicules v " +
        "JOIN clients c ON v.id_client = c.id_client";

    ResultSet res = this.db.query(query);

    List<Vehicules> list = new ArrayList<>();

    while (res.next()) {

        Vehicules v = new Vehicules();
        v.setId_vehicule(res.getInt("id_vehicule"));
        v.setImmatriculation(res.getString("imatriculation"));
        v.setMarque(res.getString("marque"));
        v.setModele(res.getString("modele"));
        v.setAnnee(res.getString("annee"));
        v.setId_client(res.getInt("id_client"));

        Clients c = new Clients();
        c.setId_client(res.getInt("id_client"));
        c.setNom(res.getString("nom"));
        c.setPrenom(res.getString("prenom"));
        c.setTelephone(res.getString("telephone"));
        c.setAdresse(res.getString("adresse"));

        v.setClient(c);

        list.add(v);
    }

    res.close();
    return list;
    }
    
   
    public Vehicules find() throws SQLException {
        String query =  "SELECT v.id_vehicule, v.imatriculation, v.marque, v.modele, v.annee, " +
        "c.id_client, c.nom, c.prenom, c.telephone, c.adresse " +
        "FROM vehicules v " +
        "JOIN clients c ON v.id_client = c.id_client WHERE v.id_vehicule =?" ;

        PreparedStatement state = this.db.prepare(query);
        state.setInt(1, id_vehicule);

        ResultSet res = state.executeQuery();

        Vehicules v = new Vehicules();

        while (res.next()) {
            v.setId_vehicule(res.getInt(1));
            v.setImmatriculation(res.getString(2));
            v.setMarque(res.getString(3));
            v.setModele(res.getString(4));
            v.setAnnee(res.getString(5));
            v.setId_client(res.getInt(6));

            Clients c = new Clients();
            c.setId_client(res.getInt("id_client"));
            c.setNom(res.getString("nom"));
            c.setPrenom(res.getString("prenom"));
            c.setTelephone(res.getString("telephone"));
            c.setAdresse(res.getString("adresse"));

        v.setClient(c);
        }
        res.close();
        return v;
    }
    
   public List<Vehicules> listVehicule() throws SQLException {
    String query = "SELECT * FROM vehicules";

    ResultSet res = this.db.query(query);

    List<Vehicules> vehicules = new ArrayList<>();

    while (res.next()){
        Vehicules vehicule = new Vehicules();

        vehicule.setId_vehicule(res.getInt(1));
        vehicule.setImmatriculation(res.getString(2));
        vehicule.setMarque(res.getString(3));
        vehicule.setModele(res.getString(4));
        vehicule.setAnnee(res.getString(5));
        vehicule.setId_client(res.getInt(6));

        vehicules.add(vehicule);
    }
    res.close();
    return vehicules;

   }
   @Override
public String toString() {
    return immatriculation;
}
}

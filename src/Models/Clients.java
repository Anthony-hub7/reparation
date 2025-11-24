package Models;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import Database.Database;

public class Clients {
    int id_client;
    String nom;
    String prenom;
    String telephone;
    String adresse;
    Database db;

public Clients(Database db){
    this.db = db;
}

public Clients(){}
public int getId_client() {
    return id_client;
}
public void setId_client(int id_client) {
    this.id_client = id_client;
}
public String getNom() {
    return nom;
}
public void setNom(String nom) {
    this.nom = nom;
}
public String getPrenom() {
    return prenom;
}
public void setPrenom(String prenom) {
    this.prenom = prenom;
}
public String getTelephone() {
    return telephone;
}
public void setTelephone(String telephone) {
    this.telephone = telephone;
}
public String getAdresse() {
    return adresse;
}
public void setAdresse(String adresse) {
    this.adresse = adresse;
}
public Database getDb() {
    return db;
}
public void setDb(Database db) {
    this.db = db;
}

public boolean insert () throws SQLException{
    String query = "INSERT INTO clients(nom, prenom, telephone, adresse) VALUES (?,?,?,?)";

    PreparedStatement state =this.db.prepare(query);
    state.setString(1, this.nom);
    state.setString(2,this.prenom);
    state.setString(3,this.telephone);
    state.setString(4,this.adresse);

    return this.db.execute(state);
}
public boolean update() throws SQLException{
    String query = "UPDATE clients SET nom =?, prenom =?, telephone =?, adresse =?   WHERE id_client =?";

    PreparedStatement state =this.db.prepare(query);
    state.setString(1, nom);
    state.setString(2, prenom);
    state.setString(3, telephone);
    state.setString(4, adresse);
    state.setInt(5, id_client);

    return this.db.execute(state);
}

public boolean delete() throws SQLException{
    String query = "DELETE FROM clients WHERE id_client = ?";

    PreparedStatement state = this.db.prepare(query);

    state.setInt(1, id_client);

    return this.db.execute(state);
}

 public List<Clients> findAll() throws SQLException{
    String query = "SELECT * FROM clients";

    ResultSet res = this.db.query(query);

    List<Clients> clients = new ArrayList<>();

    while (res.next()){
        Clients client = new Clients();

        client.setId_client(res.getInt(1));
        client.setNom(res.getString(2));
        client.setPrenom(res.getString(3));
        client.setTelephone(res.getString(4));
        client.setAdresse(res.getString(5));

        clients.add(client);
    }
    res.close();
    return clients;
 }

 public Clients find() throws SQLException{
    String query = "SELECT * FROM clients WHERE id_client = ?";

    PreparedStatement state = this.db.prepare(query);

    state.setInt(1, id_client);

    ResultSet res = state.executeQuery();

    Clients client = new Clients();

    while (res.next()) {
       client.setId_client(res.getInt(1));
        client.setNom(res.getString(2));
        client.setPrenom(res.getString(3));
        client.setTelephone(res.getString(4));
        client.setAdresse(res.getString(5));
    }
    res.close();
    return client;
 }

 @Override
public String toString() {
    return nom + " " + prenom;
}


}

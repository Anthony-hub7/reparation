package Models;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import com.mysql.cj.xdevapi.Client;

import Database.Database;

public class Reparation {
    public int id_reparation;
    public int id_vehicule;
    public String description;
    public LocalDate date_entree;
    public LocalDate date_sortie;
    public double cout_estime;
    public String statut;
    public Database db;
    public Vehicules vehicule;

    public Reparation(Database db) {
        this.db = db;
    }

    public Reparation() {}

    
    public int getId_reparation() { return id_reparation; }
    public void setId_reparation(int id_reparation) { this.id_reparation = id_reparation; }

    public int getId_vehicule() { return id_vehicule; }
    public void setId_vehicule(int id_vehicule) { this.id_vehicule = id_vehicule; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public LocalDate getDate_entree() { return date_entree; }
    public void setDate_entree(LocalDate date_entree) { this.date_entree = date_entree; }

    public LocalDate getDate_sortie() { return date_sortie; }
    public void setDate_sortie(LocalDate date_sortie) { this.date_sortie = date_sortie; }

    public double getCout_estime() { return cout_estime; }
    public void setCout_estime(double cout_estime) { this.cout_estime = cout_estime; }

    public String getStatut() { return statut; }
    public void setStatut(String statut) { this.statut = statut; }

    public Database getDb() { return db; }
    public void setDb(Database db) { this.db = db; }

    public Vehicules getVehicule() { return vehicule; }
    public void setVehicule(Vehicules vehicule) { this.vehicule = vehicule; }

    public boolean insert() throws SQLException {
        String query = "INSERT INTO reparation(id_vehicule, description, date_entree, date_sortie, cout_estime, statut) VALUES (?,?,?,?,?,?)";
        PreparedStatement state = db.prepare(query);
        state.setInt(1, id_vehicule);
        state.setString(2, description);
        state.setObject(3, date_entree);
        state.setObject(4, date_sortie);
        state.setDouble(5, cout_estime);
        state.setString(6, statut);

        return state.executeUpdate() > 0;
    }

    public boolean update() throws SQLException {
        String query = "UPDATE reparation SET id_vehicule=?, description=?, date_entree=?, date_sortie=?, cout_estime=?, statut=? WHERE id_reparation=?";
        PreparedStatement state = db.prepare(query);
        state.setInt(1, id_vehicule);
        state.setString(2, description);
        state.setObject(3, date_entree);
        state.setObject(4, date_sortie);
        state.setDouble(5, cout_estime);
        state.setString(6, statut);
        state.setInt(7, id_reparation);

        return state.executeUpdate() > 0;
    }

    public boolean delete() throws SQLException {
        String query = "DELETE FROM reparation WHERE id_reparation=?";
        PreparedStatement state = db.prepare(query);
        state.setInt(1, id_reparation);

        return state.executeUpdate() > 0;
    }

    public List<Reparation> findAll() throws SQLException {

        String query =
            "SELECT r.id_reparation, r.id_vehicule, r.description, r.date_entree, r.date_sortie, " +
            "r.cout_estime, r.statut, " +
            "v.imatriculation, v.marque, v.modele, v.annee, v.id_client, " +
            "c.nom, c.prenom, c.telephone, c.adresse " +
            "FROM reparation r " +
            "JOIN vehicules v ON r.id_vehicule = v.id_vehicule " +
            "JOIN clients c ON v.id_client = c.id_client";

        ResultSet res = db.query(query);
        List<Reparation> list = new ArrayList<>();

        while (res.next()) {

            Reparation r = new Reparation();
            r.setId_reparation(res.getInt("id_reparation"));
            r.setId_vehicule(res.getInt("id_vehicule"));
            r.setDescription(res.getString("description"));
            r.setDate_entree(res.getObject("date_entree", LocalDate.class));
            r.setDate_sortie(res.getObject("date_sortie", LocalDate.class));
            r.setCout_estime(res.getDouble("cout_estime"));
            r.setStatut(res.getString("statut"));

            Vehicules v = new Vehicules();
            v.setId_vehicule(res.getInt("id_vehicule"));
            v.setImmatriculation(res.getString("imatriculation"));
            v.setMarque(res.getString("marque"));
            v.setModele(res.getString("modele"));
            v.setAnnee(res.getString("annee"));
            v.setId_client(res.getInt("id_client"));

            Clients cl = new Clients();
            cl.setId_client(res.getInt("id_client"));
            cl.setNom(res.getString("nom"));
            cl.setPrenom(res.getString("prenom"));
            cl.setTelephone(res.getString("telephone"));
            cl.setAdresse(res.getString("adresse"));

            v.setClient(cl);
            r.setVehicule(v);

            list.add(r);
        }

        res.close();
        return list;
    }



    // ==============================
    // FIND ONE
    // ==============================
    public Reparation find() throws SQLException {

        String query =
            "SELECT r.id_reparation, r.id_vehicule, r.description, r.date_entree, r.date_sortie, " +
            "r.cout_estime, r.statut, " +
            "v.imatriculation, v.marque, v.modele, v.annee, v.id_client, " +
            "c.nom, c.prenom, c.telephone, c.adresse " +
            "FROM reparation r " +
            "JOIN vehicules v ON r.id_vehicule = v.id_vehicule " +
            "JOIN clients c ON v.id_client = c.id_client " +
            "WHERE r.id_reparation = ?";

        PreparedStatement state = db.prepare(query);
        state.setInt(1, id_reparation);
        ResultSet res = state.executeQuery();

        Reparation r = new Reparation();

        if (res.next()) {

            r.setId_reparation(res.getInt("id_reparation"));
            r.setId_vehicule(res.getInt("id_vehicule"));
            r.setDescription(res.getString("description"));
            r.setDate_entree(res.getObject("date_entree", LocalDate.class));
            r.setDate_sortie(res.getObject("date_sortie", LocalDate.class));
            r.setCout_estime(res.getDouble("cout_estime"));
            r.setStatut(res.getString("statut"));

            Vehicules v = new Vehicules();
            v.setId_vehicule(res.getInt("id_vehicule"));
            v.setImmatriculation(res.getString("imatriculation"));
            v.setMarque(res.getString("marque"));
            v.setModele(res.getString("modele"));
            v.setAnnee(res.getString("annee"));
            v.setId_client(res.getInt("id_client"));

            Clients cl = new Clients();
            cl.setId_client(res.getInt("id_client"));
            cl.setNom(res.getString("nom"));
            cl.setPrenom(res.getString("prenom"));
            cl.setTelephone(res.getString("telephone"));
            cl.setAdresse(res.getString("adresse"));

            v.setClient(cl);
            r.setVehicule(v);
        }

        res.close();
        return r;
    }

   public List<Reparation> findByStatut(String statutRecherche) throws SQLException {
    String query =
        "SELECT r.id_reparation, r.id_vehicule, r.description, r.date_entree, r.date_sortie, " +
        "r.cout_estime, r.statut, " +
        "v.imatriculation, v.marque, v.modele, v.annee, v.id_client, " +
        "c.nom, c.prenom, c.telephone, c.adresse " +
        "FROM reparation r " +
        "JOIN vehicules v ON r.id_vehicule = v.id_vehicule " +
        "JOIN clients c ON v.id_client = c.id_client " +
        "WHERE r.statut = ?";

    PreparedStatement state = db.prepare(query);
    state.setString(1, statutRecherche);
    ResultSet res = state.executeQuery();
    List<Reparation> list = new ArrayList<>();

    while (res.next()) {
        Reparation r = new Reparation();
        r.setId_reparation(res.getInt("id_reparation"));
        r.setId_vehicule(res.getInt("id_vehicule"));
        r.setDescription(res.getString("description"));
        r.setDate_entree(res.getObject("date_entree", LocalDate.class));
        r.setDate_sortie(res.getObject("date_sortie", LocalDate.class));
        r.setCout_estime(res.getDouble("cout_estime"));
        r.setStatut(res.getString("statut"));

        Vehicules v = new Vehicules();
        v.setId_vehicule(res.getInt("id_vehicule"));
        v.setImmatriculation(res.getString("imatriculation"));
        v.setMarque(res.getString("marque"));
        v.setModele(res.getString("modele"));
        v.setAnnee(res.getString("annee"));
        v.setId_client(res.getInt("id_client"));

        Clients cl = new Clients();
        cl.setId_client(res.getInt("id_client"));
        cl.setNom(res.getString("nom"));
        cl.setPrenom(res.getString("prenom"));
        cl.setTelephone(res.getString("telephone"));
        cl.setAdresse(res.getString("adresse"));

        v.setClient(cl);
        r.setVehicule(v);

        list.add(r);
    }

    res.close();
    return list;
}

 public List<Reparation> searchByVehiculeOrClient(String query) {
        List<Reparation> result = new ArrayList<>();
        try {
            String sql = "SELECT r.*, v.id_vehicule, v.imatriculation, v.marque, v.modele, " +
                         "c.id_client, c.nom, c.prenom, c.telephone, c.adresse " +
                         "FROM reparation r " +
                         "JOIN vehicules v ON r.id_vehicule = v.id_vehicule " +
                         "JOIN clients c ON v.id_client = c.id_client " +
                         "WHERE v.imatriculation LIKE ? OR c.nom LIKE ? OR c.prenom LIKE ?";
            PreparedStatement stmt = this.db.prepare(sql);
            String param = "%" + query + "%";
            stmt.setString(1, param);
            stmt.setString(2, param);
            stmt.setString(3, param);

            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                Reparation r = new Reparation(db);
                r.id_reparation = rs.getInt("id_reparation");
                r.description = rs.getString("description");
                r.date_entree = rs.getDate("date_entree") != null ? rs.getDate("date_entree").toLocalDate() : null;
                r.date_sortie = rs.getDate("date_sortie") != null ? rs.getDate("date_sortie").toLocalDate() : null;
                r.cout_estime = rs.getDouble("cout_estime");
                r.statut = rs.getString("statut");

                Vehicules v = new Vehicules(db);
                v.setId_vehicule(rs.getInt("id_vehicule"));
                v.setImmatriculation(rs.getString("imatriculation"));
                v.setMarque(rs.getString("marque"));
                v.setModele(rs.getString("modele"));

                Clients c = new Clients(db);
                c.setId_client(rs.getInt("id_client"));
                c.setNom(rs.getString("nom"));
                c.setPrenom(rs.getString("prenom"));
                c.setTelephone(rs.getString("telephone"));
                c.setAdresse(rs.getString("adresse"));

                v.setClient(c);
                r.vehicule = v;

                result.add(r);
            }

            rs.close();
            stmt.close();
        } catch (SQLException e) {
            System.out.println("Erreur recherche par immatriculation/nom client : " + e.getMessage());
        }
        return result;
    }
    public List<Reparation> searchByDateRange(String startDate, String endDate) {
    List<Reparation> result = new ArrayList<>();
    try {
        String sql = "SELECT r.*, v.id_vehicule, v.imatriculation, v.marque, v.modele, " +
                     "c.id_client, c.nom, c.prenom, c.telephone, c.adresse " +
                     "FROM reparation r " +
                     "JOIN vehicules v ON r.id_vehicule = v.id_vehicule " +
                     "JOIN clients c ON v.id_client = c.id_client " +
                     "WHERE (r.date_entree BETWEEN ? AND ?) OR (r.date_sortie BETWEEN ? AND ?)";
        PreparedStatement stmt = this.db.prepare(sql);
        stmt.setDate(1, java.sql.Date.valueOf(startDate));
        stmt.setDate(2, java.sql.Date.valueOf(endDate));
        stmt.setDate(3, java.sql.Date.valueOf(startDate));
        stmt.setDate(4, java.sql.Date.valueOf(endDate));

        ResultSet rs = stmt.executeQuery();
        while (rs.next()) {
            Reparation r = new Reparation(db);
            r.id_reparation = rs.getInt("id_reparation");
            r.description = rs.getString("description");
            r.date_entree = rs.getDate("date_entree") != null ? rs.getDate("date_entree").toLocalDate() : null;
            r.date_sortie = rs.getDate("date_sortie") != null ? rs.getDate("date_sortie").toLocalDate() : null;
            r.cout_estime = rs.getDouble("cout_estime");
            r.statut = rs.getString("statut");

            Vehicules v = new Vehicules(db);
            v.setId_vehicule(rs.getInt("id_vehicule"));
            v.setImmatriculation(rs.getString("imatriculation"));
            v.setMarque(rs.getString("marque"));
            v.setModele(rs.getString("modele"));

            Clients c = new Clients(db);
            c.setId_client(rs.getInt("id_client"));
            c.setNom(rs.getString("nom"));
            c.setPrenom(rs.getString("prenom"));
            c.setTelephone(rs.getString("telephone"));
            c.setAdresse(rs.getString("adresse"));

            v.setClient(c);
            r.vehicule = v;

            result.add(r);
        }

        rs.close();
        stmt.close();
    } catch (SQLException e) {
        System.out.println("Erreur recherche par date : " + e.getMessage());
    }
    return result;
}

}


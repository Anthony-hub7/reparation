package Controllers;

import Models.Reparation;
import Models.Vehicules;
import Database.Database;

import java.time.LocalDate;
import java.util.List;

public class ReparationController {

    private Database db;

    public ReparationController(Database db) {
        this.db = db;
    }

    // ---------------- AJOUT ----------------
    public boolean ajouterReparation(int idVehicule, String description, 
                                     String dateEntree, String dateSortie, 
                                     double coutEstime, String statut) {
        try {
            Reparation rep = new Reparation(db);
            rep.setId_vehicule(idVehicule);
            rep.setDescription(description);
            rep.setDate_entree(LocalDate.parse(dateEntree));
            if (dateSortie != null && !dateSortie.isEmpty()) {
                rep.setDate_sortie(LocalDate.parse(dateSortie));
            }
            rep.setCout_estime(coutEstime);
            rep.setStatut(statut);

            return rep.insert();
        } catch (Exception e) {
            System.out.println("Erreur ajout réparation : " + e.getMessage());
            return false;
        }
    }

    // ---------------- MODIFICATION ----------------
    public boolean modifierReparation(int idReparation, int idVehicule, String description, 
                                     String dateEntree, String dateSortie, 
                                     double coutEstime, String statut) {
        try {
            Reparation rep = new Reparation(db);
            rep.setId_reparation(idReparation);
            rep.setId_vehicule(idVehicule);
            rep.setDescription(description);
            rep.setDate_entree(LocalDate.parse(dateEntree));
            if (dateSortie != null && !dateSortie.isEmpty()) {
                rep.setDate_sortie(LocalDate.parse(dateSortie));
            }
            rep.setCout_estime(coutEstime);
            rep.setStatut(statut);

            return rep.update();
        } catch (Exception e) {
            System.out.println("Erreur modification réparation : " + e.getMessage());
            return false;
        }
    }

    // ---------------- SUPPRESSION ----------------
    public boolean supprimerReparation(int idReparation) {
        try {
            Reparation rep = new Reparation(db);
            rep.setId_reparation(idReparation);
            return rep.delete();
        } catch (Exception e) {
            System.out.println("Erreur suppression réparation : " + e.getMessage());
            return false;
        }
    }

    // ---------------- LISTE ----------------
    public List<Reparation> listReparations() {
        try {
            Reparation rep = new Reparation(db);
            return rep.findAll();
        } catch (Exception e) {
            System.out.println("Erreur liste réparations : " + e.getMessage());
            return null;
        }
    }

    // ---------------- CHERCHER ----------------
    public Reparation chercherReparation(int idReparation) {
        try {
            Reparation rep = new Reparation(db);
            rep.setId_reparation(idReparation);
            return rep.find();
        } catch (Exception e) {
            System.out.println("Erreur recherche réparation : " + e.getMessage());
            return null;
        }
    }

    public List<Reparation> rechercherParStatut(String statut) {
    try {
        Reparation rep = new Reparation(db);
        return rep.findByStatut(statut);
    } catch (Exception e) {
        System.out.println("Erreur recherche par statut : " + e.getMessage());
        return null;
    }
}

public List<Reparation> rechercher(String query) {
    try {
        Reparation rep = new Reparation(db);
    return rep.searchByVehiculeOrClient(query);
    } catch (Exception e) {
        // TODO: handle exception
        System.out.println("erreur lors de la recherhe  " +e.getMessage());
        return null;
    }
    
}

public List<Reparation> rechercherParDates(String startDate, String endDate) {
try {
    Reparation rep = new Reparation(db);
    return rep.searchByDateRange(startDate, endDate);
} catch (Exception e) {
    // TODO: handle exception
    System.out.println("Erreur dans la recherche : " + e.getMessage());
    return null;
}
    
}


}

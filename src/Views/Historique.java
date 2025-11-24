package Views;

import Controllers.ReparationController;
import Models.Reparation;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumn;
import java.awt.*;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class Historique extends JFrame {

    private ReparationController controller;

    private JTextField txtRecherche = new JTextField(15); // Client ou Immatriculation
    private JTextField txtDateDebut = new JTextField(10);
    private JTextField txtDateFin = new JTextField(10);

    private JButton btnRechercherTexte = new JButton("Rechercher par Client/Immatriculation");
    private JButton btnRechercherDate = new JButton("Rechercher par Date");
    private JButton btnReset = new JButton("Reset");

    private JTable table = new JTable(new DefaultTableModel(new Object[]{
            "ID Réparation", "Véhicule", "Client", "Description",
            "Date Entrée", "Date Sortie", "Cout Estimé", "Statut"
    }, 0));

    public Historique(ReparationController controller) {
        this.controller = controller;

        setTitle("Recherche Réparations");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(950, 500);
        setLocationRelativeTo(null);

        // --------- Panel de recherche ---------
        JPanel recherchePanel = new JPanel(new GridLayout(2, 1, 5, 5));

        // Recherche texte
        JPanel textePanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        textePanel.setBorder(BorderFactory.createTitledBorder("Recherche Client ou Immatriculation"));
        textePanel.add(new JLabel("Nom Client / Immatriculation :"));
        textePanel.add(txtRecherche);
        textePanel.add(btnRechercherTexte);

        // Recherche par date
        JPanel datePanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        datePanel.setBorder(BorderFactory.createTitledBorder("Recherche par plage de dates"));
        datePanel.add(new JLabel("Date début (yyyy-MM-dd) :"));
        datePanel.add(txtDateDebut);
        datePanel.add(new JLabel("Date fin (yyyy-MM-dd) :"));
        datePanel.add(txtDateFin);
        datePanel.add(btnRechercherDate);
        datePanel.add(btnReset);

        recherchePanel.add(textePanel);
        recherchePanel.add(datePanel);

        JScrollPane scrollPane = new JScrollPane(table);

        setLayout(new BorderLayout());
        add(recherchePanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);

        // --------- Cacher les colonnes ID si besoin ---------
        TableColumn col1 = table.getColumnModel().getColumn(0); // ID Réparation
        col1.setMinWidth(0);
        col1.setMaxWidth(0);

        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy-MM-dd");

        // --------- Actions ---------
        btnRechercherTexte.addActionListener(e -> {
            String recherche = txtRecherche.getText().trim();
            if (recherche.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Entrez un nom ou une immatriculation !");
                return;
            }
            List<Reparation> results = controller.rechercher(recherche);
            chargerTable(results);
        });

        btnRechercherDate.addActionListener(e -> {
            String start = txtDateDebut.getText().trim();
            String end = txtDateFin.getText().trim();
            if (start.isEmpty() || end.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Entrez les deux dates !");
                return;
            }
            
            List<Reparation> results = controller.rechercherParDates(start, end);
            chargerTable(results);
        });

        btnReset.addActionListener(e -> {
        txtRecherche.setText("");
        txtDateDebut.setText("");
        txtDateFin.setText("");
        chargerTable(controller.listReparations()); // réaffiche toutes les réparations
    });

      

        setVisible(true);
    }

    private void chargerTable(List<Reparation> reparations) {
        DefaultTableModel model = (DefaultTableModel) table.getModel();
        model.setRowCount(0);
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy-MM-dd");

        if (reparations != null) {
            for (Reparation r : reparations) {
                model.addRow(new Object[]{
                        r.getId_reparation(),
                        r.getVehicule().getMarque() + " " + r.getVehicule().getModele() + " (" + r.getVehicule().getImmatriculation() + ")",
                        r.getVehicule().getClient().getNom() + " " + r.getVehicule().getClient().getPrenom(),
                        r.getDescription(),
                        r.getDate_entree() != null ? r.getDate_entree().format(fmt) : "",
                        r.getDate_sortie() != null ? r.getDate_sortie().format(fmt) : "",
                        r.getCout_estime(),
                        r.getStatut()
                });
            }
        }
    }

     
    
}

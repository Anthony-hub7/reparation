package Views;

import Controllers.ReparationController;
import Controllers.VehiculesController;
import Models.Reparation;
import Models.Vehicules;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumn;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;

public class ReparationView extends JFrame {

    private ReparationController controller;
    private VehiculesController vehiculeController;

    private JComboBox<Vehicules> comboVehicules = new JComboBox<>();
    private JTextField txtDescription = new JTextField(20);
    private JTextField txtDateEntree = new JTextField(10);
    private JTextField txtDateSortie = new JTextField(10);
    private JTextField txtCout = new JTextField(10);
    private JComboBox<String> comboStatut = new JComboBox<>(new String[]{"encours", "termine"});

    private JButton btnAjouter = new JButton("Ajouter");
    private JButton btnModifier = new JButton("Modifier / Clôturer");
    private JButton btnSupprimer = new JButton("Supprimer");
    private JButton btnActualiser = new JButton("Actualiser");

    private JComboBox<String> comboFiltre = new JComboBox<>(new String[]{"Toutes", "encours", "termine"});

    private JTable table = new JTable(new DefaultTableModel(new Object[]{
            "ID Réparation", "ID Véhicule", "Véhicule", "Description",
            "Date Entrée", "Date Sortie", "Cout Estimé", "Statut"
    }, 0));

    public ReparationView(ReparationController controller, VehiculesController vehiculeController) {
        this.controller = controller;
        this.vehiculeController = vehiculeController;

        setTitle("Gestion Réparations");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(950, 500);
        setLocationRelativeTo(null);

        // --------- PANEL FORMULAIRE ----------
        JPanel formPanel = new JPanel(new GridLayout(6, 2, 5, 5));
        formPanel.setBorder(BorderFactory.createTitledBorder("Nouvelle / Modifier Réparation"));
        formPanel.add(new JLabel("Véhicule :")); formPanel.add(comboVehicules);
        formPanel.add(new JLabel("Description :")); formPanel.add(txtDescription);
        formPanel.add(new JLabel("Date Entrée (yyyy-MM-dd) :")); formPanel.add(txtDateEntree);
        formPanel.add(new JLabel("Date Sortie (yyyy-MM-dd) :")); formPanel.add(txtDateSortie);
        formPanel.add(new JLabel("Cout estimé :")); formPanel.add(txtCout);
        formPanel.add(new JLabel("Statut :")); formPanel.add(comboStatut);

        JPanel buttonPanel = new JPanel(new FlowLayout());
        buttonPanel.add(btnAjouter);
        buttonPanel.add(btnModifier);
        buttonPanel.add(btnSupprimer);
        buttonPanel.add(btnActualiser);
        buttonPanel.add(new JLabel("Filtrer :"));
        buttonPanel.add(comboFiltre);

        JPanel topPanel = new JPanel(new BorderLayout(0, 10));
        topPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        topPanel.add(formPanel, BorderLayout.NORTH);
        topPanel.add(buttonPanel, BorderLayout.SOUTH);

        JScrollPane scrollPane = new JScrollPane(table);

        setLayout(new BorderLayout());
        add(topPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);

        // --------- CACHER LES COLONNES ID ----------
        TableColumn col1 = table.getColumnModel().getColumn(0); col1.setMinWidth(0); col1.setMaxWidth(0);
        TableColumn col2 = table.getColumnModel().getColumn(1); col2.setMinWidth(0); col2.setMaxWidth(0);

        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy-MM-dd");

        // --------- CLICK SUR TABLE ----------
        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && table.getSelectedRow() != -1) {
                int row = table.getSelectedRow();
                int idVeh = (int) table.getValueAt(row, 1);
                for (int i = 0; i < comboVehicules.getItemCount(); i++) {
                    if (comboVehicules.getItemAt(i).getId_vehicule() == idVeh) {
                        comboVehicules.setSelectedIndex(i);
                        break;
                    }
                }
                txtDescription.setText(table.getValueAt(row, 3).toString());
                txtDateEntree.setText(table.getValueAt(row, 4).toString());
                txtDateSortie.setText(table.getValueAt(row, 5).toString());
                txtCout.setText(table.getValueAt(row, 6).toString());
                String statutValue = table.getValueAt(row, 7).toString().equals("En cours") ? "encours" : "termine";
                comboStatut.setSelectedItem(statutValue);
            }
        });

       
        btnAjouter.addActionListener(e -> {
    Vehicules vehicule = (Vehicules) comboVehicules.getSelectedItem();
    if (vehicule == null) { JOptionPane.showMessageDialog(this, "Sélectionnez un véhicule !"); return; }

    try {
        double cout = Double.parseDouble(txtCout.getText().trim());

        LocalDate dateEntree = LocalDate.parse(txtDateEntree.getText().trim());
        LocalDate dateSortie = null;
        if (!txtDateSortie.getText().trim().isEmpty()) {
            dateSortie = LocalDate.parse(txtDateSortie.getText().trim());
            if (dateSortie.isBefore(dateEntree)) {
                JOptionPane.showMessageDialog(this, "La date de sortie ne peut pas être avant la date d'entrée !");
                return;
            }
        }

        if(controller.ajouterReparation(
                vehicule.getId_vehicule(),
                txtDescription.getText().trim(),
                txtDateEntree.getText().trim(),
                txtDateSortie.getText().trim(),
                cout,
                (String) comboStatut.getSelectedItem())) {
            JOptionPane.showMessageDialog(this, "Réparation ajoutée !");
            chargerReparations();
            viderChamps();
        }

    } catch (NumberFormatException ex) {
        JOptionPane.showMessageDialog(this, "Le coût doit être un nombre valide !");
    } catch (DateTimeParseException ex) {
        JOptionPane.showMessageDialog(this, "Format de date invalide ! Utilisez yyyy-MM-dd.");
    } catch (Exception ex) {
        JOptionPane.showMessageDialog(this, "Erreur : " + ex.getMessage());
    }
});

        btnModifier.addActionListener(e -> {
    int row = table.getSelectedRow();
    if (row == -1) {
        JOptionPane.showMessageDialog(this, "Sélectionnez une réparation !");
        return;
    }

    int idRep = (int) table.getValueAt(row, 0);

    Vehicules veh = null;
    int idVeh = (int) table.getValueAt(row, 1);

    // Récupération du véhicule associé
    for (int i = 0; i < comboVehicules.getItemCount(); i++) {
        if (comboVehicules.getItemAt(i).getId_vehicule() == idVeh) {
            veh = comboVehicules.getItemAt(i);
            break;
        }
    }

    modifierReparationDialog(
            idRep,
            veh,
            table.getValueAt(row, 3).toString(),
            table.getValueAt(row, 4).toString(),
            table.getValueAt(row, 5).toString(),
            Double.parseDouble(table.getValueAt(row, 6).toString()),
            table.getValueAt(row, 7).toString().equals("En cours") ? "encours" : "termine"
    );
});


btnSupprimer.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row == -1) return;
            int idRep = (int) table.getValueAt(row, 0);
            if(controller.supprimerReparation(idRep)) {
                JOptionPane.showMessageDialog(this, "Réparation supprimée !");
                chargerReparations();
            }
        });

       
        btnActualiser.addActionListener(e -> chargerReparations());
        comboFiltre.addActionListener(e -> chargerReparations());

        chargerComboVehicules();
        chargerReparations();

        setVisible(true);
    }

    private void chargerComboVehicules() {
        comboVehicules.removeAllItems();
        List<Vehicules> vehicules = vehiculeController.listVehicules_reparation();
        if (vehicules != null) for(Vehicules v : vehicules) comboVehicules.addItem(v);
        comboVehicules.setSelectedIndex(-1);
    }

    private void modifierReparationDialog(
        int idRep,
        Vehicules vehicule,
        String description,
        String dateEntree,
        String dateSortie,
        double cout,
        String statut
) {

    JTextField txtDescDlg = new JTextField(description, 20);
    JTextField txtDateEntreeDlg = new JTextField(dateEntree, 10);
    JTextField txtDateSortieDlg = new JTextField(dateSortie, 10);
    JTextField txtCoutDlg = new JTextField(String.valueOf(cout), 10);
    JComboBox<String> comboStatutDlg = new JComboBox<>(new String[]{"encours", "termine"});
    comboStatutDlg.setSelectedItem(statut);

    // ComboBox des véhicules
    JComboBox<Vehicules> comboVehDlg = new JComboBox<>();
    List<Vehicules> vehs = vehiculeController.listVehicules_reparation();
    if (vehs != null) {
        for (Vehicules v : vehs) {
            comboVehDlg.addItem(v);
            if (v.getId_vehicule() == vehicule.getId_vehicule()) {
                comboVehDlg.setSelectedItem(v);
            }
        }
    }

    JPanel panel = new JPanel(new GridLayout(6, 2, 5, 5));
    panel.add(new JLabel("Véhicule :")); panel.add(comboVehDlg);
    panel.add(new JLabel("Description :")); panel.add(txtDescDlg);
    panel.add(new JLabel("Date entrée (yyyy-MM-dd) :")); panel.add(txtDateEntreeDlg);
    panel.add(new JLabel("Date sortie (yyyy-MM-dd) :")); panel.add(txtDateSortieDlg);
    panel.add(new JLabel("Coût estimé :")); panel.add(txtCoutDlg);
    panel.add(new JLabel("Statut :")); panel.add(comboStatutDlg);

    int result = JOptionPane.showConfirmDialog(
            this, panel, "Modifier Réparation",
            JOptionPane.OK_CANCEL_OPTION,
            JOptionPane.PLAIN_MESSAGE
    );

    if (result == JOptionPane.OK_OPTION) {
        try {
            double newCout = Double.parseDouble(txtCoutDlg.getText().trim());
            LocalDate dEntree = LocalDate.parse(txtDateEntreeDlg.getText().trim());
            LocalDate dSortie = null;

            if (!txtDateSortieDlg.getText().trim().isEmpty()) {
                dSortie = LocalDate.parse(txtDateSortieDlg.getText().trim());
                if (dSortie.isBefore(dEntree)) {
                    JOptionPane.showMessageDialog(this, "La date de sortie ne peut pas être avant la date d'entrée!");
                    return;
                }
            }

            Vehicules nouveauVeh = (Vehicules) comboVehDlg.getSelectedItem();

            if (controller.modifierReparation(
                    idRep,
                    nouveauVeh.getId_vehicule(),
                    txtDescDlg.getText().trim(),
                    txtDateEntreeDlg.getText().trim(),
                    txtDateSortieDlg.getText().trim(),
                    newCout,
                    (String) comboStatutDlg.getSelectedItem()
            )) {
                JOptionPane.showMessageDialog(this, "Réparation modifiée avec succès !");
                chargerReparations();
            }

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Erreur : " + ex.getMessage());
        }
    }
}


    private void chargerReparations() {
        String filtre = (String) comboFiltre.getSelectedItem();
        List<Reparation> reparations;

        if(filtre.equals("Toutes")) reparations = controller.listReparations();
        else reparations = controller.rechercherParStatut(filtre);

        DefaultTableModel model = (DefaultTableModel) table.getModel();
        model.setRowCount(0);
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy-MM-dd");

        if(reparations != null) {
            for(Reparation r : reparations) {
                String statutAffiche = r.getStatut().equals("encours") ? "En cours" : "Terminé";
                model.addRow(new Object[]{
                        r.getId_reparation(),
                        r.getVehicule().getId_vehicule(),
                        r.getVehicule().getMarque() + " " + r.getVehicule().getModele() + " (" + r.getVehicule().getImmatriculation() + ")",
                        r.getDescription(),
                        r.getDate_entree()!=null?r.getDate_entree().format(fmt):"",
                        r.getDate_sortie()!=null?r.getDate_sortie().format(fmt):"",
                        r.getCout_estime(),
                        statutAffiche
                });
            }
        }
    }

    private void viderChamps() {
        txtDescription.setText("");
        txtDateEntree.setText("");
        txtDateSortie.setText("");
        txtCout.setText("");
        comboStatut.setSelectedIndex(0);
        comboVehicules.setSelectedIndex(-1);
    }
}

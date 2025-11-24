package Views;

import Controllers.ClientsController;
import Controllers.VehiculesController;
import Models.Vehicules;
import Models.Clients;
import java.util.ResourceBundle.Control;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumn;
import java.awt.*;
import java.util.List;

public class VehiculeView extends JFrame {

    private VehiculesController controller;
    private ClientsController clientController;

    private JTextField txtNom = new JTextField(15);
    private JTextField txtPrenom = new JTextField(15);
    private JTextField txtTelephone = new JTextField(15);
    private JTextField txtAdresse = new JTextField(15);

    private JComboBox<Clients> comboClients = new JComboBox<>();


    private JTextField txtImmat = new JTextField(15);
    private JTextField txtMarque = new JTextField(15);
    private JTextField txtModele = new JTextField(15);
    private JTextField txtAnnee = new JTextField(15);

    private JButton btnAjouter = new JButton("Ajouter");
    private JButton btnModifier = new JButton("Modifier");
    private JButton btnSupprimer = new JButton("Supprimer");
    private JButton btnActualiser = new JButton("Actualiser");

    private JTable table = new JTable(
            new DefaultTableModel(new Object[]{
                    "ID Client", "ID Vehicule",
                    "propriétaire",  
                    "Immat", "Marque", "Modèle", "Année",
                    "Nom", "Prenom", "Telephone", "Adresse" // colonnes cachées
            }, 0)
    );

    public VehiculeView(VehiculesController controller, ClientsController clientController) {
        this.controller = controller;
        this.clientController = clientController;

        setTitle("Gestion Clients + Véhicules");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1000, 500);
        setLocationRelativeTo(null);

        JPanel clientPanel = new JPanel(new GridLayout(4, 2, 5, 5));
        clientPanel.setBorder(BorderFactory.createTitledBorder("Client"));
        clientPanel.add(new JLabel("Nom :"));
        clientPanel.add(txtNom);
        clientPanel.add(new JLabel("Prenom :"));
        clientPanel.add(txtPrenom);
        clientPanel.add(new JLabel("Téléphone :"));
        clientPanel.add(txtTelephone);
        clientPanel.add(new JLabel("Adresse :"));
        clientPanel.add(txtAdresse);
        clientPanel.setBorder(BorderFactory.createTitledBorder("Véhicule"));
        clientPanel.add(new JLabel("Immatriculation :"));
        clientPanel.add(txtImmat);
        clientPanel.add(new JLabel("Marque :"));
        clientPanel.add(txtMarque);
        clientPanel.add(new JLabel("Modèle :"));
        clientPanel.add(txtModele);
        clientPanel.add(new JLabel("Année :"));
        clientPanel.add(txtAnnee);


        JPanel buttonPanel = new JPanel(new FlowLayout());
        buttonPanel.add(btnAjouter);
        buttonPanel.add(btnModifier);
        buttonPanel.add(btnSupprimer);
        buttonPanel.add(btnActualiser);
        JPanel topPanel = new JPanel(new BorderLayout(0, 10));
        topPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        topPanel.add(clientPanel, BorderLayout.NORTH);
        topPanel.add(buttonPanel, BorderLayout.SOUTH);

        JScrollPane scrollPane = new JScrollPane(table);

        setLayout(new BorderLayout());
        add(topPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);


        TableColumn col1 = table.getColumnModel().getColumn(0); 
        col1.setMinWidth(0);
        col1.setMaxWidth(0);

        TableColumn col2 = table.getColumnModel().getColumn(1); 
        col2.setMinWidth(0);
        col2.setMaxWidth(0);

   
        for (int i = 7; i <= 10; i++) {
            TableColumn col = table.getColumnModel().getColumn(i);
            col.setMinWidth(0);
            col.setMaxWidth(0);
        }

        // ---------- CLICK SUR TABLE → CHARGER LES CHAMPS ----------

        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && table.getSelectedRow() != -1) {
                int row = table.getSelectedRow();

                txtNom.setText(table.getValueAt(row, 7).toString());
                txtPrenom.setText(table.getValueAt(row, 8).toString());
                txtTelephone.setText(table.getValueAt(row, 9).toString());
                txtAdresse.setText(table.getValueAt(row, 10).toString());

                txtImmat.setText(table.getValueAt(row, 3).toString());
                txtMarque.setText(table.getValueAt(row, 4).toString());
                txtModele.setText(table.getValueAt(row, 5).toString());
                txtAnnee.setText(table.getValueAt(row, 6).toString());
            }
        });

        // ---------- AJOUT ----------

        btnAjouter.addActionListener(e -> {
            String nom = txtNom.getText().trim();
            String prenom = txtPrenom.getText().trim();
            String tel = txtTelephone.getText().trim();
            String adresse = txtAdresse.getText().trim();

            String immat = txtImmat.getText().trim();
            String marque = txtMarque.getText().trim();
            String modele = txtModele.getText().trim();
            String annee = txtAnnee.getText().trim();

            if (nom.isEmpty() || prenom.isEmpty() || tel.isEmpty() || adresse.isEmpty() ||
                    immat.isEmpty() || marque.isEmpty() || modele.isEmpty() || annee.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Veuillez remplir tous les champs !");
                return;
            }

            if (controller.ajouterClientEtVehicule(nom, prenom, tel, adresse,
                    immat, marque, modele, annee)) {
                JOptionPane.showMessageDialog(this, "Ajout réussi !");
                chargerVehicules();
                viderChamps();
            }
        });

        // ---------- MODIFICATION ----------

        btnModifier.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(this, "Sélectionnez une ligne !");
                return;
            }

            int idClient = (int) table.getValueAt(row, 0);
            int idVeh = (int) table.getValueAt(row, 1);

            Object[] options = {"Client", "Véhicule"};
            int choix = JOptionPane.showOptionDialog(this,
                    "Modifier le client ou le véhicule ?",
                    "Choix Modification",
                    JOptionPane.DEFAULT_OPTION,
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    options,
                    options[0]);

            if (choix == 0) { 
                modifierClient(
                        idClient,
                        txtNom.getText(),
                        txtPrenom.getText(),
                        txtTelephone.getText(),
                        txtAdresse.getText()
                );
            } else if (choix == 1) { 
                modifierVehicule(
                        idVeh,
                        txtImmat.getText(),
                        txtMarque.getText(),
                        txtModele.getText(),
                        txtAnnee.getText(),    
                        idClient
                );
            }
        });

        // ---------- SUPPRESSION ----------

        btnSupprimer.addActionListener(e -> {
    int row = table.getSelectedRow();
    if (row == -1) {
        JOptionPane.showMessageDialog(this, "Sélectionnez une ligne !");
        return;
    }

    int idClient = (int) table.getValueAt(row, 0);
    int idVeh = (int) table.getValueAt(row, 1);

    Object[] options = {"Client", "Véhicule"};
    int choix = JOptionPane.showOptionDialog(this,
            "Supprimer le client ou le véhicule ?",
            "Choix Suppression",
            JOptionPane.DEFAULT_OPTION,
            JOptionPane.QUESTION_MESSAGE,
            null,
            options,
            options[0]);

    if (choix == 0) { // Client
        supprimerClient(idClient);
    } else if (choix == 1) { // Véhicule
        supprimerVehicule(idVeh);
    }
});


        btnActualiser.addActionListener(e -> chargerVehicules());

        chargerVehicules();
        setVisible(true);
    }

    // ---------- Méthodes de modification séparées ----------

    private void modifierClient(int idClient, String nom, String prenom, String tel, String adresse) {
        JTextField txtNomDlg = new JTextField(nom, 15);
        JTextField txtPrenomDlg = new JTextField(prenom, 15);
        JTextField txtTelDlg = new JTextField(tel, 15);
        JTextField txtAdresseDlg = new JTextField(adresse, 15);

        JPanel panel = new JPanel(new GridLayout(4, 2, 5, 5));
        panel.add(new JLabel("Nom :")); panel.add(txtNomDlg);
        panel.add(new JLabel("Prénom :")); panel.add(txtPrenomDlg);
        panel.add(new JLabel("Téléphone :")); panel.add(txtTelDlg);
        panel.add(new JLabel("Adresse :")); panel.add(txtAdresseDlg);

        int result = JOptionPane.showConfirmDialog(this, panel, "Modifier Client", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        if (result == JOptionPane.OK_OPTION) {
            if (clientController.modifierClient(
                    idClient,
                    txtNomDlg.getText().trim(),
                    txtPrenomDlg.getText().trim(),
                    txtTelDlg.getText().trim(),
                    txtAdresseDlg.getText().trim()
            )) {
                JOptionPane.showMessageDialog(this, "Client modifié avec succès !");
                chargerVehicules();
            }
        }
    }

   private void modifierVehicule(int idVeh, String immat, String marque, String modele, String annee, int id_client) {
    JTextField txtImmatDlg = new JTextField(immat, 15);
    JTextField txtMarqueDlg = new JTextField(marque, 15);
    JTextField txtModeleDlg = new JTextField(modele, 15);
    JTextField txtAnneeDlg = new JTextField(annee, 15);

    // ComboBox clients pour sélectionner le propriétaire
    JComboBox<Clients> comboClientsDlg = new JComboBox<>();
    List<Clients> clients = clientController.listeClient();
    if (clients != null) {
        for (Clients c : clients) {
            comboClientsDlg.addItem(c);
            if (c.getId_client() == id_client) {
                comboClientsDlg.setSelectedItem(c);
            }
        }
    }

    JPanel panel = new JPanel(new GridLayout(5, 2, 5, 5));
    panel.add(new JLabel("Immatriculation :")); panel.add(txtImmatDlg);
    panel.add(new JLabel("Marque :")); panel.add(txtMarqueDlg);
    panel.add(new JLabel("Modèle :")); panel.add(txtModeleDlg);
    panel.add(new JLabel("Année :")); panel.add(txtAnneeDlg);
    panel.add(new JLabel("Propriétaire :")); panel.add(comboClientsDlg);

    int result = JOptionPane.showConfirmDialog(this, panel, "Modifier Véhicule", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
    if (result == JOptionPane.OK_OPTION) {
        Clients clientSelectionne = (Clients) comboClientsDlg.getSelectedItem();
        if (clientSelectionne != null) {
            if (controller.modifierVehicule(
                    idVeh,
                    txtImmatDlg.getText().trim(),
                    txtMarqueDlg.getText().trim(),
                    txtModeleDlg.getText().trim(),
                    txtAnneeDlg.getText().trim(),
                    clientSelectionne.getId_client()
            )) {
                JOptionPane.showMessageDialog(this, "Véhicule modifié avec succès !");
                chargerVehicules();
            }
        }
    }
}


    private void supprimerClient(int idClient) {
    int confirm = JOptionPane.showConfirmDialog(this,
            "Voulez-vous vraiment supprimer ce client ?",
            "Confirmer la suppression",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.WARNING_MESSAGE);
    if (confirm == JOptionPane.YES_OPTION) {
        if (clientController.supprimerClient(idClient)) {
            JOptionPane.showMessageDialog(this, "Client supprimé avec succès !");
            chargerVehicules();
        }
    }
}



private void supprimerVehicule(int idVeh) {
    int confirm = JOptionPane.showConfirmDialog(this,
            "Voulez-vous vraiment supprimer ce véhicule ?",
            "Confirmer la suppression",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.WARNING_MESSAGE);
    if (confirm == JOptionPane.YES_OPTION) {
        if (controller.supprimerVehicule(idVeh)) {
            JOptionPane.showMessageDialog(this, "Véhicule supprimé avec succès !");
            chargerVehicules();
        }
    }
}


    // ---------- Chargement du tableau ----------

    private void chargerVehicules() {
        List<Vehicules> list = controller.listVehicule();
        DefaultTableModel model = (DefaultTableModel) table.getModel();
        model.setRowCount(0);

        if (list != null) {
            for (Vehicules v : list) {
                model.addRow(new Object[]{
                        v.getId_client(),
                        v.getId_vehicule(),
                        v.getClient().getNom() + " " + v.getClient().getPrenom(),
                        v.getImmatriculation(),
                        v.getMarque(),
                        v.getModele(),
                        v.getAnnee(),
                        v.getClient().getNom(),
                        v.getClient().getPrenom(),
                        v.getClient().getTelephone(),
                        v.getClient().getAdresse()
                });
            }
        }
    }

    // ---------- Vider les champs ----------

    private void viderChamps() {
        txtNom.setText("");
        txtPrenom.setText("");
        txtTelephone.setText("");
        txtAdresse.setText("");
        txtImmat.setText("");
        txtMarque.setText("");
        txtModele.setText("");
        txtAnnee.setText("");
    }
}

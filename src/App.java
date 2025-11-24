import javax.swing.*;
import Database.MysqlDatabase;
import Controllers.VehiculesController;
import Controllers.ClientsController;
import Controllers.ReparationController;
import Views.Historique;
import Views.ReparationView;
import Views.VehiculeView;

public class App {

    public static void main(String[] args) throws Exception {
        MysqlDatabase db = new MysqlDatabase();
        VehiculesController vehiculesController = new VehiculesController(db);
        ReparationController reparationController = new ReparationController(db);
        ClientsController clientsController = new ClientsController(db);

        JFrame frame = new JFrame("Gestion Atelier");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 300);
        frame.setLocationRelativeTo(null);

        JMenuBar menuBar = new JMenuBar();

        JMenu menu = new JMenu("Menu");

        JMenuItem itemHistorique = new JMenuItem("Historique");
        JMenuItem itemReparation = new JMenuItem("Réparation");
        JMenuItem itemVehicule = new JMenuItem("Véhicules");
        JMenuItem itemQuitter = new JMenuItem("Quitter");

        menu.add(itemHistorique);
        menu.add(itemReparation);
        menu.add(itemVehicule);
        menu.addSeparator();
        menu.add(itemQuitter);

        menuBar.add(menu);
        frame.setJMenuBar(menuBar);

        itemHistorique.addActionListener(e -> new Historique(reparationController));
        itemReparation.addActionListener(e -> new ReparationView(reparationController, vehiculesController));
        itemVehicule.addActionListener(e -> new VehiculeView(vehiculesController, clientsController));
        itemQuitter.addActionListener(e -> System.exit(0));

        frame.setVisible(true);
    }
}

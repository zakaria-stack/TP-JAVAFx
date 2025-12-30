package controller;

import implimentation.GestionEmployeDB;
import model.Employe;
import model.ManutARisque;
import model.Manutentionnaire;
import model.Producteur;
import model.Vendeur;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class MainController {

    // ----------- FIELDS -----------
    @FXML private TextField txtNom;
    @FXML private TextField txtAge;
    @FXML private TextField txtDate;
    @FXML private TextField txtValeur;
    @FXML private Label lblMoyenne;

    // ----------- TABLE -----------
    @FXML private TableView<Employe> tableEmployes;
    @FXML private TableColumn<Employe, String> colNom;
    @FXML private TableColumn<Employe, Integer> colAge;
    @FXML private TableColumn<Employe, String> colDate;
    @FXML private TableColumn<Employe, Double> colSalaire;
    

    private ObservableList<Employe> data = FXCollections.observableArrayList();

    // ----------- INITIALIZE -----------
    @FXML
    public void initialize() {

        colId.setCellValueFactory(
        e -> new SimpleIntegerProperty(e.getValue().getId()).asObject());

        colNom.setCellValueFactory(e ->
                new SimpleStringProperty(e.getValue().getNom()));

        colAge.setCellValueFactory(e ->
                new SimpleIntegerProperty(e.getValue().getAge()).asObject());

        colDate.setCellValueFactory(e ->
                new SimpleStringProperty(e.getValue().getDateEntree()));

        colSalaire.setCellValueFactory(e ->
                new SimpleDoubleProperty(e.getValue().calculerSalaire()).asObject());

        tableEmployes.setItems(data);
        cbType.setItems(FXCollections.observableArrayList(
    "Vendeur",
    "Producteur",
    "Manutentionnaire"
));
    }
@FXML
private ComboBox<String> cbType;
@FXML
private CheckBox chkRisque;
@FXML
private TableColumn<Employe, Integer> colId;


    // ----------- AJOUTER -----------
@FXML
public void ajouter() {

    try {
        String nom = txtNom.getText();
        int age = Integer.parseInt(txtAge.getText());
        String date = txtDate.getText();
        double valeur = Double.parseDouble(txtValeur.getText());
        boolean risque = chkRisque.isSelected();

        String type = cbType.getValue();
        if (type == null) {
            showWarning("Erreur", "Choisir le type d'employé");
            return;
        }

        Employe e;

        switch (type) {
            case "Vendeur":
                e = new Vendeur(nom, age, date, valeur);
                break;

            case "Producteur":
                e = new Producteur(nom, age, date, valeur);
                break;

            default:
                e = risque
                        ? new ManutARisque(nom, age, date, valeur)
                        : new Manutentionnaire(nom, age, date, valeur);
        }

        GestionEmployeDB.ajouter(e, type, valeur, risque);
        afficherTout();

    } catch (NumberFormatException ex) {
        showWarning("Erreur", "Age ou valeur invalide");
    } catch (Exception ex) {
        ex.printStackTrace();
        showWarning("Erreur", "Erreur lors de l'ajout");
    }
}


    // ----------- MODIFIER -----------
    @FXML
public void modifier() {
    Employe e = tableEmployes.getSelectionModel().getSelectedItem();

    if (e == null) {
        showWarning("Attention", "Choisir un employé");
        return;
    }

    e.setNom(txtNom.getText());

    GestionEmployeDB.modifier(e); 
    afficherTout();               
}


    // ----------- SUPPRIMER -----------
    @FXML
public void supprimer() {
    Employe e = tableEmployes.getSelectionModel().getSelectedItem();
    if (e == null) return;

    GestionEmployeDB.supprimer(e.getId());
    afficherTout();
}


    // ----------- AFFICHER TOUT -----------
   @FXML
public void afficherTout() {
    data.clear();
    data.addAll(GestionEmployeDB.getAll());
}


    // ----------- SALAIRE MOYEN -----------
    @FXML
    public void salaireMoyen() {
        double somme = 0;

        for (Employe e : data) {
            somme += e.calculerSalaire();
        }

        double moy = data.isEmpty() ? 0 : somme / data.size();
        lblMoyenne.setText("Salaire moyen : " + moy + " Dhs");
    }

    private void showWarning(String title, String msg) {
        Alert a = new Alert(Alert.AlertType.WARNING);
        a.setTitle(title);
        a.setContentText(msg);
        a.show();
    }

    
}

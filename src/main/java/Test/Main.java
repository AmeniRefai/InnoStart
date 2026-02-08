package Test;

import javafx.application.Application;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.*;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import Models.Evenement;
import Services.EvenementService;

import java.time.LocalTime;

public class Main extends Application {

    private TableView<Evenement> table = new TableView<>();
    private EvenementService service = new EvenementService();
    private Evenement selected = null;

    @Override
    public void start(Stage stage) {

        /* ================== FORMULAIRE ================== */

        Label title = new Label("Gestion des Événements");
        title.setStyle("-fx-font-size:22px; -fx-font-weight:bold;");

        TextField titre = new TextField();
        TextField theme = new TextField();
        DatePicker date = new DatePicker();
        TextField heure = new TextField();
        TextField lieu = new TextField();
        TextArea desc = new TextArea();

        heure.setPromptText("HH:MM");
        desc.setPrefRowCount(2);

        Button btnSave = new Button("Enregistrer");
        btnSave.setStyle("""
                -fx-background-color:#4CAF50;
                -fx-text-fill:white;
                -fx-font-size:14px;
                -fx-padding:8 20;
                -fx-background-radius:8;
                """);

        GridPane form = new GridPane();
        form.setHgap(10);
        form.setVgap(10);
        form.setPadding(new Insets(15));

        form.add(new Label("Titre"), 0, 0);
        form.add(titre, 1, 0);

        form.add(new Label("Thème"), 0, 1);
        form.add(theme, 1, 1);

        form.add(new Label("Date"), 0, 2);
        form.add(date, 1, 2);

        form.add(new Label("Heure"), 0, 3);
        form.add(heure, 1, 3);

        form.add(new Label("Lieu"), 0, 4);
        form.add(lieu, 1, 4);

        form.add(new Label("Description"), 0, 5);
        form.add(desc, 1, 5);

        /* ================== TABLE ================== */

        TableColumn<Evenement, String> titreCol = new TableColumn<>("Titre");
        titreCol.setCellValueFactory(new PropertyValueFactory<>("titre"));

        TableColumn<Evenement, String> themeCol = new TableColumn<>("Thème");
        themeCol.setCellValueFactory(new PropertyValueFactory<>("theme"));

        TableColumn<Evenement, String> dateCol = new TableColumn<>("Date");
        dateCol.setCellValueFactory(e ->
                new SimpleStringProperty(e.getValue().getDate().toString())
        );

        TableColumn<Evenement, Void> actionCol = new TableColumn<>("Actions");

        actionCol.setCellFactory(param -> new TableCell<>() {

            private final Button btnEdit = new Button("✏");
            private final Button btnDelete = new Button("❌");

            {
                btnEdit.setOnAction(e -> {
                    selected = getTableView().getItems().get(getIndex());
                    titre.setText(selected.getTitre());
                    theme.setText(selected.getTheme());
                    date.setValue(selected.getDate());
                    heure.setText(selected.getHeure().toString());
                    lieu.setText(selected.getLieu());
                    desc.setText(selected.getDescription());
                });

                btnDelete.setOnAction(e -> {
                    Evenement ev = getTableView().getItems().get(getIndex());
                    service.supprimer(ev.getId());
                    refresh();
                });

                btnEdit.setStyle("-fx-background-color:#2196F3; -fx-text-fill:white;");
                btnDelete.setStyle("-fx-background-color:#F44336; -fx-text-fill:white;");
            }

            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);
                if (empty) {
                    setGraphic(null);
                } else {
                    setGraphic(new HBox(5, btnEdit, btnDelete));
                }
            }
        });

        table.getColumns().addAll(titreCol, themeCol, dateCol, actionCol);
        table.setPrefHeight(220);

        /* ================== ACTION BOUTON ================== */

        btnSave.setOnAction(e -> {
            if (selected == null) {
                service.ajouter(new Evenement(
                        0,
                        titre.getText(),
                        theme.getText(),
                        date.getValue(),
                        LocalTime.parse(heure.getText()),
                        lieu.getText(),
                        desc.getText()
                ));
            } else {
                selected.setTitre(titre.getText());
                selected.setTheme(theme.getText());
                selected.setDate(date.getValue());
                selected.setHeure(LocalTime.parse(heure.getText()));
                selected.setLieu(lieu.getText());
                selected.setDescription(desc.getText());
                service.modifier(selected);
                selected = null;
            }
            clearForm(titre, theme, date, heure, lieu, desc);
            refresh();
        });

        /* ================== ROOT ================== */

        VBox root = new VBox(15, title, form, btnSave, table);
        root.setAlignment(Pos.TOP_CENTER);
        root.setPadding(new Insets(20));
        root.setStyle("-fx-background-color:#f4f6f9;");

        refresh();

        stage.setScene(new Scene(root, 700, 650));
        stage.setTitle("📊 Dashboard Événements");
        stage.show();
    }

    private void refresh() {
        table.setItems(FXCollections.observableArrayList(service.afficher()));
    }

    private void clearForm(TextField t1, TextField t2, DatePicker d,
                           TextField t3, TextField t4, TextArea ta) {
        t1.clear(); t2.clear(); d.setValue(null);
        t3.clear(); t4.clear(); ta.clear();
    }

    public static void main(String[] args) {
        launch();
    }
}

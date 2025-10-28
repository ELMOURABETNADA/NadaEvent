package sample.controllers;

import com.jfoenix.controls.JFXButton;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import sample.patterns.strategy.StatisticsManager;
import javafx.geometry.Pos;
import java.text.NumberFormat;
import java.util.Locale;

import java.io.IOException;

public class mgr_statistics_Controller {
    @FXML
    private TableView<StatisticsManager.StatisticsResult> statisticsTable;
    
    @FXML
    private JFXButton backButton;

    @FXML
    public void initialize() {
        // Configurer les colonnes du tableau
        TableColumn<StatisticsManager.StatisticsResult, String> typeColumn = new TableColumn<>("Type");
        typeColumn.setCellValueFactory(new PropertyValueFactory<>("type"));
        typeColumn.setStyle("-fx-alignment: CENTER;");
        
        TableColumn<StatisticsManager.StatisticsResult, Double> valueColumn = new TableColumn<>("Value");
        valueColumn.setCellValueFactory(new PropertyValueFactory<>("value"));
        valueColumn.setStyle("-fx-alignment: CENTER;");
        
        // Formater les valeurs
        valueColumn.setCellFactory(tc -> new javafx.scene.control.TableCell<StatisticsManager.StatisticsResult, Double>() {
            @Override
            protected void updateItem(Double value, boolean empty) {
                super.updateItem(value, empty);
                if (empty || value == null) {
                    setText(null);
                } else {
                    // Formater les valeurs monétaires pour les revenus
                    if (getTableRow().getItem() != null && 
                        getTableRow().getItem().getType().equals("Total Revenue")) {
                        setText(NumberFormat.getCurrencyInstance(Locale.US).format(value));
                    } else {
                        // Formater les nombres entiers pour les comptages
                        setText(String.format("%.0f", value));
                    }
                }
            }
        });
        
        statisticsTable.getColumns().addAll(typeColumn, valueColumn);
        
        // Charger les statistiques
        loadStatistics();
    }

    private void loadStatistics() {
        StatisticsManager manager = StatisticsManager.getInstance();
        ObservableList<StatisticsManager.StatisticsResult> data = 
            FXCollections.observableArrayList(manager.calculateAllStatistics());
        statisticsTable.setItems(data);
    }

    @FXML
    private void handleBackButton() throws IOException {
        // Retourner au menu principal
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/sample/views/mgr_menu.fxml"));
        Parent root = loader.load();
        
        Stage window = (Stage) backButton.getScene().getWindow();
        window.setScene(new Scene(root, 900, 600));
        window.show();
    }
} 
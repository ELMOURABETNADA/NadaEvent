package sample.controllers;

import sample.models.Event;
import sample.models.Manager;
import sample.utils.emailClass;
import sample.utils.audioPlayer;
import sample.models.LoggedInUsers;
import com.jfoenix.controls.JFXButton;
import com.jfoenix.controls.JFXTextField;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.collections.transformation.SortedList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.text.Font;
import javafx.stage.Stage;
import sample.patterns.strategy.*;
import sample.patterns.observer.NotificationService;
import sample.patterns.state.EventContext;
import sample.patterns.strategy.FilterContext;
import sample.patterns.strategy.FilterStrategy;
import sample.patterns.strategy.event.IdFilterStrategy;
import sample.patterns.strategy.event.NameFilterStrategy;
import sample.patterns.strategy.event.TypeFilterStrategy;
import sample.patterns.command.EventCommandInvoker;
import sample.patterns.command.event.DeleteEventCommand;

import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;
import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.ResourceBundle;
import sample.utils.emailClass;
import sample.patterns.observer.NotificationService;
import sample.patterns.state.EventContext;

public class mgr_view_events_Controller implements Initializable {

    /////////////// TABLE VARIABLES //////////////////

    @FXML
    private TableView MainTable;
    @FXML
    private TableColumn<Event, String> event_id;
    @FXML
    private TableColumn<Event, String> event_name;
    @FXML
    private TableColumn<Event, String> event_type;
    @FXML
    private TableColumn<Event, String> event_date;
    @FXML
    private TableColumn<Event, String> event_guests;
    @FXML
    private TableColumn<Event, String> event_price;
    @FXML
    private TableColumn<Event, String> event_start;
    @FXML
    private TableColumn<Event, String> event_end;
    @FXML
    private TableColumn<Event, String> event_approved;

    ////////////// TEXT VARIABLES ////////////////////

    @FXML
    private JFXTextField Text_Searchbar;
    @FXML
    private JFXTextField selectedEventID;

    ////////////// BUTTON VARIABLES //////////////////

    @FXML
    private JFXButton exit_btn;
    @FXML
    private JFXButton delete_btn;
    @FXML
    private JFXButton view_btn;
    @FXML
    private JFXButton approve_btn;

    // list to store data from DB
    private final ObservableList<Event> dataList = FXCollections.observableArrayList();

    ///////////////////////////////////////////////////

    private FilterContext filterContext;
    private EventCommandInvoker commandInvoker;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        commandInvoker = new EventCommandInvoker();
        // Initialize filter context with default strategy (ID filter)
        filterContext = new FilterContext(new IdFilterStrategy());

        event_id.setCellValueFactory(new PropertyValueFactory<Event, String>("event_id"));
        event_name.setCellValueFactory(new PropertyValueFactory<Event, String>("name"));
        event_type.setCellValueFactory(new PropertyValueFactory<Event, String>("type"));
        event_date.setCellValueFactory(new PropertyValueFactory<Event, String>("date"));
        event_guests.setCellValueFactory(new PropertyValueFactory<Event, String>("total_guests"));
        event_price.setCellValueFactory(new PropertyValueFactory<Event, String>("price"));
        event_start.setCellValueFactory(new PropertyValueFactory<Event, String>("starting_time"));
        event_end.setCellValueFactory(new PropertyValueFactory<Event, String>("ending_time"));
        event_approved.setCellValueFactory(new PropertyValueFactory<Event, String>("approved"));

        Event event = new Event();
        ArrayList<Event> EventList = event.getListOfEvents();

        for (int i = 0; i < EventList.size(); i++)
            dataList.add(EventList.get(i));

        loadTable();
    }

    public void setFilter(FilteredList<Event> filteredData) {
        Text_Searchbar.textProperty().addListener((observable, oldValue, newValue) -> {
            filterContext.applyFilter(filteredData, newValue);
        });
    }

    // Add method to change filter strategy
    public void setFilterStrategy(FilterStrategy strategy) {
        filterContext.setStrategy(strategy);
        // Reapply current filter with new strategy
        filterContext.applyFilter(new FilteredList<>(dataList, b -> true), Text_Searchbar.getText());
    }

    // Handle filter button clicks
    public void handleFilterById(ActionEvent actionEvent) {
        setFilterStrategy(new IdFilterStrategy());
        Text_Searchbar.setPromptText("Search by Event ID");
    }

    public void handleFilterByName(ActionEvent actionEvent) {
        setFilterStrategy(new NameFilterStrategy());
        Text_Searchbar.setPromptText("Search by Event Name");
    }

    public void handleFilterByType(ActionEvent actionEvent) {
        setFilterStrategy(new TypeFilterStrategy());
        Text_Searchbar.setPromptText("Search by Event Type");
    }

    public void loadTable() {
        // Wrap the ObservableList in a FilteredList (initially display all data).
        FilteredList<Event> filteredData = new FilteredList<>(dataList, b -> true);

        // 2. Set the filter Predicate whenever the filter changes.
        setFilter(filteredData);

        // 3. Wrap the FilteredList in a SortedList.
        SortedList<Event> sortedData = new SortedList<>(filteredData);

        // 4. Bind the SortedList comparator to the TableView comparator.
        // Otherwise, sorting the TableView would have no effect.
        sortedData.comparatorProperty().bind(MainTable.comparatorProperty());

        // 5. Add sorted (and filtered) data to the table.
        MainTable.setItems(sortedData);
    }

    public boolean checkID() throws IOException, LineUnavailableException, UnsupportedAudioFileException {
        if (selectedEventID == null || selectedEventID.getText().isEmpty()) {
            openPopup("Missing Input", "Please enter an event ID.");
            return false;
        }

        return true;
    }

    ///////////////////////////////////////////////////////////////

    // called when exit X button pressed
    public void handleExitButton(ActionEvent actionEvent) throws IOException {
        System.out.println("Exit button pressed");
        goToMgrMenu();
    }

    public void handleDeleteButton(ActionEvent actionEvent)
            throws IOException, LineUnavailableException, UnsupportedAudioFileException {
        System.out.println("Delete button pressed");

        if (checkID() == false) {
            System.out.println("Input check failed");
            return;
        }

        String eventID = selectedEventID.getText();
        Event event = new Event();
        event.setEvent_id(eventID);

        int index = -1;

        for (int i = 0; i < dataList.size(); i++) {
            if (dataList.get(i).getEvent_id().equals(eventID)) {
                index = i;
                break;
            }
        }

        // invalid emp ID
        if (index == -1) {
            openPopup("Incorrect Input", "No record of an event with the entered event ID.");
        } else {
            DeleteEventCommand deleteCommand = new DeleteEventCommand(event);
            commandInvoker.executeCommand(deleteCommand);
            dataList.remove(index);
        }

        loadTable();
    }

    public void handleViewButton(ActionEvent actionEvent)
            throws IOException, LineUnavailableException, UnsupportedAudioFileException {
        System.out.println("View button pressed");

        if (checkID() == false) {
            System.out.println("Input check failed");
            return;
        }

        goToViewEvent(selectedEventID.getText());
    }

    public void handleApproveButton(ActionEvent actionEvent)
            throws IOException, LineUnavailableException, UnsupportedAudioFileException {
        System.out.println("Approve button pressed");

        if (checkID() == false) {
            System.out.println("Input check failed");
            return;
        }

        String eventID = selectedEventID.getText();
        
        // Trouver l'événement dans la liste
        Event event = null;
        for (Event e : dataList) {
            if (e.getEvent_id().equals(eventID)) {
                event = e;
                break;
            }
        }

        if (event == null) {
            openPopup("Error", "Event not found in the list.");
            return;
        }

        // Utiliser le pattern State
        EventContext eventContext = new EventContext(event);
        eventContext.approve();

        // send email to customer
        String custEmail = event.getCustomerEmailByEventID(eventID);
        NotificationService.getInstance().notifyObservers(
            "Event Approved",
            "Congratulations! The event you booked has been approved.",
                custEmail);

        // Rafraîchir la liste
        dataList.clear();
        ArrayList<Event> EventList = event.getListOfEvents();
        dataList.addAll(EventList);
        loadTable();
    }

    ///////////////// SCENE SWITCHING ////////////////

    public void goToMgrMenu() throws IOException {
        System.out.println("Loading manager menu window");

        // Load next
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/sample/views/mgr_menu.fxml"));
        Parent root = loader.load();

        // Get controller of main menu scene
        mgr_menu_Controller controller = loader.getController();
        controller.setName(LoggedInUsers.getEmp().getName());

        // close current window
        Stage window = (Stage) exit_btn.getScene().getWindow();
        window.close();

        // start new window for main scene
        window = new Stage();
        window.setScene(new Scene(root, 900, 600));

        Font.loadFont(getClass().getResourceAsStream("../Fonts/Alifiyah.otf"), 10);
        Font.loadFont(getClass().getResourceAsStream("../Fonts/Honeymoon Avenue Script Demo.ttf"), 10);

        Font.loadFont(getClass().getResourceAsStream("../Fonts/ArchivoNarrow-Regular.ttf"), 10);
        Font.loadFont(getClass().getResourceAsStream("../Fonts/JuliusSansOne-Regular.ttf"), 10);

        window.setTitle("Manager Menu");
        window.show();
    }

    public void goToViewEvent(String eventID)
            throws IOException, LineUnavailableException, UnsupportedAudioFileException {
        System.out.println("Loading viewing event window");

        // Load next
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/sample/views/event_view.fxml"));
        Parent root = loader.load();

        // Get controller of view event scene
        event_view_Controller controller = loader.getController();
        controller.disableExitButton();

        // logged in customer has booked an event
        // take user to view event
        if (controller.setEventDetails(eventID, 0)) {

            // start new window for view event scene
            Stage window = new Stage();
            window.setScene(new Scene(root, 900, 600));

            Font.loadFont(getClass().getResourceAsStream("../Fonts/Alifiyah.otf"), 10);
            Font.loadFont(getClass().getResourceAsStream("../Fonts/Honeymoon Avenue Script Demo.ttf"), 10);

            Font.loadFont(getClass().getResourceAsStream("../Fonts/ArchivoNarrow-Regular.ttf"), 10);
            Font.loadFont(getClass().getResourceAsStream("../Fonts/JuliusSansOne-Regular.ttf"), 10);

            window.setTitle("Viewing An Event");
            window.show();
        }

        // no event against the ID provided
        else {
            openPopup("Incorrect Input", "No record of an event with the entered event ID.");
        }
    }

    // open popup
    public void openPopup(String heading, String text)
            throws IOException, LineUnavailableException, UnsupportedAudioFileException {
        // Load next
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/sample/views/popup.fxml"));
        Parent root = loader.load();

        // Get controller of register scene
        popup_controller controller = loader.getController();
        controller.setContent(heading, text);

        // start new window for main scene
        Stage window = new Stage();
        window.setScene(new Scene(root));
        window.show();
        audioPlayer.play();
    }
}

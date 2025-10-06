package fr.esgi.burger.controller;

import java.io.IOException;
import java.net.URL;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.ResourceBundle;

import fr.esgi.burger.App;
import fr.esgi.burger.business.Commande;
import fr.esgi.burger.dto.CommandeDto;
import fr.esgi.burger.service.AccompagnementService;
import fr.esgi.burger.service.BoissonService;
import fr.esgi.burger.service.BurgerService;
import fr.esgi.burger.service.CommandeService;
import fr.esgi.burger.service.impl.AccompagnementServiceImpl;
import fr.esgi.burger.service.impl.BoissonServiceImpl;
import fr.esgi.burger.service.impl.BurgerServiceImpl;
import fr.esgi.burger.service.impl.CommandeServiceImpl;
import javafx.beans.property.Property;
import javafx.beans.property.SimpleObjectProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

public class CommandesController implements Initializable {

    private BurgerService burgerService = new BurgerServiceImpl();
    private AccompagnementService accompagnementService = new AccompagnementServiceImpl();
    private BoissonService boissonService = new BoissonServiceImpl();

    // principes SOLID : D : on injecte à un objet les dépendances dont il a besoin
    private CommandeService commandeService = new CommandeServiceImpl(burgerService, accompagnementService, boissonService);

    private ObservableList<CommandeDto> commandes = FXCollections.observableArrayList(commandeService.recupererCommandesDto());

    @FXML
    private TableView commandesTableView;

    @FXML
    private void afficherNouvelleCommande() throws IOException {
       App.setRoot("commande");
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {

        TableColumn<CommandeDto, Long> idColumn = new TableColumn<>("Id");
        commandesTableView.getColumns().add(idColumn);

        TableColumn<CommandeDto, LocalDateTime> dateHeureCreationColumn = new TableColumn<>("Date Heure d'envoi");
        commandesTableView.getColumns().add(dateHeureCreationColumn);

        TableColumn<CommandeDto, String> burgerColumn = new TableColumn<>("Burger");
        commandesTableView.getColumns().add(burgerColumn);

        TableColumn<CommandeDto, String> accompagnementColumn = new TableColumn<>("Accompagnement");
        commandesTableView.getColumns().add(accompagnementColumn);

        TableColumn<CommandeDto, String> boissonColumn = new TableColumn<>("Boisson");
        commandesTableView.getColumns().add(boissonColumn);

        PropertyValueFactory<CommandeDto, Long> idColumnFactory = new PropertyValueFactory<>("id");
        PropertyValueFactory<CommandeDto, LocalDateTime> daeHeureColumnFactory = new PropertyValueFactory<>("dateHeureCreation");
        PropertyValueFactory<CommandeDto, String> burgerColumnFactory = new PropertyValueFactory<>("nomBurger");
        PropertyValueFactory<CommandeDto, String> accompagnementColumnFactory = new PropertyValueFactory<>("nomAccompagnement");
        PropertyValueFactory<CommandeDto, String> boissonColumnFactory = new PropertyValueFactory<>("nomBoisson");

        idColumn.setCellValueFactory(idColumnFactory);
        dateHeureCreationColumn.setCellValueFactory(daeHeureColumnFactory);
        burgerColumn.setCellValueFactory(burgerColumnFactory);
        accompagnementColumn.setCellValueFactory(accompagnementColumnFactory);
        boissonColumn.setCellValueFactory(boissonColumnFactory);

        Property<ObservableList<CommandeDto>> commandesListProperty = new SimpleObjectProperty<>(commandes);
        commandesTableView.itemsProperty().bind(commandesListProperty);
    }
}
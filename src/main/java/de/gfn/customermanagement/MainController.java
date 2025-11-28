package de.gfn.customermanagement;

import javafx.fxml.FXML;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

public class MainController {

    @FXML
    private TextField firstname;

    @FXML
    private TextField lastname;

    @FXML
    private DatePicker birthDate;

    @FXML
    private TableView<Customer> customers;


}
package de.gfn.customermanagement;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;

import java.net.URL;
import java.sql.SQLException;
import java.util.List;
import java.util.ResourceBundle;

public class MainController implements Initializable {

    @FXML
    private Label id;

    @FXML
    private TextField firstname;

    @FXML
    private TextField lastname;

    @FXML
    private DatePicker birthDate;

    @FXML
    private TableView<Customer> customers;

    private CustomerRepository repo;

    @FXML
    protected void selectCustomer(KeyEvent event) {
        if(event.getCode() == KeyCode.TAB) {
            Customer customer = customers.getSelectionModel().getSelectedItem();
            id.setText(customer.getId() + "");
            firstname.setText(customer.getFirstname());
            lastname.setText(customer.getLastname());
            birthDate.setValue(customer.getBirthDate());
        }
    }

    @FXML
    protected void save() {
        Customer customer = new Customer();
        if(!id.getText().equals("")) {
            customer.setId(Integer.parseInt(id.getText()));
        }
        customer.setFirstname(firstname.getText());
        customer.setLastname(lastname.getText());
        customer.setBirthDate(birthDate.getValue());
        try {
            if(repo.save(customer)) {
                updateTable();
                clearForm();
            }
            else {
                // TODO: Meldung anzeigen, dass nicht gespeichert werden konnte
            }
        }
        catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void clearSelection() {
        clearForm();
    }

    @FXML
    private void delete() {
        try {
            if(!id.getText().equals("")) {
                repo.delete(Integer.parseInt(id.getText()));
                updateTable();
                clearForm();
            }
        }
        catch (SQLException e) {
            // TODO: Ausnahme in der GUI ausgeben
            e.printStackTrace();
        }
    }

    private void clearForm() {
        id.setText("");
        firstname.clear();
        lastname.clear();
        birthDate.getEditor().clear();
    }

    private void updateTable() {
        try {
            List<Customer> customers = repo.find();
            this.customers.setItems(FXCollections.observableList(customers));
        }
        catch (SQLException e) {
            // TODO: Ausnahme in der GUI ausgeben
            e.printStackTrace();
        }
    }

    // Wird automatisch beim start der GUI ausgeführt
    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        repo = new CustomerRepository();
        updateTable();
    }
}
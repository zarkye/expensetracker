package br.cesul.expensetracker.view;

import br.cesul.expensetracker.model.Expense;
import javafx.beans.binding.Bindings;
import javafx.beans.property.Property;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.util.converter.NumberStringConverter;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class ExpenseView {

    @FXML private DatePicker datePicker;
    @FXML private TextField descriptionField;
    @FXML private TextField amountField;
    @FXML private Button btnAdicionar;
    @FXML private TableView<Expense> expenseTable;
    @FXML private TableColumn<Expense, LocalDate> dateCol;
    @FXML private TableColumn<Expense, LocalDate> descCol;
    @FXML private TableColumn<Expense, Number> amountCol;
    @FXML private Button deleteButton;
    @FXML private Label totalLabel;

    @FXML private void initialize(){
        descriptionField.textProperty().bindBidirectional();
        TextFormatter<Number> amountFormatter = new TextFormatter<>(new NumberStringConverter());
        amountField.setTextFormatter(amountFormatter);

        Bindings.bindBidirectional();
        datePicker.valueProperty().bindBidirectional();

        dateCol.setCellValueFactory(new PropertyValueFactory<>("date"));
        descCol.setCellValueFactory(new PropertyValueFactory<>("description"));
        amountCol.setCellValueFactory(new PropertyValueFactory<>("amount"));
        expenseTable.setItems();

        totalLabel.textProperty().bind();

        btnAdicionar.setOnAction(c -> {

        });
        deleteButton.setOnAction(c -> {

        });

    }

}

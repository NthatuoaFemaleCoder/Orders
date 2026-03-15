package com.example.demo5;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.Pane;
import java.time.LocalDateTime;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.io.IOException;

public class OrderController {

    @FXML
    private Pane root;
    @FXML
    private CheckBox riceBeef;
    @FXML
    private CheckBox riceChicken;
    @FXML
    private CheckBox macaroniBeef;


    @FXML
    private CheckBox custardJelly;
    @FXML
    private CheckBox chocoCake;
    @FXML
    private CheckBox cupcakes;


    @FXML
    private ChoiceBox<String> drinkChoice;

    @FXML
    private TextField totalAmount;
    @FXML
    private TextField amountTendered;
    @FXML
    private TextField changeField;

    @FXML
    private Label transactionTimeLabel;

    @FXML
    private Button btnTotal;
    @FXML
    private Button btnChange;
    @FXML
    private Button btnReset;
    @FXML
    private Button btnExit;


    @FXML
    public void initialize() {

        drinkChoice.getItems().addAll("Coke", "Fanta", "Water", "Juice");


        btnTotal.setOnAction(e -> calculateTotal());
        btnChange.setOnAction(e -> calculateChange());
        btnReset.setOnAction(e -> resetForm());
        btnExit.setOnAction(e -> exitProgram());


        riceBeef.setOnAction(e -> calculateTotal());
        riceChicken.setOnAction(e -> calculateTotal());
        macaroniBeef.setOnAction(e -> calculateTotal());
        custardJelly.setOnAction(e -> calculateTotal());
        chocoCake.setOnAction(e -> calculateTotal());
        cupcakes.setOnAction(e -> calculateTotal());


        drinkChoice.setOnAction(e -> calculateTotal());
    }


    private void calculateTotal() {
        double total = 0;

        if (riceBeef.isSelected()) total += 80;
        if (riceChicken.isSelected()) total += 70;
        if (macaroniBeef.isSelected()) total += 75;

        if (custardJelly.isSelected()) total += 30;
        if (chocoCake.isSelected()) total += 40;
        if (cupcakes.isSelected()) total += 35;

        if (drinkChoice.getValue() != null) total += 20;

        totalAmount.setText(String.valueOf(total));
        transactionTimeLabel.setText("Transaction Time: " + LocalDateTime.now());
    }

    private void calculateChange() {
        try {
            double total = Double.parseDouble(totalAmount.getText());
            double paid = Double.parseDouble(amountTendered.getText());
            double change = paid - total;

            changeField.setText(String.valueOf(change));

            saveTransaction();

        } catch (NumberFormatException e) {
            changeField.setText("Invalid Input");
        }
    }

    private void resetForm() {
        riceBeef.setSelected(false);
        riceChicken.setSelected(false);
        macaroniBeef.setSelected(false);

        custardJelly.setSelected(false);
        chocoCake.setSelected(false);
        cupcakes.setSelected(false);

        drinkChoice.setValue(null);

        totalAmount.clear();
        amountTendered.clear();
        changeField.clear();

        transactionTimeLabel.setText("Transaction Time");
    }


    private void exitProgram() {
        System.exit(0);
    }


    private void saveTransaction() {
        try (PrintWriter writer = new PrintWriter(new FileWriter("transactions.txt", true))) {


            String formattedTime = java.time.LocalDateTime.now()
                    .format(java.time.format.DateTimeFormatter.ofPattern("MM/dd/yyyy HH:mm:ss"));

            writer.println("Transaction Time: " + formattedTime);

            writer.print("Dinner: ");
            if (riceBeef.isSelected()) writer.print("Rice+Beef, ");
            if (riceChicken.isSelected()) writer.print("Rice+Chicken, ");
            if (macaroniBeef.isSelected()) writer.print("Macaroni+Beef, ");
            writer.println();

            writer.print("Dessert: ");
            if (custardJelly.isSelected()) writer.print("Custard+Jelly, ");
            if (chocoCake.isSelected()) writer.print("Chocolate Cake, ");
            if (cupcakes.isSelected()) writer.print("Cupcakes, ");
            writer.println();

            writer.println("Drink: " + (drinkChoice.getValue() != null ? drinkChoice.getValue() : "None"));
            writer.println("Total: " + totalAmount.getText());
            writer.println("Paid: " + amountTendered.getText());
            writer.println("Change: " + changeField.getText());
            writer.println("-----------------------------");

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
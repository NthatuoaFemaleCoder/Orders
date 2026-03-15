package com.example.demo5;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

public class HelloController {

    @FXML
    private TextField uUsername;
    @FXML
    private TextField eEmail;
    @FXML
    private PasswordField pPassword;
    @FXML
    private Button lLogIn;
    @FXML
    private void handleRegister() {

        String username = uUsername.getText();
        String email = eEmail.getText();
        String password = pPassword.getText();

        if(username.isEmpty() || email.isEmpty() || password.isEmpty()){

            showAlert("Error","Please fill all fields");

        }else{

            showAlert("Success","Registration successful!");

        }
    }

    @FXML
    private void handleLogin() {

        String username = uUsername.getText();
        String password = pPassword.getText();

        if(username.isEmpty() || password.isEmpty()){

            showAlert("Login Error","Enter username and password");

        }else{

            try{

                FXMLLoader loader = new FXMLLoader(
                        getClass().getResource("Order.fxml")
                );

                Parent root = loader.load();

                Stage stage = (Stage) lLogIn.getScene().getWindow();
                stage.setScene(new Scene(root));
                stage.setTitle("Restaurant System");

            }catch(Exception e){
                e.printStackTrace();
            }

        }
    }

    private void showAlert(String title, String message){

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setContentText(message);
        alert.showAndWait();

    }
}
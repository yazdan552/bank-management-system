package com.example.bank;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

import java.io.IOException;

public class LoginPage {

    @FXML
    private RadioButton btnManager;

    @FXML
    private RadioButton btnClient;

    @FXML
    private TextField txtUsername;

    @FXML
    private PasswordField txtPassword;

    @FXML
    private Button btnDone;

    @FXML
    private Button btnSignUp;

    @FXML
    private Label lblWelcome;

    @FXML
    private Label lblSignIn;

    @FXML
    private Label lblNotHaveAccount;

    @FXML
    void pressBtnDone(ActionEvent event) throws IOException {
        String username = txtUsername.getText().trim();
        String password = txtPassword.getText().trim();

        if (username.isEmpty() || password.isEmpty()) {
            showAlert("خطا", "لطفاً تمام فیلدها را پر کنید!", Alert.AlertType.WARNING);
            return;
        }

        if (!btnManager.isSelected() && !btnClient.isSelected()) {
            showAlert("خطا", "لطفاً نقش خود را انتخاب کنید!", Alert.AlertType.WARNING);
            return;
        }

        //  ورود مدیر (ثابت)
        if (btnManager.isSelected() && username.equals("admin") && password.equals("admin123")) {
            showAlert("موفقیت", "ورود مدیر با موفقیت انجام شد!", Alert.AlertType.INFORMATION);
            FXMLLoader loader = new FXMLLoader(getClass().getResource("ManagerPage.fxml"));
            AnchorPane root = loader.load();
            Stage stage = (Stage) btnDone.getScene().getWindow();
            stage.setScene(new Scene(root, 700, 600));
            stage.setTitle("پنل مدیریت");
            return;
        }

        //  ورود مشتری
        if (btnClient.isSelected()) {
            Database.createClientsTable();
            Person person = Database.getClientByNationalCode(username);

            if (person != null && person.getPassword().equals(password)) {
                showAlert("موفقیت", "ورود با موفقیت انجام شد!", Alert.AlertType.INFORMATION);

                FXMLLoader loader = new FXMLLoader(getClass().getResource("Main-Transactions.fxml"));
                AnchorPane root = loader.load();
                Transactions transactionsController = loader.getController();
                transactionsController.setCurrentUser(person.getAccountNumber(), person.getInitialAmount());

                Stage stage = (Stage) btnDone.getScene().getWindow();
                stage.setScene(new Scene(root, 750, 550));
                stage.setTitle("پنل مشتری");
            } else {
                showAlert("خطا", "کد ملی یا رمز عبور اشتباه است!", Alert.AlertType.ERROR);
                txtPassword.clear();
            }
            return;
        }

        showAlert("خطا", "نقش انتخاب شده معتبر نیست!", Alert.AlertType.ERROR);
    }

    @FXML
    void pressBtnSignUp(ActionEvent event) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("RegistrationPage.fxml"));
        AnchorPane root = loader.load();
        Stage stage = (Stage) btnSignUp.getScene().getWindow();
        stage.setScene(new Scene(root, 600, 750));
        stage.setTitle("صفحه ثبت نام");
    }

    private void showAlert(String title, String message, Alert.AlertType type) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
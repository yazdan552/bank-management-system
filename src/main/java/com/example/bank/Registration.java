package com.example.bank;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

import java.io.IOException;

public class Registration {

    @FXML
    private TextField txtFirstname;

    @FXML
    private TextField txtLastname;

    @FXML
    private TextField txtID;

    @FXML
    private TextField txtPhonenumber;

    @FXML
    private PasswordField txtPassword;

    @FXML
    private PasswordField txtConfirmPassword;

    @FXML
    private TextField txtInitialAmount;

    @FXML
    private Button btnDone;

    @FXML
    private Button btnCancel;

    @FXML
    private Label lblVerify;

    @FXML
    void pressBtnDone(ActionEvent event) {
        if (txtFirstname.getText().isEmpty() || txtLastname.getText().isEmpty() ||
                txtID.getText().isEmpty() || txtPhonenumber.getText().isEmpty() ||
                txtPassword.getText().isEmpty() || txtConfirmPassword.getText().isEmpty() ||
                txtInitialAmount.getText().isEmpty()) {

            showAlert("خطا", "لطفاً تمام فیلدها را پر کنید!", Alert.AlertType.WARNING);
            return;
        }

        if (!txtPassword.getText().equals(txtConfirmPassword.getText())) {
            showAlert("خطا", "رمز عبور و تکرار آن مطابقت ندارند!", Alert.AlertType.WARNING);
            txtPassword.clear();
            txtConfirmPassword.clear();
            return;
        }

        double initialAmount;
        try {
            initialAmount = Double.parseDouble(txtInitialAmount.getText());
            if (initialAmount < 0) {
                showAlert("خطا", "موجودی اولیه نمی‌تواند منفی باشد!", Alert.AlertType.WARNING);
                return;
            }
        } catch (NumberFormatException e) {
            showAlert("خطا", "لطفاً موجودی اولیه را به صورت عدد وارد کنید!", Alert.AlertType.WARNING);
            return;
        }

        Person newPerson = new Person();
        newPerson.setFirstname(txtFirstname.getText());
        newPerson.setLastname(txtLastname.getText());
        newPerson.setId(txtID.getText());
        newPerson.setPhonenumber(txtPhonenumber.getText());
        newPerson.setPassword(txtPassword.getText());
        newPerson.setInitialAmount(initialAmount);
        newPerson.setAccountNumber(Person.generateAccountNumber());

        Database.createClientsTable();  // اطمینان از وجود جدول
        boolean saved = Database.insertClient(newPerson);

        if (saved) {
            showAlert("موفقیت", "ثبت نام با موفقیت انجام شد!\nشماره حساب شما: " + newPerson.getAccountNumber(), Alert.AlertType.INFORMATION);
            goToLoginPage();
        } else {
            showAlert("خطا", "مشکل در ذخیره اطلاعات. ممکن است کد ملی تکراری باشد!", Alert.AlertType.ERROR);
        }
    }

    @FXML
    void pressBtnCancel(ActionEvent event) throws IOException {
        goToLoginPage();
    }

    private void goToLoginPage() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("LoginPage.fxml"));
            AnchorPane root = loader.load();
            Stage stage = (Stage) btnCancel.getScene().getWindow();
            stage.setScene(new Scene(root, 800, 600));
            stage.setTitle("پروژه بانک - صفحه ورود");
        } catch (IOException e) {
            e.printStackTrace();
            showAlert("خطا", "مشکل در بازگشت به صفحه ورود!", Alert.AlertType.ERROR);
        }
    }

    private void showAlert(String title, String message, Alert.AlertType type) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
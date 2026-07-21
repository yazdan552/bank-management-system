package com.example.bank;

import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.util.List;

public class Transactions {

    @FXML
    private Label lblAccountNum;

    @FXML
    private TextField txtDepositAmount;

    @FXML
    private Button btnDeposit;

    @FXML
    private Label lblDepositResult;

    @FXML
    private TextField txtWithdrawAmount;

    @FXML
    private Button btnWithdraw;

    @FXML
    private Label lblWithdrawResult;

    @FXML
    private TextField txtDesAccNum;

    @FXML
    private TextField txtTransferAmount;

    @FXML
    private Button btnTransfer;

    @FXML
    private Label lblTransferResult;

    @FXML
    private Button btnTransactions;

    @FXML
    private ListView<String> LVTransactions;

    @FXML
    private Button btnExit;

    private String currentAccountNumber;
    private double currentBalance;

    private ObservableList<String> observableTransactions = FXCollections.observableArrayList();

    public void setCurrentUser(String accountNumber, double balance) {
        this.currentAccountNumber = accountNumber;
        this.currentBalance = balance;
        lblAccountNum.setText(currentAccountNumber);
        loadTransactionsFromDatabase();
    }

    @FXML
    public void initialize() {
        if (currentAccountNumber == null) {
            currentAccountNumber = "IR17184567891230547";
            currentBalance = 5000000;
        }
        lblAccountNum.setText(currentAccountNumber);
        loadTransactionsFromDatabase();
    }

    private void loadTransactionsFromDatabase() {
        observableTransactions.clear();
        Database.createTransactionsTable();
        List<Transaction> transactions = Database.getTransactionsByAccount(currentAccountNumber);

        if (transactions.isEmpty()) {
            observableTransactions.add("📭 هیچ تراکنشی یافت نشد.");
        } else {
            for (Transaction t : transactions) {
                String display = t.getDate() + " - " + getTypeInPersian(t.getType()) +
                        " - " + String.format("%,.0f", t.getAmount()) + " تومان";
                if (t.getToAccount() != null && !t.getToAccount().isEmpty()) {
                    display += " به حساب " + t.getToAccount();
                }
                observableTransactions.add(display);
            }
        }
        LVTransactions.setItems(observableTransactions);
    }

    private String getTypeInPersian(String type) {
        switch (type) {
            case "deposit": return "واریز";
            case "withdraw": return "برداشت";
            case "transfer": return "انتقال";
            default: return type;
        }
    }

    @FXML
    void pressBtnDeposit(ActionEvent event) {
        String amountText = txtDepositAmount.getText().trim();

        if (amountText.isEmpty()) {
            lblDepositResult.setText("❌ لطفاً مبلغ را وارد کنید!");
            return;
        }

        try {
            double amount = Double.parseDouble(amountText);
            if (amount <= 0) {
                lblDepositResult.setText("❌ مبلغ باید بزرگتر از صفر باشد!");
                return;
            }

            double newBalance = currentBalance + amount;
            boolean balanceUpdated = Database.updateBalance(currentAccountNumber, newBalance);

            if (!balanceUpdated) {
                lblDepositResult.setText("❌ خطا در بروزرسانی موجودی!");
                return;
            }

            Transaction transaction = new Transaction(currentAccountNumber, null, amount, "deposit");
            boolean transactionSaved = Database.insertTransaction(transaction);

            if (!transactionSaved) {
                lblDepositResult.setText("❌ خطا در ذخیره تراکنش!");
                return;
            }

            currentBalance = newBalance;
            lblDepositResult.setText("✅ واریز " + String.format("%,.0f", amount) + " تومان با موفقیت انجام شد!");
            txtDepositAmount.clear();

            loadTransactionsFromDatabase();

        } catch (NumberFormatException e) {
            lblDepositResult.setText("❌ لطفاً مبلغ را به صورت عدد وارد کنید!");
        }
    }

    @FXML
    void pressBtnWithdraw(ActionEvent event) {
        String amountText = txtWithdrawAmount.getText().trim();

        if (amountText.isEmpty()) {
            lblWithdrawResult.setText("❌ لطفاً مبلغ را وارد کنید!");
            return;
        }

        try {
            double amount = Double.parseDouble(amountText);
            if (amount <= 0) {
                lblWithdrawResult.setText("❌ مبلغ باید بزرگتر از صفر باشد!");
                return;
            }

            if (amount > currentBalance) {
                lblWithdrawResult.setText("❌ موجودی کافی نیست! موجودی فعلی: " +
                        String.format("%,.0f", currentBalance) + " تومان");
                return;
            }

            double newBalance = currentBalance - amount;
            boolean balanceUpdated = Database.updateBalance(currentAccountNumber, newBalance);

            if (!balanceUpdated) {
                lblWithdrawResult.setText("❌ خطا در بروزرسانی موجودی!");
                return;
            }

            Transaction transaction = new Transaction(currentAccountNumber, null, amount, "withdraw");
            boolean transactionSaved = Database.insertTransaction(transaction);

            if (!transactionSaved) {
                lblWithdrawResult.setText("❌ خطا در ذخیره تراکنش!");
                return;
            }

            currentBalance = newBalance;
            lblWithdrawResult.setText("✅ برداشت " + String.format("%,.0f", amount) + " تومان با موفقیت انجام شد!");
            txtWithdrawAmount.clear();

            loadTransactionsFromDatabase();

        } catch (NumberFormatException e) {
            lblWithdrawResult.setText("❌ لطفاً مبلغ را به صورت عدد وارد کنید!");
        }
    }

    @FXML
    void pressBtnTransfer(ActionEvent event) {
        String destAccount = txtDesAccNum.getText().trim();
        String amountText = txtTransferAmount.getText().trim();

        if (destAccount.isEmpty() || amountText.isEmpty()) {
            lblTransferResult.setText("❌ لطفاً همه فیلدها را پر کنید!");
            return;
        }

        if (destAccount.equals(currentAccountNumber)) {
            lblTransferResult.setText("❌ نمی‌توانید به حساب خودتان انتقال دهید!");
            txtDesAccNum.clear();
            txtTransferAmount.clear();
            return;
        }

        try {
            double amount = Double.parseDouble(amountText);
            if (amount <= 0) {
                lblTransferResult.setText("❌ مبلغ باید بزرگتر از صفر باشد!");
                return;
            }

            if (amount > currentBalance) {
                lblTransferResult.setText("❌ موجودی کافی نیست! موجودی فعلی: " +
                        String.format("%,.0f", currentBalance) + " تومان");
                return;
            }

            double destBalance = Database.getBalance(destAccount);
            if (destBalance == -1) {
                lblTransferResult.setText("❌ شماره حساب مقصد یافت نشد!");
                txtDesAccNum.clear();
                txtTransferAmount.clear();
                return;
            }

            double newSrcBalance = currentBalance - amount;
            boolean srcUpdated = Database.updateBalance(currentAccountNumber, newSrcBalance);

            if (!srcUpdated) {
                lblTransferResult.setText("❌ خطا در بروزرسانی موجودی مبدأ!");
                return;
            }

            double newDestBalance = destBalance + amount;
            boolean destUpdated = Database.updateBalance(destAccount, newDestBalance);

            if (!destUpdated) {
                Database.updateBalance(currentAccountNumber, currentBalance);
                lblTransferResult.setText("❌ خطا در بروزرسانی موجودی مقصد!");
                return;
            }

            Transaction transaction = new Transaction(currentAccountNumber, destAccount, amount, "transfer");
            boolean transactionSaved = Database.insertTransaction(transaction);

            if (!transactionSaved) {
                lblTransferResult.setText("❌ خطا در ذخیره تراکنش!");
                return;
            }

            currentBalance = newSrcBalance;
            lblTransferResult.setText("✅ انتقال " + String.format("%,.0f", amount) +
                    " تومان به حساب " + destAccount + " با موفقیت انجام شد!");
            txtDesAccNum.clear();
            txtTransferAmount.clear();

            loadTransactionsFromDatabase();

        } catch (NumberFormatException e) {
            lblTransferResult.setText("❌ لطفاً مبلغ را به صورت عدد وارد کنید!");
        }
    }

    @FXML
    void pressBtnTransactions(ActionEvent event) {
        loadTransactionsFromDatabase();
    }

    @FXML
    void pressBtnExit(ActionEvent event) {
        Platform.exit();
    }

    private void showAlert(String title, String message, Alert.AlertType type) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
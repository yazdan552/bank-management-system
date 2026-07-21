package com.example.bank;

import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;

import java.util.List;

public class ManagerPage {

    @FXML
    private Button btnExit;

    @FXML
    private Button btnClientInfo;

    @FXML
    private Button btnAllTransactions;

    @FXML
    private ListView<String> LVClientInfo;

    @FXML
    private ListView<String> LVAllTransactions;

    private ObservableList<String> clientInfoList = FXCollections.observableArrayList();
    private ObservableList<String> allTransactionsList = FXCollections.observableArrayList();

    @FXML
    void pressBtnClientInfo(ActionEvent event) {
        LVAllTransactions.setVisible(false);

        clientInfoList.clear();


        Database.createClientsTable();
        List<Person> clients = Database.getAllClients();

        if (clients.isEmpty()) {
            clientInfoList.add("📭 هیچ مشتری در سیستم ثبت نشده است.");
        } else {
            for (Person p : clients) {
                String info = "👤 " + p.getFirstname() + " " + p.getLastname() +
                        " | کد ملی: " + p.getId() +
                        " | شماره حساب: " + p.getAccountNumber() +
                        " | موجودی: " + String.format("%,.0f", p.getInitialAmount()) + " تومان";
                clientInfoList.add(info);
            }
        }

        LVClientInfo.setItems(clientInfoList);
        LVClientInfo.setVisible(true);
    }

    @FXML
    void pressBtnAllTransactions(ActionEvent event) {
        LVClientInfo.setVisible(false);

        allTransactionsList.clear();

        Database.createTransactionsTable();
        List<Transaction> transactions = Database.getAllTransactions();

        if (transactions.isEmpty()) {
            allTransactionsList.add("📭 هیچ تراکنشی در سیستم ثبت نشده است.");
        } else {
            for (Transaction t : transactions) {
                String info = "📅 " + t.getDate() +
                        " - " + getTypeInPersian(t.getType()) +
                        " - " + String.format("%,.0f", t.getAmount()) + " تومان" +
                        " | از: " + t.getFromAccount();

                if (t.getToAccount() != null && !t.getToAccount().isEmpty()) {
                    info += " | به: " + t.getToAccount();
                }
                allTransactionsList.add(info);
            }
        }

        LVAllTransactions.setItems(allTransactionsList);
        LVAllTransactions.setVisible(true);
    }

    @FXML
    void pressBtnExit(ActionEvent event) {
        Platform.exit();
    }

    private String getTypeInPersian(String type) {
        switch (type) {
            case "deposit": return "واریز";
            case "withdraw": return "برداشت";
            case "transfer": return "انتقال";
            default: return type;
        }
    }
}
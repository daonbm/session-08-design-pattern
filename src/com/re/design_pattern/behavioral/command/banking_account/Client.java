package com.re.design_pattern.behavioral.command.banking_account;

public class Client {

    public static void main(String[] args) {
        Account account = new Account("Teo");

        Command open = new OpenAccount(account);
        Command close = new CloseAccount(account);

        BankApp bankApp = new BankApp(open, close);

        bankApp.clickOpenAccount();
        bankApp.clickCloseAccount();
    }
}
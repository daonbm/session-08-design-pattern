package com.re.design_pattern.creational.singleton;

import java.util.List;

public class CustomerManagement {

    public static void main(String[] args) {
        CustomerManagementMenu customerMenu = CustomerManagementMenu.getInstance();
        List<Customer> customers = customerMenu.customers;
        for (Customer customer : customers) {
            System.out.println(customer);
        }
    }
}

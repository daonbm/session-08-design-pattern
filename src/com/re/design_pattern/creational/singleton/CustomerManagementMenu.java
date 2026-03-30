package com.re.design_pattern.creational.singleton;

import java.util.ArrayList;
import java.util.List;

public class CustomerManagementMenu {
    private static CustomerManagementMenu customerManagementMenu = null;

    public List<Customer> customers;

    private CustomerManagementMenu() {
        customers = new ArrayList<>();
        customers.add(new Customer(1, "Ty"));
        customers.add(new Customer(2, "Teo"));
        customers.add(new Customer(3, "To"));
    }

    public static CustomerManagementMenu getInstance() {
        if (customerManagementMenu == null) {
            customerManagementMenu = new CustomerManagementMenu();
        }
        return customerManagementMenu;
    }
}

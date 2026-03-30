package com.re.design_pattern.structural.facade;

public class Client {

    // As you see, from client side only use
    // one method can buy product in spite of
    // system have many difference processing services.
    // If we don't have Facade, client will not know services
    // what services can by a product. When we have new service
    // it will be difficult to change code, client also be affected
    public static void main(String[] args) {
        ShopFacade.getInstance().buyProductByCashWithFreeShipping("long@gmail.com");
        ShopFacade.getInstance().buyProductByPaypalWithStandardShipping("long@gmail.com", "090.898.1234");
    }
}

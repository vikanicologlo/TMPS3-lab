package src;

import src.utilities.CoffeeShopFacade;
import src.utilities.ConsoleInput;

public class Main {
    public static void main(String[] args) {
        CoffeeShopFacade coffeeShop = new CoffeeShopFacade(new ConsoleInput());
        coffeeShop.startShop();
    }
}
package src.utilities;

import src.domain.models.*;
import src.domain.factories.*;
import src.domain.decorators.*;
import java.util.ArrayList;
import java.util.List;
import src.utilities.behaviors.command.*;
import src.utilities.behaviors.observer.OrderEventPublisher;

public class CoffeeShopFacade {
    private final ConsoleUI ui;
    private final OrderManager orderManager;
    private final PaymentProcessor paymentProcessor;
    private final CoffeeLogger logger;
    private final List<Coffee> tempOrders;
    private final OrderInvoker invoker;
    private final OrderEventPublisher events;

    public CoffeeShopFacade(InputProvider input) {
        this.ui = new ConsoleUI(input);
        this.orderManager = new OrderManager();
        this.paymentProcessor = new PaymentProcessor();
        this.logger = new CoffeeLogger();
        this.tempOrders = new ArrayList<>();
        this.invoker = new OrderInvoker();
        this.events = new OrderEventPublisher();
        // Подписываем логгер на события заказа (Observer)
        this.events.subscribe(this.logger);
    }

    public void startShop() {
        System.out.println("Welcome to our coffee shop! ☕️");
        displayMenu();
        boolean more = true;

        while (more) {
            Coffee coffee = makeOrder();
            tempOrders.add(coffee);
            more = ui.askYesNo("Would you like something else?");
        }

        processAllOrders();
        System.out.println("\nThanks for visiting us! 😊");
    }

    private Coffee makeOrder() {
        int menuChoice = ui.askMenuType();
        BaristaCreator barista;
        DrinkType type;

        switch (menuChoice) {
            case 1:
                barista = new ClassicBarista();
                type = ui.askClassicDrinkType();
                break;
            case 2:
                barista = new SeasonalBarista();
                type = ui.askSeasonalDrinkType();
                break;
            case 3:
                barista = new CustomBarista();
                type = DrinkType.CUSTOM;
                break;
            default:
                throw new IllegalArgumentException("Wrong choice");
        }

        Coffee coffee = barista.takeOrder(type, ui);
        return applyAddons(coffee);
    }

    private Coffee applyAddons(Coffee coffee) {
        int choice = ui.askAddons();
        switch (choice) {
            case 0: return coffee;
            case 1: return new CinnamonDecorator(coffee);
            case 2: return new ChocolateDecorator(coffee);
            case 3: return new ExtraShotDecorator(coffee);
            case 4: return new WhippedCreamDecorator(coffee);
            default: return coffee;
        }
    }

    private void processAllOrders() {
        double totalPrice = 0;
        for (Coffee coffee : tempOrders) {
            totalPrice += coffee.getPrice();
        }

        if (paymentProcessor.processPayment(totalPrice, ui)) {
            for (Coffee coffee : tempOrders) {
                // Используем Adapter Pattern для получения адаптированной цены
                double adaptedPrice = paymentProcessor.adaptCoffeePrice(coffee);
                System.out.println("  [Adapter] Legacy price for " + coffee.getName() + ": " + adaptedPrice);

                // Command: добавление заказа и приготовление напитка
                invoker.addCommand(new AddOrderCommand(orderManager, coffee));
                invoker.addCommand(new BrewCoffeeCommand(coffee));

                // Observer: уведомляем о новых событиях
                events.notifyOrderAdded(coffee, coffee.getPrice());
                // brew будет логироваться после выполнения команд
            }
            invoker.runAll();
            // После выполнения команд уведомим о приготовлении
            for (Coffee coffee : tempOrders) {
                events.notifyOrderBrewed(coffee);
            }
            // Показываем итоговый отчет по всем заказам
            orderManager.printOrdersSummary();
        }
    }

    private void displayMenu() {
        System.out.println("\n========== MENU ==========");
        System.out.println("\n🔷 CLASSIC MENU:");
        System.out.println("   • Americano ............................ $2.50");
        System.out.println("   • Cappuccino ........................... $3.50");
        System.out.println("   • Syrup Cappuccino ..................... $4.00");

        System.out.println("\n🔶 SEASONAL MENU:");
        System.out.println("   • Pumpkin Spice Latte .................. $4.50");
        System.out.println("   • Raf .................................. $4.00");

        System.out.println("\n🟡 CUSTOM MENU:");
        System.out.println("   • Build Your Own ...................... $3.50");

        System.out.println("\n⭐ EXTRAS:");
        System.out.println("   • Cinnamon ............................ +$0.50");
        System.out.println("   • Chocolate ........................... +$0.75");
        System.out.println("   • Extra Shot .......................... +$0.60");
        System.out.println("   • Whipped Cream ....................... +$0.55");

        System.out.println("\n==========================\n");
    }
}
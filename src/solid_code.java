// Author: Aneeqa
// SOLID Principles Example - Café Ordering System

// 1. Single Responsibility Principle (SRP)
class Coffee {
    private String type;
    private double price;

    public Coffee(String type, double price) {
        this.type = type;
        this.price = price;
    }

    public String getType() { return type; }
    public double getPrice() { return price; }
}

class ReceiptPrinter {
    public void printReceipt(Coffee coffee) {
        System.out.println("Receipt for: " + coffee.getType());
        System.out.println("Total: Rs. " + coffee.getPrice());
    }
}

// 2. Open/Closed Principle (OCP)
abstract class Payment {
    public abstract void pay(double amount);
}

class CashPayment extends Payment {
    public void pay(double amount) {
        System.out.println("Paid Rs. " + amount + " in cash.");
    }
}

class CardPayment extends Payment {
    public void pay(double amount) {
        System.out.println("Paid Rs. " + amount + " using card.");
    }
}

// 3. Liskov Substitution Principle (LSP)
class Delivery {
    public void deliver(String item) {
        System.out.println("Delivering " + item + " normally.");
    }
}

class QuickDelivery extends Delivery {
    @Override
    public void deliver(String item) {
        System.out.println("Delivering " + item + " quickly!");
    }
}

// 4. Interface Segregation Principle (ISP)
interface Orderable {
    void placeOrder();
}

interface Cancelable {
    void cancelOrder();
}

class OnlineCoffeeOrder implements Orderable, Cancelable {
    public void placeOrder() { System.out.println("Coffee order placed online."); }
    public void cancelOrder() { System.out.println("Coffee order cancelled."); }
}

// 5. Dependency Inversion Principle (DIP)
interface Notifier {
    void notifyUser(String message);
}

class EmailNotifier implements Notifier {
    public void notifyUser(String message) {
        System.out.println("Email: " + message);
    }
}

class SMSNotifier implements Notifier {
    public void notifyUser(String message) {
        System.out.println("SMS: " + message);
    }
}

class OrderManager {
    private Notifier notifier;
    public OrderManager(Notifier notifier) { this.notifier = notifier; }
    public void completeOrder(String item) {
        notifier.notifyUser("Your coffee order for " + item + " is ready!");
    }
}

// MAIN CLASS
public class solid_code {
    public static void main(String[] args) {
        System.out.println("SOLID Principles Demo - Café System");

        // SRP
        Coffee coffee = new Coffee("Cappuccino", 450);
        ReceiptPrinter printer = new ReceiptPrinter();
        printer.printReceipt(coffee);

        // OCP
        Payment payment = new CardPayment();
        payment.pay(coffee.getPrice());

        // LSP
        Delivery delivery = new QuickDelivery();
        delivery.deliver(coffee.getType());

        // ISP
        OnlineCoffeeOrder order = new OnlineCoffeeOrder();
        order.placeOrder();
        order.cancelOrder();

        // DIP
        Notifier notifier = new SMSNotifier();
        OrderManager manager = new OrderManager(notifier);
        manager.completeOrder(coffee.getType());

        System.out.println("End of SOLID demo.");
    }
}
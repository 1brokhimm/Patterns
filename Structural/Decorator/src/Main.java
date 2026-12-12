
import Component.Order;
import ConcreteComponent.BasicOrder;
import ConcreteDecorator.GiftWrapDecorator;
import ConcreteDecorator.ExpressDeliveryDecorator;

public class Main {

    public static void main(String[] args) {


        Order order = new BasicOrder();

        System.out.println("Basic Order:");
        System.out.println(order.getDescription());
        System.out.println("Price: " + order.getPrice() + " so'm");


        order = new GiftWrapDecorator(order);


        order = new ExpressDeliveryDecorator(order);


        System.out.println("\nFinal Order:");
        System.out.println(order.getDescription());
        System.out.println("Total Price: " + order.getPrice() + " so'm");
    }
}

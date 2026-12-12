
package ConcreteDecorator;

import Decorator.OrderDecorator;
import Component.Order;

public class ExpressDeliveryDecorator extends OrderDecorator {

    public ExpressDeliveryDecorator(Order order) {
        super(order);
    }

    @Override
    public String getDescription() {
        return order.getDescription() + " + Tezkor yetkazib berish";
    }

    @Override
    public double getPrice() {
        return order.getPrice() + 30000;
    }
}

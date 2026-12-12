
package ConcreteDecorator;

import Decorator.OrderDecorator;
import Component.Order;

public class GiftWrapDecorator extends OrderDecorator {

    public GiftWrapDecorator(Order order) {
        super(order);
    }

    @Override
    public String getDescription() {
        return order.getDescription() + " + Sovg'a qadoqlash";
    }

    @Override
    public double getPrice() {
        return order.getPrice() + 20000;
    }
}

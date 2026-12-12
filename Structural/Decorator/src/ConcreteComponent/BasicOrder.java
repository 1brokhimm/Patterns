
package ConcreteComponent;

import Component.Order;

public class BasicOrder implements Order {

    @Override
    public String getDescription() {
        return "Oddiy buyurtma";
    }

    @Override
    public double getPrice() {
        return 100000;
    }
}

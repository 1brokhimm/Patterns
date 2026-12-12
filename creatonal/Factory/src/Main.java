
interface Product {
  void produce();
}

class Phone implements Product {
  @Override
  public void produce() {
    System.out.println("Producing a new phone");
  }
}

class Laptop implements Product {
  @Override
  public void produce() {
    System.out.println("Producing a new laptop");
  }
}

interface Factory {
  Product createProduct();
}

class PhoneFactory implements Factory {
  @Override
  public Product createProduct() {
    return new Phone();
  }
}

class LaptopFactory implements Factory {
  @Override
  public Product createProduct() {
    return new Laptop();
  }
}

public class Main {
  public static void main(String[] args) {

    Factory factory = new PhoneFactory();
    Product phone = factory.createProduct();

    factory = new LaptopFactory();
    Product laptop = factory.createProduct();

    phone.produce();
    laptop.produce();
  }
}

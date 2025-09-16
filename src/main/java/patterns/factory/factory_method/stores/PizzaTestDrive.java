package patterns.factory.factory_method.stores;

import patterns.factory.simple_factory.model.AbstractPizza;
import patterns.factory.simple_factory.model.PizzaType;

public class PizzaTestDrive {

    public static void main(String[] args) {
        PizzaStore yoPizzaStore = new YoPizzaStore();
        PizzaStore kazanPizzaStore = new KazanPizzaStore();

        AbstractPizza pizza = yoPizzaStore.orderPizza(PizzaType.PODCOGOL.getType());
        System.out.println("Юра заказал пиццу " + pizza);

        pizza = kazanPizzaStore.orderPizza(PizzaType.CHACK_CHACK.getType());
        System.out.println("Руслан заказал пиццу " + pizza);
    }
}

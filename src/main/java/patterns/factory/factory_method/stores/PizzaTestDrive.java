package patterns.factory.factory_method.stores;

import patterns.factory.factory_method.model.AbstractPizza;
import patterns.factory.factory_method.model.PizzaType;

public class PizzaTestDrive {

    public static void main(String[] args) {
        AbstractPizzaStore yoPizzaStore = new YoPizzaStore();
        AbstractPizzaStore kazanPizzaStore = new KazanPizzaStore();

        AbstractPizza pizza = yoPizzaStore.orderPizza(PizzaType.CHEESE.getType());
        System.out.printf("Юра заказал пиццу [%s]\n", pizza);

        pizza = kazanPizzaStore.orderPizza(PizzaType.CHEESE.getType());
        System.out.printf("Руслан заказал пиццу [%s]\n", pizza);
    }
}

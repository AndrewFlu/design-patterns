package patterns.factory.factory_method.model;

public class KazanHamAndCheesePizza extends AbstractPizza {

    public KazanHamAndCheesePizza() {
        name = "Пицца с ветчиной и сыром в казанском стиле";
        dough = "Тоноке тесто";
        sauce = "Кетчуп томатный не острый";

        toppings.add("Ветчина из говядины халяль");
        toppings.add("Сыр козий");
    }
}

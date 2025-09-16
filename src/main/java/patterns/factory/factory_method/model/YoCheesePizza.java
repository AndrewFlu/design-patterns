package patterns.factory.factory_method.model;

public class YoCheesePizza extends AbstractPizza {

    public YoCheesePizza() {
        name = "Сырная пицца в йошкар-олинском стиле";
        dough = "Толстое непропечённое тесто";
        sauce = "Майонез";

        toppings.add("Сернурский российский сыр");
        toppings.add("Сернурская рикотта");
        toppings.add("Сернурский халумис");
    }
}

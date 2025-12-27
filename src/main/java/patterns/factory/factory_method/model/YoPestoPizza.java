package patterns.factory.factory_method.model;

public class YoPestoPizza extends AbstractPizza {

    public YoPestoPizza() {
        name = "Пицца Песто в йошкар-олинском стиле";
        dough = "Толстое подгорелое тесто";
        sauce = "Соус Песто";

        toppings.add("Сыр сернурский Король севера");
        toppings.add("Томаты");
        toppings.add("Сыр сернурская риккота");
    }
}

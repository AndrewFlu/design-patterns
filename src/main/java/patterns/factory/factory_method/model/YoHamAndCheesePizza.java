package patterns.factory.factory_method.model;

public class YoHamAndCheesePizza extends AbstractPizza {

    public YoHamAndCheesePizza() {
        name = "Пицца Ветчина с сыром в йошкар-олинском стиле";
        dough = "Толстое непропечённое тесто";
        sauce = "Майонез+кетчуп";

        toppings.add("Ветчина йошкар-олинская");
        toppings.add("Сыр сернурский Российский");
    }
}

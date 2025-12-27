package patterns.factory.factory_method.model;

public class YoPodcogolPizza extends AbstractPizza {

    public YoPodcogolPizza() {
        name = "Пицца Подкоголь";
        dough = "Тонкое плотное тесто";
        sauce = "Сметана";

        toppings.add("Фарш свинина-говядина");
    }
}

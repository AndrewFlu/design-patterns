package patterns.factory.factory_method.model;

public class KazanChackChackPizza extends AbstractPizza {

    public KazanChackChackPizza() {
        name = "Казанская пицца 'Чак-чак'";
        dough = "Тонкое хрустящее тесто";
        sauce = "Медовый соус";
        
        toppings.add("Воздушные шарики из теста");
    }
}
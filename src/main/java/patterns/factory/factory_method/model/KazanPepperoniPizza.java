package patterns.factory.factory_method.model;

public class KazanPepperoniPizza extends AbstractPizza {

    public KazanPepperoniPizza() {
        name = "Пицца Пепперони в казанском стиле";
        dough = "Тонкое тесто";
        sauce = "Томатный кетчуп";

        toppings.add("Говядина полукопчёная");
        toppings.add("Говядина вяленая");
    }
}

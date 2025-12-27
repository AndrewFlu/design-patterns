package patterns.factory.factory_method.model;

public class KazanPestoPizza extends AbstractPizza{

    public KazanPestoPizza() {
        name = "Пицца Песто в казанском стиле";
        dough = "Тонкое тесто";
        sauce = "Соус Песто";

        toppings.add("Сыр Греческий");
        toppings.add("Томаты Черри");
        toppings.add("Оливковое масло");
        toppings.add("Кусочки куриной грудки");
    }
}

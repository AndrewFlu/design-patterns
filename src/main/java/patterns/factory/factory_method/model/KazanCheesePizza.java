package patterns.factory.factory_method.model;

public class KazanCheesePizza extends AbstractPizza{

    public KazanCheesePizza() {
        name = "Сырная пицца в казанском стиле";
        dough = "Тонкое тесто с румяной корочкой";
        sauce = "Сырный соус";

        toppings.add("Сыр Пармезан");
        toppings.add("Сыр Дор-Блю");
        toppings.add("Сыр Чеддер");
        toppings.add("Сыр Король севера");
    }
}

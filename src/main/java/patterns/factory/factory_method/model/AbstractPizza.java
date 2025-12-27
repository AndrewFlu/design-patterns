package patterns.factory.factory_method.model;

import java.util.ArrayList;

public abstract class AbstractPizza {

    protected String name;
    protected String dough;
    protected String sauce;
    protected ArrayList<String> toppings = new ArrayList<>();

    public String getName() {
        return name;
    }

    public void prepare() {
        System.out.printf("Подготовка пиццы [%s]\n", name);
        System.out.println("Замес теста: " + dough);
        System.out.println("Добавление соуса: " + sauce);
        System.out.println("Добавление начинки: ");
        for (String topping : toppings)
            System.out.println("    " + topping);
    }

    public void bake() {
        System.out.println("Выпекать 25 минут при температуре 180° C");
    }

    public void cut() {
        System.out.println("Нарезать пиццу на диагональные части");
        ;
    }

    public void box() {
        System.out.println("Упаковать в фирменную упаковку DoDo-пиццы");
    }

    @Override
    public String toString() {
        return getName();
    }
}

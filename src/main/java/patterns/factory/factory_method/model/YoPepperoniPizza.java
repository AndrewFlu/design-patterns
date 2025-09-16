package patterns.factory.factory_method.model;

public class YoPepperoniPizza extends AbstractPizza {

    public YoPepperoniPizza() {
        name = "Пицца Пепперони в йошкар-олинском стиле";
        dough = "Толстое пресное тесто";
        sauce = "Масло подсолнечное";

        toppings.add("Колбаса полукопчёная йошкар-олинская");
    }
}

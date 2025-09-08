import model.Apple;
import model.Food;
import model.Meat;
import service.ShoppingCart;

public class Main {
    public static void main(String[] args) {
        Meat meat = new Meat(5, 100);
        Apple redApples = new Apple(10,50, "red");
        Apple greenApples = new Apple(8, 60, "green");

        Food[] products = {meat, redApples, greenApples};

        ShoppingCart cart = new ShoppingCart(products);

        System.out.println("Общая сумма без скидки: " + cart.getTotalPrice());
        System.out.println("Общая сумма со скидкой: " + cart.getTotalPriceAfterDiscount());
        System.out.println("Сумма вегетарианских продуктов без скидки: " + cart.getTotalPriceOfVegetarian());
    }
}

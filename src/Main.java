import model.*;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args){
        List<Product> menu = new ArrayList<>();
        menu.add(new Drink(1, "Espresso", 9.0));
        menu.add(new Drink(2, "Cappuccino",14.0, Size.LARGE, true));

        for(Product p : menu){
            System.out.println(p);
        }
    }
}

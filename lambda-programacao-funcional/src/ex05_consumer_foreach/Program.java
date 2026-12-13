package ex05_consumer_foreach;

import ex05_consumer_foreach.entities.Product;
import ex05_consumer_foreach.util.PriceUpdate;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.function.Consumer;

/** Consumer (exemplo com forEach): aumentar o preço dos produtos em 10%. */
public class Program {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);

        // 1) Implementação da interface
        List<Product> list = newList();
        list.forEach(new PriceUpdate());
        print("1) Implementação da interface", list);

        // 2) Reference method com método estático
        list = newList();
        list.forEach(Product::staticPriceUpdate);
        print("2) Method reference estático", list);

        // 3) Reference method com método não estático
        list = newList();
        list.forEach(Product::nonStaticPriceUpdate);
        print("3) Method reference não estático", list);

        // 4) Expressão lambda declarada
        double factor = 1.1;
        Consumer<Product> cons = p -> p.setPrice(p.getPrice() * factor);
        list = newList();
        list.forEach(cons);
        print("4) Lambda declarada", list);

        // 5) Expressão lambda inline
        list = newList();
        list.forEach(p -> p.setPrice(p.getPrice() * 1.1));
        print("5) Lambda inline", list);

        // forEach também aceita method reference para imprimir
        System.out.println("System.out::println:");
        list.forEach(System.out::println);
    }

    private static List<Product> newList() {
        List<Product> list = new ArrayList<>();
        list.add(new Product("Tv", 900.00));
        list.add(new Product("Mouse", 50.00));
        list.add(new Product("Tablet", 350.50));
        list.add(new Product("HD Case", 80.90));
        return list;
    }

    private static void print(String title, List<Product> list) {
        System.out.println(title + ":");
        list.forEach(p -> System.out.println("  " + p));
    }
}

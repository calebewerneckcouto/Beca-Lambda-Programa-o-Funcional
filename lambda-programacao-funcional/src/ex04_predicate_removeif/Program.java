package ex04_predicate_removeif;

import ex04_predicate_removeif.entities.Product;
import ex04_predicate_removeif.util.ProductPredicate;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.function.Predicate;

/**
 * Predicate (exemplo com removeIf): remover os produtos com preço mínimo de 100.
 * Cada versão é aplicada numa lista nova para comparar os resultados.
 */
public class Program {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);

        // 1) Implementação da interface
        List<Product> list = newList();
        list.removeIf(new ProductPredicate());
        print("1) Implementação da interface", list);

        // 2) Reference method com método estático
        list = newList();
        list.removeIf(Product::staticProductPredicate);
        print("2) Method reference estático", list);

        // 3) Reference method com método não estático
        list = newList();
        list.removeIf(Product::nonStaticProductPredicate);
        print("3) Method reference não estático", list);

        // 4) Expressão lambda declarada
        double min = 100.0;
        Predicate<Product> pred = p -> p.getPrice() >= min;
        list = newList();
        list.removeIf(pred);
        print("4) Lambda declarada", list);

        // 5) Expressão lambda inline
        list = newList();
        list.removeIf(p -> p.getPrice() >= 100.0);
        print("5) Lambda inline", list);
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

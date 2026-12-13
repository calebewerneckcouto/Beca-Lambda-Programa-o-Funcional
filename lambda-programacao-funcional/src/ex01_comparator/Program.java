package ex01_comparator;

import ex01_comparator.entities.Product;
import ex01_comparator.util.MyComparator;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;

/**
 * Uma experiência com Comparator: ordenar sem a classe Product implementar Comparable,
 * usando o default method List.sort(Comparator).
 */
public class Program {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);

        List<Product> list = new ArrayList<>();
        list.add(new Product("TV", 900.00));
        list.add(new Product("notebook", 1200.00));
        list.add(new Product("Tablet", 450.00));

        // 1) Comparator objeto de classe separada
        list.sort(new MyComparator());
        print("1) Classe separada", list);

        // 2) Comparator objeto de classe anônima
        Comparator<Product> comp2 = new Comparator<Product>() {
            @Override
            public int compare(Product p1, Product p2) {
                return p1.getName().toUpperCase().compareTo(p2.getName().toUpperCase());
            }
        };
        list.sort(comp2);
        print("2) Classe anônima", list);

        // 3) Expressão lambda com chaves
        Comparator<Product> comp3 = (p1, p2) -> {
            return p1.getName().toUpperCase().compareTo(p2.getName().toUpperCase());
        };
        list.sort(comp3);
        print("3) Lambda com chaves", list);

        // 4) Expressão lambda sem chaves
        Comparator<Product> comp4 = (p1, p2) -> p1.getName().toUpperCase().compareTo(p2.getName().toUpperCase());
        list.sort(comp4);
        print("4) Lambda sem chaves", list);

        // 5) Expressão lambda "direto no argumento"
        list.sort((p1, p2) -> p1.getName().toUpperCase().compareTo(p2.getName().toUpperCase()));
        print("5) Lambda direto no argumento", list);
    }

    private static void print(String title, List<Product> list) {
        System.out.println(title + ":");
        for (Product p : list) {
            System.out.println("  " + p);
        }
    }
}

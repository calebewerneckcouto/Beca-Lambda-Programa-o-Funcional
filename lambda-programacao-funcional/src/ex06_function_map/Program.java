package ex06_function_map;

import ex06_function_map.entities.Product;
import ex06_function_map.util.UpperCaseName;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * Function (exemplo com map): nova lista com os nomes em caixa alta.
 * List -> stream: .stream()   |   stream -> List: .collect(Collectors.toList())
 */
public class Program {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);

        List<Product> list = new ArrayList<>();
        list.add(new Product("Tv", 900.00));
        list.add(new Product("Mouse", 50.00));
        list.add(new Product("Tablet", 350.50));
        list.add(new Product("HD Case", 80.90));

        // 1) Implementação da interface
        List<String> names = list.stream().map(new UpperCaseName()).collect(Collectors.toList());
        System.out.println("1) Implementação da interface: " + names);

        // 2) Reference method com método estático
        names = list.stream().map(Product::staticUpperCaseName).collect(Collectors.toList());
        System.out.println("2) Method reference estático: " + names);

        // 3) Reference method com método não estático
        names = list.stream().map(Product::nonStaticUpperCaseName).collect(Collectors.toList());
        System.out.println("3) Method reference não estático: " + names);

        // 4) Expressão lambda declarada
        Function<Product, String> func = p -> p.getName().toUpperCase();
        names = list.stream().map(func).collect(Collectors.toList());
        System.out.println("4) Lambda declarada: " + names);

        // 5) Expressão lambda inline
        names = list.stream().map(p -> p.getName().toUpperCase()).collect(Collectors.toList());
        System.out.println("5) Lambda inline: " + names);

        names.forEach(System.out::println);
    }
}

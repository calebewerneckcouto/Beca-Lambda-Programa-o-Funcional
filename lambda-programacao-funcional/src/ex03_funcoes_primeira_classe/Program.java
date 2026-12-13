package ex03_funcoes_primeira_classe;

import ex03_funcoes_primeira_classe.entities.Product;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

/**
 * Funções como objetos de primeira classe (method reference Classe::método),
 * inferência de tipos em lambdas e código conciso com stream/reduce.
 */
public class Program {

    public static int compareProducts(Product p1, Product p2) {
        return p1.getPrice().compareTo(p2.getPrice());
    }

    public static void main(String[] args) {
        Locale.setDefault(Locale.US);

        List<Product> list = new ArrayList<>();
        list.add(new Product("TV", 900.00));
        list.add(new Product("Notebook", 1200.00));
        list.add(new Product("Tablet", 450.00));

        // Method reference: a função compareProducts é passada como argumento
        list.sort(Program::compareProducts);
        System.out.println("Method reference:");
        list.forEach(System.out::println);

        // Lambda: tipos de p1 e p2 inferidos pelo compilador
        list.sort((p1, p2) -> p2.getPrice().compareTo(p1.getPrice()));
        System.out.println("Lambda (preço decrescente):");
        list.forEach(System.out::println);

        // Expressividade: imperativo vs. funcional
        List<Integer> nums = Arrays.asList(3, 4, 5, 10, 7);

        Integer sum = 0;
        for (Integer x : nums) {
            sum += x;
        }
        System.out.println("Soma (for): " + sum);

        Integer sum2 = nums.stream().reduce(0, Integer::sum);
        System.out.println("Soma (reduce): " + sum2);
    }
}

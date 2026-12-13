package ex07_funcao_como_argumento;

import ex07_funcao_como_argumento.entities.Product;
import ex07_funcao_como_argumento.services.ProductService;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/** Soma dos preços dos produtos cujo nome começa com "T" (esperado: 1250.50). */
public class Program {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);

        List<Product> list = new ArrayList<>();
        list.add(new Product("Tv", 900.00));
        list.add(new Product("Mouse", 50.00));
        list.add(new Product("Tablet", 350.50));
        list.add(new Product("HD Case", 80.90));

        ProductService ps = new ProductService();

        double sum = ps.filteredSum(list, p -> p.getName().charAt(0) == 'T');
        System.out.println("Sum = " + String.format("%.2f", sum));

        // O mesmo método serve para qualquer critério:
        double sum2 = ps.filteredSum(list, p -> p.getPrice() < 100.0);
        System.out.println("Sum (price < 100) = " + String.format("%.2f", sum2));
    }
}

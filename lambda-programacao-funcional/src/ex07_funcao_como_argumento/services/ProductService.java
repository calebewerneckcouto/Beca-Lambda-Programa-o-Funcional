package ex07_funcao_como_argumento.services;

import ex07_funcao_como_argumento.entities.Product;

import java.util.List;
import java.util.function.Predicate;

/** Método que recebe uma função (Predicate) como argumento. */
public class ProductService {

    public double filteredSum(List<Product> list, Predicate<Product> criteria) {
        double sum = 0.0;
        for (Product p : list) {
            if (criteria.test(p)) {
                sum += p.getPrice();
            }
        }
        return sum;
    }
}

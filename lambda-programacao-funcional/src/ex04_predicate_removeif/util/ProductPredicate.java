package ex04_predicate_removeif.util;

import ex04_predicate_removeif.entities.Product;

import java.util.function.Predicate;

/** Versão 1: implementação da interface Predicate. */
public class ProductPredicate implements Predicate<Product> {
    @Override
    public boolean test(Product p) {
        return p.getPrice() >= 100.0;
    }
}

package ex06_function_map.util;

import ex06_function_map.entities.Product;

import java.util.function.Function;

/** Versão 1: implementação da interface Function<T, R>. */
public class UpperCaseName implements Function<Product, String> {
    @Override
    public String apply(Product p) {
        return p.getName().toUpperCase();
    }
}

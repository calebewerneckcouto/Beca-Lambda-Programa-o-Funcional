package ex01_comparator.util;

import ex01_comparator.entities.Product;

import java.util.Comparator;

/** Versão 1: Comparator em classe separada. */
public class MyComparator implements Comparator<Product> {
    @Override
    public int compare(Product p1, Product p2) {
        return p1.getName().toUpperCase().compareTo(p2.getName().toUpperCase());
    }
}

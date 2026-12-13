package ex05_consumer_foreach.util;

import ex05_consumer_foreach.entities.Product;

import java.util.function.Consumer;

/** Versão 1: implementação da interface Consumer (gera efeito colateral, como esperado). */
public class PriceUpdate implements Consumer<Product> {
    @Override
    public void accept(Product p) {
        p.setPrice(p.getPrice() * 1.1);
    }
}

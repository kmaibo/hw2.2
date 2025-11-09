package org.skypro.skyshop.basket;

import org.skypro.skyshop.product.Product;

import java.util.ArrayList;
import java.util.List;

public class ProductBasket {
    private List<Product> basket = new ArrayList<>();

    public void addProduct(Product product) {
        basket.add(product);
    }



    public void printContent() {
        double total = 0;
        int specialCount = 0;

        for (Product product : basket) {
            System.out.println(product.toString());
            total += product.getPrice();
            if (product.isSpecial()) {
                specialCount++;
            }
        }
        System.out.println("Итого: " + total);
        System.out.println("Специальных товаров: " + specialCount);
    }

    public List<Product> removeProductsByName(String name) {
        List<Product> removed = new ArrayList<>();

        for (Product product : basket) {
            if (product.getName().equals(name)) {
                removed.add(product);
            }
        }

        basket.removeAll(removed);

        return removed;
    }
}

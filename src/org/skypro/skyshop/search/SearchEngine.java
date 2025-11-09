package org.skypro.skyshop.search;

import org.skypro.skyshop.product.Product;

import java.util.ArrayList;
import java.util.List;

public class SearchEngine {
    private  List<Product> catalog; // массив
    private int currentSize = 0;  // переменная счетчик

    public SearchEngine(int capacity) {
        this.catalog = new ArrayList<>();
    }

    public void add(Product product) {
        catalog.add(product);
    }

    public List<Product> search(String query) {
        List<Product>results = new ArrayList<>();

        for (Product prod : catalog) {
            if (prod.getName().toLowerCase().contains(query.toLowerCase())) {
                results.add(prod);
            }
        }
        return results;
    }

    private int countOccurrences(String text, String sub) {
        int count = 0;
        int index = 0;
        while ((index = text.indexOf(sub, index)) != -1) {
            count++;
            index += sub.length();
        }
        return count;
    }

}

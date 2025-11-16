package org.skypro.skyshop.search;

import org.skypro.skyshop.product.Product;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public class SearchEngine {
    private List<Product> catalog; // массив
    private int currentSize = 0;  // переменная счетчик

    public SearchEngine(int capacity) {
        this.catalog = new ArrayList<>();
    }

    public void add(Product product) {
        catalog.add(product);
    }

    public Map<String, Searchable> search(String query) {
        Map<String, Searchable> result = new TreeMap<>(); // Сортировка по ключу (имени)

        for (Searchable item : catalog) { // database — источник данных
            if (item.equals(query)) {
                result.put(item.getName(), item);
            }
        }

        return result;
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

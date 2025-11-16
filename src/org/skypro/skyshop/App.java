package org.skypro.skyshop;

import org.skypro.skyshop.basket.ProductBasket;
import org.skypro.skyshop.product.Product;
import org.skypro.skyshop.product.SimpleProduct;
import org.skypro.skyshop.search.SearchEngine;
import org.skypro.skyshop.search.Searchable;

import java.util.List;
import java.util.Map;

public class App {
    public static void main(String[] args) {
        ProductBasket basket = new ProductBasket();

        basket.addProduct(new SimpleProduct("Яблоко", 50));
        basket.addProduct(new SimpleProduct("Банан", 30));

        SearchEngine engine = new SearchEngine(5);

        // Заполняем базу данных
        engine.add(new SimpleProduct("Яблоко", 50));
        engine.add(new SimpleProduct("Банан", 30));
        engine.add(new SimpleProduct("Апельсин", 40));
        engine.add(new SimpleProduct("Ананас", 100));
        engine.add(new SimpleProduct("Арбуз", 200));

        String query = "Ан";
        Map<String, Searchable> results = engine.search(query);

        // Вывод результатов
        System.out.println("Результаты поиска по запросу '" + query + "':");

        if (results.isEmpty()) {
            System.out.println("Ничего не найдено.");
        } else {
            int counter = 1;
            for (Map.Entry<String, Searchable> entry : results.entrySet()) {
                System.out.printf("%d. %s → %s%n",
                        counter++,
                        entry.getKey(),           // имя объекта
                        entry.getValue().toString() // строковое представление объекта
                );
            }
        }
    }
}

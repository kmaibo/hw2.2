package org.skypro.skyshop;

import org.skypro.skyshop.product.SimpleProduct;
import org.skypro.skyshop.search.SearchEngine;
import org.skypro.skyshop.search.Searchable;

import java.util.TreeSet;


public class App {
    public static void main(String[] args) {
        SearchEngine searchEngine = new SearchEngine(5);

        searchEngine.add(new SimpleProduct("Laptop", 45499));
        searchEngine.add(new SimpleProduct("Laptop", 454999));

        searchEngine.add(new SimpleProduct("Smartphone", 31990));
        searchEngine.add(new SimpleProduct("Tablet", 32490));

        Article test = new Article("Как правильно выбрать ноутбук", "На какие критерии обратить внимание ...");
        searchEngine.add(test);
        searchEngine.add(new Article("Советы для пользователей смартфонов", "Совет 1: ..."));
        searchEngine.add(new Article("Планшет против Ноутбук", "Сегодня расскажем вам все за и против..."));
        searchEngine.add(new Article("Техническое обслуживание ноутбука", "В этой статье расскажем вам ..."));

        searchEngine.add(new Article("A", " А"));


        System.out.println("=== Количество элементов в поисковом движке (без дубликатов) ===");
        System.out.println(searchEngine.catalog.size());

        System.out.println();

        System.out.println("=== Результаты поиска по запросу 'ноут' (сортировка: длина имени ↓ + алфавит) ===");
        TreeSet<Searchable> results = (TreeSet<Searchable>) searchEngine.search("ноут");

        for (Searchable item : results) {
            System.out.println("- " + item.getName());
        }
        System.out.println();

        System.out.println("=== Результаты поиска по запросу 'смарт' ===");
        TreeSet<Searchable> tipResults = (TreeSet<Searchable>) searchEngine.search("смарт");

        for (Searchable item : tipResults) {
            System.out.println("- " + item.getName());
        }
        System.out.println();


    }
}

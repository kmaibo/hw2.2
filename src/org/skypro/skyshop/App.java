package org.skypro.skyshop;

import org.skypro.skyshop.basket.ProductBasket;
import org.skypro.skyshop.product.Product;
import org.skypro.skyshop.product.SimpleProduct;
import org.skypro.skyshop.search.SearchEngine;

import java.util.List;

public class App {
    public static void main(String[] args) {
        ProductBasket basket = new ProductBasket();

        basket.addProduct(new SimpleProduct("Яблоко", 50));
        basket.addProduct(new SimpleProduct("Банан", 30));

        basket.printContent();

        List<Product> removedApples = basket.removeProductsByName("Яблоко");

        System.out.println("Удалённые продукты:");
        if (removedApples.isEmpty()) {
            for (Product p : removedApples) {
                System.out.println(p);
                System.out.println("Список пуст");
            }
        } else {
                System.out.println("Список пуст");
            }


        basket.printContent();

        List<Product> removedOranges = basket.removeProductsByName("Апельсин");

        System.out.println("Попытка удалить апельсины:");
        if (removedOranges.isEmpty()) {
            System.out.println("Список пуст");
        } else {
            for (Product p : removedOranges) {
                System.out.println(p);
            }
        }

        System.out.println("Содержимое корзины после попытки удаления апельсинов:");
        basket.printContent();

        System.out.println("--- Поиск продуктов ---");
        SearchEngine searchEngine = new SearchEngine(10);

        searchEngine.add(new SimpleProduct("Яблоко красное", 60));
        searchEngine.add(new SimpleProduct("Апельсин", 80));

        List<Product> searchResults = searchEngine.search("Яблоко");

        System.out.println("Результаты поиска по запросу 'Яблоко':");
        if (searchResults.isEmpty()) {
            for (Product p : searchResults) {
                System.out.println(p);
            }
        } else {
            System.out.println("Ничего не найдено");
        }
    }
}


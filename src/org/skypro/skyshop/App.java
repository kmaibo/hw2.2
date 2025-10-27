package org.skypro.skyshop;

public class App {
    public static void main(String[] args) {
        ProductBasket bucket = new ProductBasket();

        SimpleProduct product1 = new SimpleProduct("Товар 1", 100);
        DiscountedProduct product2 = new DiscountedProduct("Товар со скидкой", 200, 15);
        FixPriceProduct product3 = new FixPriceProduct("Товар по акции");

        bucket.addProduct(product1);
        bucket.addProduct(product2);
        bucket.addProduct(product3);

        SearchEngine engine = new SearchEngine(10);

        engine.add(product1);
        engine.add(product2);
        engine.add(product3);

        engine.add(new Article("Обзор товаров", "В нашем магазине много интересных товаров"));
        engine.add(new Article("Скидки сезона", "Узнайте о текущих скидках на товары"));

        System.out.println("Поиск по запросу 'товар':");
        Searchable[] results = engine.search("товар");
        for (Searchable result : results) {
            if (result != null) {
                System.out.println(result.getStringRepresentation());
            }
        }

        System.out.println("Поиск по запросу 'скидки':");
        results = engine.search("скидки");
        for (Searchable result : results) {
            if (result != null) {
                System.out.println(result.getStringRepresentation());
            }
        }

        bucket.printContent();
    }
}


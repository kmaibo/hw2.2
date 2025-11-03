package org.skypro.skyshop;

public class App {
    public static void main(String[] args) {
        ProductBasket bucket = new ProductBasket();

        try {
            SimpleProduct product1 = new SimpleProduct("", 100);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }

        try {
            SimpleProduct product2 = new SimpleProduct("Товар", 0);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }

        try {
            DiscountedProduct product3 = new DiscountedProduct("Скидка", 200, 150);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }

        try {
            SimpleProduct validProduct = new SimpleProduct("Ноутбук", 50000);
            System.out.println("Создан продукт: " + validProduct.getName());
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }

        SearchEngine engine = new SearchEngine(5);

        engine.add(new SimpleProduct("Смартфон Apple iPhone", 70000));
        engine.add(new DiscountedProduct("Ноутбук Lenovo со скидкой", 80000, 15));
        engine.add(new SimpleProduct("Чехол для смартфона", 990));
        engine.add(new DiscountedProduct("Смартфон Xiaomi Redmi Note 12", 19990, 10));

        try {
            Searchable result = engine.findBestMatch("смартфон");
            System.out.println("Лучший результат: " + result.getStringRepresentation());
        } catch (BestResultNotFound e) {
            System.out.println("Ошибка поиска: " + e.getMessage());
        }

        try {
            Searchable result = engine.findBestMatch("ноутбук");
            System.out.println("Лучший результат: " + result.getStringRepresentation());
        } catch (BestResultNotFound e) {
            System.out.println("Ошибка поиска: " + e.getMessage());
        }
    }
}


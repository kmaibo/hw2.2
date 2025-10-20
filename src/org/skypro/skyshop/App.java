package org.skypro.skyshop;

public class App {
    public static void main(String[] args) {
        ProductBasket bucket = new ProductBasket();

        bucket.addProduct(new SimpleProduct("Товар 1", 100));
        bucket.addProduct(new DiscountedProduct("Товар со скидкой", 200, 15));
        bucket.addProduct(new FixPriceProduct("Товар по акции"));

        bucket.printContent();
    }
}

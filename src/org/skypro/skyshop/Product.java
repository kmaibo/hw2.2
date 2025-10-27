package org.skypro.skyshop;

public abstract class Product implements Searchable {
    protected String name;

    public Product(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    @Override
    public String getSearchTerm() {
        return name;
    }

    @Override
    public String getContentType() {
        return "PRODUCT";
    }


    public abstract int getPrice();

    public abstract boolean isSpecial();

    public abstract String toString();
}

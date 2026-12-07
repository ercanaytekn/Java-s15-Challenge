package model;

import enums.Category;

public class Magazine extends Book {
    public Magazine(long id, String author, String name, double price, int edition, Category category, String dateOfPurchase) {
        super(id, author, name, price, edition, category, dateOfPurchase);
    }

    @Override
    public String getType() {
        return "Magazine";
    }
}

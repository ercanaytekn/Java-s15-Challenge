package model;

import enums.Category;

public class Journal extends Book{
    public Journal(long id, String author, String name, double price, int edition, Category category, String dateOfPurchase) {
        super(id, author, name, price, edition, category, dateOfPurchase);
    }

    @Override
    public String getType() {
        return "Journal";
    }
}

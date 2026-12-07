package model;

import enums.Category;

public class StudyBook extends Book{
    public StudyBook(long id, String author, String name, double price, int edition, Category category, String dateOfPurchase) {
        super(id, author, name, price, edition, category, dateOfPurchase);
    }

    @Override
    public String getType() {
        return "StudyBook";
    }
}

package model;

import enums.BookStatus;
import enums.Category;

public abstract class Book {
    private long id;
    private String name;
    private String author;
    private double price;
    private int edition;
    private Category category;
    private String dateOfPurchase;
    private BookStatus status;
    private Reader owner;

    public Book(long id, String author, String name, double price, int edition, Category category, String dateOfPurchase) {
        this.id = id;
        this.author = author;
        this.name = name;
        this.price = price;
        this.edition = edition;
        this.category = category;
        this.dateOfPurchase = dateOfPurchase;
        this.status = BookStatus.AVAILABLE;
    }

    public long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getAuthor() {
        return author;
    }

    public double getPrice() {
        return price;
    }

    public int getEdition() {
        return edition;
    }

    public Category getCategory() {
        return category;
    }

    public BookStatus getStatus() {
        return status;
    }

    public String getDateOfPurchase() {
        return dateOfPurchase;
    }

    public Reader getOwner() {
        return owner;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void setEdition(int edition) {
        this.edition = edition;
    }

    public void setCategory(Category category) {
        this.category = category;
    }

    public void setStatus(BookStatus status) {
        this.status = status;
    }

    public void setDateOfPurchase(String dateOfPurchase) {
        this.dateOfPurchase = dateOfPurchase;
    }

    public void changeOwner(Reader owner) {
        this.owner = owner;
    }

    public void display() {
        System.out.println(this);
    }

    public abstract String getType();

    @Override
    public String toString() {
        return getType() +  "{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", author='" + author + '\'' +
                ", price=" + price +
                ", edition=" + edition +
                ", category=" + category +
                ", status=" + status +
                ", dateofPurchase='" + dateOfPurchase + '\'' +
                '}';
    }
}

package model;


import java.util.HashSet;
import java.util.Set;

public class Reader extends Person{
    private Set<Book> books;
    private MemberRecord memberRecord;

    public Reader(String name, MemberRecord memberRecord) {
        super(name);
        this.memberRecord = memberRecord;
        this.books = new HashSet<>();
    }

    public Set<Book> getBooks() {
        return books;
    }

    public MemberRecord getMemberRecord() {
        return memberRecord;
    }

    public void borrowBook(Book book) {
        books.add(book);
        memberRecord.incBookIssued();
    }

    public void returnBook(Book book) {
        books.remove(book);
        memberRecord.decBookIssued();
    }

    public void purchaseBook(Book book) {
        memberRecord.payBill(book.getPrice());
    }

    public void showBooks() {
        for (Book book : books) {
            System.out.println(book);
        }
    }

    @Override
    public String whoYouAre() {
        return "Okuyucu: " + getName() + " (" + memberRecord.getType() + ")";
    }
}

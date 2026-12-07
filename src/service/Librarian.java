package service;

import model.Book;
import model.Reader;

public class Librarian {
    private String name;
    private String password;
    private Library library;

    public Librarian(String name, String password, Library library) {
        this.name = name;
        this.password = password;
        this.library = library;
    }

    public String getName() {
        return name;
    }

    public Book searchBook(long bookId) {
        return library.findById(bookId);
    }


    public boolean verifyMember(long memberId) {
        return library.getReader(memberId) != null;
    }


    public void createBill(Reader reader, Book book) {
        System.out.println("===== FATURA =====");
        System.out.println("Okuyucu: " + reader.getName());
        System.out.println("Kitap  : " + book.getName());
        System.out.println("Tutar  : " + book.getPrice() + " TL");
        System.out.println("==================");
        reader.purchaseBook(book);
    }

    public void issueBook(long bookId, long memberId) {
        if (!verifyMember(memberId)) {
            System.out.println("Üye doğrulanamadı: " + memberId);
            return;
        }
        if (library.lendBook(bookId, memberId)) {
            createBill(library.getReader(memberId), library.findById(bookId));
        }
    }

    public void returnBook(long bookId, long memberId) {
        Book book = library.findById(bookId);
        if (library.takeBackBook(bookId, memberId)) {
            System.out.println(book.getPrice() + " TL iade edildi. ");
        }
    }

    public double calculateFine(int daysLate) {
        return daysLate * 5.0;
    }
}
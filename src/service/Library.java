package service;

import enums.BookStatus;
import model.Book;
import model.Reader;
import enums.Category;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.List;

public class Library {

    private Map<Long, Book> books;
    private Map<Long, Reader> readers;

    public Library() {
        this.books = new HashMap<>();
        this.readers = new HashMap<>();
    }

    public Map<Long, Book> getBooks() {
        return books;
    }

    public Map<Long, Reader> getReaders() {
        return readers;
    }

    public void newBook(Book book) {
        if (books.containsKey(book.getId())) {
            System.out.println("Bu id zaten kullanılıyor: " + book.getId());
            return;
        }
        books.put(book.getId(), book);
    }

    public void addReader(Reader reader) {
        readers.put(reader.getMemberRecord().getMemberId(), reader);
    }

    public void showBook() {
        for (Book book : books.values()) {
            book.display();
        }
    }

    public Reader getReader(long memberId) {
        return readers.get(memberId);
    }

    public Book findById(long id) {
        return books.get(id);
    }

    public List<Book> findByName(String name) {
        List<Book> list = new ArrayList<>();
        for (Book book : books.values()) {
            if (book.getName().equalsIgnoreCase(name)) {
                list.add(book);
            }
        }
        return list;
    }

    public List<Book> findByCategory(Category category) {
        List<Book> list = new ArrayList<>();
        for (Book book : books.values()) {
            if (book.getCategory() == category) {
                list.add(book);
            }
        }
        return list;
    }

    public List<Book> findByAuthor(String author) {
        List<Book> list = new ArrayList<>();
        for (Book book : books.values()) {
            if (book.getAuthor().equalsIgnoreCase(author)) {
                list.add(book);
            }
        }
        return list;
    }

    public void removeBook(long id) {
        Book book = books.get(id);

        if (book == null) {
            System.out.println("Kitap bulunamadı: " + id);
        } else if (book.getStatus() == BookStatus.BORROWED) {
            System.out.println("Ödünçteki kitap silinemez: " + book.getName());
        } else {
            books.remove(id);
            System.out.println("Kitap silindi: " + book.getName());
        }
    }

    public void updateBook(long id, String name, String author, double price) {
        Book book = books.get(id);

        if (book == null) {
            System.out.println("Kitap bulunamadı: " + id);
        } else {
            book.setName(name);
            book.setAuthor(author);
            book.setPrice(price);
            System.out.println("Kitap güncellendi: " + book);
        }
    }

    public boolean lendBook(long bookId, long memberId) {
        Book book = books.get(bookId);
        Reader reader = readers.get(memberId);

        if(book == null) {
            System.out.println("Kitap bulunamadı: " + bookId);
            return false;
        }
        if(reader == null) {
            System.out.println("Üye bulunamadı: " + memberId);
            return false;
        }
        if (book.getStatus() == BookStatus.BORROWED) {
            System.out.println("Kitap şu an başka bir okuyucuda: " + book.getOwner().getName());
            return false;
        }
        if (!reader.getMemberRecord().canBorrow()) {
            System.out.println("5 kitap limitine ulaşıldı: " + reader.getName());
            return false;
        }

        book.setStatus(BookStatus.BORROWED);
        book.changeOwner(reader);
        reader.borrowBook(book);
        System.out.println(book.getName() + " → " + reader.getName() + " ödünç aldı.");
        return true;
    }

    public boolean takeBackBook(long bookId, long memberId) {
        Book book = books.get(bookId);
        Reader reader = readers.get(memberId);

        if(book == null) {
            System.out.println("Kitap bulunamadı: " + bookId);
            return false;
        }
        if(reader == null) {
            System.out.println("Üye bulunamadı: " + memberId);
            return false;
        }
        if (book.getOwner() != reader) {
            System.out.println("Bu kitap bu okuyucuda değil: " + book.getName());
            return false;
        }
        book.setStatus(BookStatus.AVAILABLE);
        book.changeOwner(null);
        reader.returnBook(book);
        System.out.println(book.getName() + " iade edildi: " + reader.getName());
        return true;
    }
}

import enums.Category;
import model.*;
import service.Librarian;
import service.Library;

import java.util.List;
import java.util.Scanner;

public class Main {
    private static Scanner scanner = new Scanner(System.in);
    private static Library library = new Library();
    private static Librarian librarian = new Librarian("Ercan", "1234", library);

    public static void main(String[] args) {
        loadSampleData();

        boolean running = true;
        while (running) {
            printMenu();
            String choice = scanner.nextLine();

            try {
                switch (choice) {
                    case "1" -> library.showBook();
                    case "2" -> addBook();
                    case "3" -> searchBook();
                    case "4" -> updateBook();
                    case "5" -> removeBook();
                    case "6" -> listByCategory();
                    case "7" -> listByAuthor();
                    case "8" -> borrowBook();
                    case "9" -> returnBook();
                    case "10" -> listReaders();
                    case "0" -> running = false;
                    default -> System.out.println("Geçersiz seçim!");
                }
            } catch (NumberFormatException e) {
                System.out.println("Hatalı giriş! Sayı bekleniyordu.");
            } catch (IllegalArgumentException e) {
                System.out.println("Hatalı giriş! Böyle bir kategori yok.");
            }
        }
        System.out.println("Görüşürüz 👋");
    }

    private static void printMenu() {
        System.out.println();
        System.out.println("===== KÜTÜPHANE (" + librarian.getName() + ") =====");
        System.out.println("1 - Tüm kitapları listele");
        System.out.println("2 - Kitap ekle");
        System.out.println("3 - Kitap ara (id / isim / yazar)");
        System.out.println("4 - Kitap güncelle");
        System.out.println("5 - Kitap sil");
        System.out.println("6 - Kategoriye göre listele");
        System.out.println("7 - Yazara göre listele");
        System.out.println("8 - Ödünç al");
        System.out.println("9 - İade et");
        System.out.println("10 - Okuyucuları listele");
        System.out.println("0 - Çıkış");
        System.out.print("Seçim: ");
    }


    private static String ask(String question) {
        System.out.print(question);
        return scanner.nextLine();
    }

    private static long askLong(String question) {
        return Long.parseLong(ask(question));
    }

    private static void printList(List<Book> list) {
        if (list.isEmpty()) {
            System.out.println("Sonuç bulunamadı.");
        }
        for (Book book : list) {
            book.display();
        }
    }


    private static void addBook() {
        String type = ask("Tür (1-StudyBook, 2-Journal, 3-Magazine): ");
        long id = askLong("Id: ");

        if (library.findById(id) != null) {
            System.out.println("Bu id zaten kullanılıyor: " + id);
            return;
        }

        String name = ask("İsim: ");
        String author = ask("Yazar: ");
        double price = Double.parseDouble(ask("Fiyat: "));
        int edition = Integer.parseInt(ask("Baskı: "));
        Category category = Category.valueOf(ask("Kategori (NOVEL, SCIENCE, HISTORY, CHILDREN): ").toUpperCase());
        String date = ask("Satın alma tarihi: ");

        Book book;
        switch (type) {
            case "1" -> book = new StudyBook(id, author, name, price, edition, category, date);
            case "2" -> book = new Journal(id, author, name, price, edition, category, date);
            case "3" -> book = new Magazine(id, author, name, price, edition, category, date);
            default -> {
                System.out.println("Geçersiz tür!");
                return;
            }
        }
        library.newBook(book);
        System.out.println("Kitap eklendi: " + book.getName());
    }

    private static void searchBook() {
        String by = ask("Neye göre? (1-id, 2-isim, 3-yazar): ");
        switch (by) {
            case "1" -> {
                Book book = librarian.searchBook(askLong("Id: "));
                if (book == null) {
                    System.out.println("Kitap bulunamadı.");
                } else {
                    book.display();
                }
            }
            case "2" -> printList(library.findByName(ask("İsim: ")));
            case "3" -> printList(library.findByAuthor(ask("Yazar: ")));
            default -> System.out.println("Geçersiz seçim!");
        }
    }

    private static void updateBook() {
        long id = askLong("Güncellenecek kitabın id'si: ");
        String name = ask("Yeni isim: ");
        String author = ask("Yeni yazar: ");
        double price = Double.parseDouble(ask("Yeni fiyat: "));
        library.updateBook(id, name, author, price);
    }

    private static void removeBook() {
        library.removeBook(askLong("Silinecek kitabın id'si: "));
    }


    private static void listByCategory() {
        Category category = Category.valueOf(ask("Kategori (NOVEL, SCIENCE, HISTORY, CHILDREN): ").toUpperCase());
        printList(library.findByCategory(category));
    }

    private static void listByAuthor() {
        printList(library.findByAuthor(ask("Yazar: ")));
    }

    private static void borrowBook() {
        long memberId = askLong("Üye no: ");
        long bookId = askLong("Kitap id: ");
        librarian.issueBook(bookId, memberId);
    }

    private static void returnBook() {
        long memberId = askLong("Üye no: ");
        long bookId = askLong("Kitap id: ");
        librarian.returnBook(bookId, memberId);
    }

    private static void listReaders() {
        for (Reader reader : library.getReaders().values()) {
            System.out.println(reader.whoYouAre() + " | üye no: " + reader.getMemberRecord().getMemberId()
                    + " | elindeki kitap: " + reader.getMemberRecord().getNoBooksIssued());
        }
    }


    private static void loadSampleData() {
        library.newBook(new StudyBook(1, "Ali Yılmaz", "Java 101", 120, 2, Category.SCIENCE, "2025-09-01"));
        library.newBook(new Journal(2, "Ayşe Demir", "Bilim Dünyası", 45, 5, Category.SCIENCE, "2025-10-15"));
        library.newBook(new Magazine(3, "Mehmet Kaya", "Tarih Dergisi", 30, 12, Category.HISTORY, "2025-11-20"));
        library.newBook(new StudyBook(4, "Ali Yılmaz", "Algoritmalar", 150, 1, Category.SCIENCE, "2025-08-10"));
        library.newBook(new StudyBook(5, "Orhan Pamuk", "Kar", 90, 3, Category.NOVEL, "2025-07-05"));

        library.addReader(new Reader("Can", new Student(101, "2025-09-01", "İzmir", "555 111 11 11")));
        library.addReader(new Reader("Elif", new Faculty(102, "2024-02-15", "İstanbul", "555 222 22 22")));
    }
}
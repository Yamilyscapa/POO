import java.util.Date;


class Book {
    int id;
    String title;
    String author;
    int year;
    int totalCopies;
    int availableCopies;

    Book(int id, String title, String author, int year, int totalCopies, int availableCopies) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.year = year;
        this.totalCopies = totalCopies;
        this.availableCopies = availableCopies;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public int getYear() {
        return year;
    }

    public int getTotalCopies() {
        return totalCopies;
    }

    public int getAvailableCopies() {
        return availableCopies;
    }
}

class Borrow {
    Book book;
    User user;
    Date borrowDate;
    Date returnDate;

    Borrow(Book book, User user, Date borrowDate) {
        this.book = book;
        this.user = user;
        this.borrowDate = new Date();
        this.returnDate = new Date(borrowDate.getTime() + 30 * 24 * 60 * 60 * 1000);
    }

    public Book getBook() {
        return book;
    }

    public User getUser() {
        return user;
    }

    public Date getBorrowDate() {
        return borrowDate;
    }

    public Date getReturnDate() {
        return returnDate;
    }
}

class Library {
    Book[] books;
    User[] users;
    Borrow[] borrows;
}

class Main {
    public static void main(String[] args) {
        Book book1 = new Book(1, "The Great Gatsby", "F. Scott Fitzgerald", 1925, 1, 1);
        Borrow borrow1 = new Borrow(book1, new Student("John Doe", 1), new Date());
        System.out.println(borrow1.getBook().getTitle());
        System.out.println(borrow1.getUser().getName());
        System.out.println(borrow1.getBorrowDate());
        System.out.println(borrow1.getReturnDate());
        System.out.println(book1.getAvailableCopies());
        borrow1.getUser().borrowBook(book1);
        System.out.println(book1.getAvailableCopies());
        borrow1.getUser().borrowBook(book1);
        System.out.println(book1.getAvailableCopies());

    }
}
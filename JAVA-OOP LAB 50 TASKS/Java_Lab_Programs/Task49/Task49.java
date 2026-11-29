class Book {
    int id;
    String title;
    boolean isIssued = false;

    Book(int id, String title) {
        this.id = id;
        this.title = title;
    }
}

class Member {
    String name;
    Book[] borrowed = new Book[3];
    int count = 0;

    Member(String name) {
        this.name = name;
    }
}

class Library {
    Book[] books = new Book[10];
    int bookCount = 0;

    void addBook(Book b) {
        books[bookCount] = b;
        bookCount++;
    }

    Book findBook(int id) {
        for (int i = 0; i < bookCount; i++) {
            if (books[i].id == id) return books[i];
        }
        return null;
    }

    void borrowBook(Member m, int bookId) {
        Book b = findBook(bookId);
        if (b == null) {
            System.out.println("Book " + bookId + " does not exist");
        } else if (m.count == 3) {
            System.out.println(m.name + " cannot borrow: limit of 3 reached");
        } else if (b.isIssued) {
            System.out.println("'" + b.title + "' is already issued");
        } else {
            b.isIssued = true;
            m.borrowed[m.count] = b;
            m.count++;
            System.out.println(m.name + " borrowed '" + b.title + "'");
        }
    }

    void returnBook(Member m, int bookId) {
        int pos = -1;
        for (int i = 0; i < m.count; i++) {
            if (m.borrowed[i].id == bookId) pos = i;
        }
        if (pos == -1) {
            System.out.println(m.name + " does not have book " + bookId);
            return;
        }
        m.borrowed[pos].isIssued = false;
        System.out.println(m.name + " returned '" + m.borrowed[pos].title + "'");
        for (int i = pos; i < m.count - 1; i++) {
            m.borrowed[i] = m.borrowed[i + 1];
        }
        m.count--;
        m.borrowed[m.count] = null;
    }

    void printStatus(Member a, Member b) {
        System.out.print("  Books: ");
        for (int i = 0; i < bookCount; i++) {
            System.out.print(books[i].title + (books[i].isIssued ? "[issued] " : "[available] "));
        }
        System.out.println();
        System.out.println("  " + a.name + " holds " + a.count + ", " + b.name + " holds " + b.count);
    }
}

public class Task49 {
    public static void main(String[] args) {
        Library lib = new Library();
        lib.addBook(new Book(1, "Java"));
        lib.addBook(new Book(2, "Python"));
        lib.addBook(new Book(3, "C++"));
        lib.addBook(new Book(4, "SQL"));
        Member ali = new Member("Ali");
        Member sara = new Member("Sara");
        lib.borrowBook(ali, 1); lib.printStatus(ali, sara);
        lib.borrowBook(ali, 2); lib.printStatus(ali, sara);
        lib.borrowBook(ali, 3); lib.printStatus(ali, sara);
        lib.borrowBook(ali, 4); lib.printStatus(ali, sara);
        lib.borrowBook(sara, 1); lib.printStatus(ali, sara);
        lib.returnBook(ali, 1); lib.printStatus(ali, sara);
        lib.borrowBook(sara, 1); lib.printStatus(ali, sara);
    }
}

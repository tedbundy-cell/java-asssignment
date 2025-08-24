abstract class LibraryMember {
    private String name;
    private int borrowedBooks;

    public LibraryMember(String name) {
        this.name = name;
        this.borrowedBooks = 0;
    }

    public String getName() { return name; }
    public int getBorrowedBooks() { return borrowedBooks; }

    public void incrementBorrowedBooks() { borrowedBooks++; }

    public abstract void borrowBook() throws Exception;
}

class Student extends LibraryMember {
    private static final int LIMIT = 3;

    public Student(String name) { super(name); }

    @Override
    public void borrowBook() throws Exception {
        if (getBorrowedBooks() >= LIMIT) {
            throw new Exception("Student borrowing limit exceeded!");
        }
        incrementBorrowedBooks();
        System.out.println(getName() + " borrowed a book as Student.");
    }
}

class Teacher extends LibraryMember {
    private static final int LIMIT = 5;

    public Teacher(String name) { super(name); }

    @Override
    public void borrowBook() throws Exception {
        if (getBorrowedBooks() >= LIMIT) {
            throw new Exception("Teacher borrowing limit exceeded!");
        }
        incrementBorrowedBooks();
        System.out.println(getName() + " borrowed a book as Teacher.");
    }
}

class Guest extends LibraryMember {
    private static final int LIMIT = 1;

    public Guest(String name) { super(name); }

    @Override
    public void borrowBook() throws Exception {
        if (getBorrowedBooks() >= LIMIT) {
            throw new Exception("Guest borrowing limit exceeded!");
        }
        incrementBorrowedBooks();
        System.out.println(getName() + " borrowed a book as Guest.");
    }
}


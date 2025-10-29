class User {
    private int id;
    private String name;
    private int activeBorrows = 0;
    private boolean canBorrow = true;

    User(String name, int id) {
        this.name = name;
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getActiveBorrows() {
        return activeBorrows;
    }

    public boolean canBorrow() {
        return canBorrow;
    }

    public void borrowBook(Book book) {
        if (book.getAvailableCopies() == 0) {
            throw new RuntimeException("No available copies of the book");
        }
        
        if (canBorrow()) {
            activeBorrows++;
            book.availableCopies--;
        }
    }
}

class Student extends User {
    Student(String name, int id) {
        super(name, id);
    }
}

class Teacher extends User {
    Teacher(String name, int id) {
        super(name, id);
    }
}
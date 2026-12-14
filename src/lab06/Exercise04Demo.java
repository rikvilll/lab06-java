package lab06;

import java.util.ArrayList;
import java.util.List;

abstract class LibraryItem {
    private String title;
    private String id;

    public LibraryItem(String title, String id) {
        this.title = title;
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public String getId() {
        return id;
    }

    public abstract int loanDays();

    public void printLoanPolicy() {
        System.out.println(title + " (" + id + "): " + loanDays() + " days");
    }
}

class Book extends LibraryItem {
    public Book(String title, String id) {
        super(title, id);
    }

    @Override
    public int loanDays() {
        return 21;
    }
}

class Magazine extends LibraryItem {
    public Magazine(String title, String id) {
        super(title, id);
    }

    @Override
    public int loanDays() {
        return 7;
    }
}

class DVD extends LibraryItem {
    public DVD(String title, String id) {
        super(title, id);
    }

    @Override
    public int loanDays() {
        return 3;
    }
}

public class Exercise04Demo {
    public static void main(String[] args) {
        List<LibraryItem> items = new ArrayList<>();
        items.add(new Book("Dune", "B001"));
        items.add(new Magazine("Nature", "M010"));
        items.add(new DVD("Arrival", "D003"));

        for (LibraryItem item : items) {
            item.printLoanPolicy();
        }
    }
}
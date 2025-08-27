/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author HomePC
 */
public class Librarian extends User {
    private int staffId;

    public Librarian(String username, String password, int staffId) {
        super(username, password);
        this.staffId = staffId;
    }

    public void addBook(Book book) {
        System.out.println("Book added: " + book.getTitle());
    }

    public void removeBook(Book book) {
        System.out.println("Book removed: " + book.getTitle());
    }

    @Override
    public void displayRole() {
        System.out.println("I am a Librarian");
    }
}


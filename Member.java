/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author HomePC
 */
public class Member extends User {
    private int memberId;

    public Member(String username, String password, int memberId) {
        super(username, password);
        this.memberId = memberId;
    }

    public void borrowBook(Book book) {
        if (book.isAvailable()) {
            book.setAvailable(false);
            System.out.println(getUsername() + " borrowed: " + book.getTitle());
        } else {
            System.out.println("Book not available!");
        }
    }

    public void returnBook(Book book) {
        book.setAvailable(true);
        System.out.println(getUsername() + " returned: " + book.getTitle());
    }

    @Override
    public void displayRole() {
        System.out.println("I am a Member");
    }
}


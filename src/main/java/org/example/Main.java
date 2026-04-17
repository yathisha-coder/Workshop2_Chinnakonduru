package org.example;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        Book[] bookDetails = {
                new Book(1, "9780439708180", "Harry Potter and the Sorcerer's Stone"),
                new Book(2, "9780439064873", "Harry Potter and the Chamber of Secrets"),
                new Book(3, "9780439136365", "Harry Potter and the Prisoner of Azkaban"),
                new Book(4, "9780439139601", "Harry Potter and the Goblet of Fire"),
                new Book(5, "9780439358071", "Harry Potter and the Order of the Phoenix"),
                new Book(6, "9780439785969", "Harry Potter and the Half-Blood Prince"),
                new Book(7, "9780545139700", "Harry Potter and the Deathly Hallows"),
                new Book(8, "9780261103573", "The Fellowship of the Ring"),
                new Book(9, "9780261103580", "The Two Towers"),
                new Book(10, "9780261103597", "The Return of the King"),
                new Book(11, "9780060850524", "Brave New World"),
                new Book(12, "9780451526342", "Animal Farm"),
                new Book(13, "9780140177398", "Of Mice and Men"),
                new Book(14, "9780141439518", "Wuthering Heights"),
                new Book(15, "9780140449273", "Anna Karenina"),
                new Book(16, "9780307476463", "The Girl with the Dragon Tattoo"),
                new Book(17, "9780061122415", "The Kite Runner"),
                new Book(18, "9780307387899", "The Book Thief"),
                new Book(19, "9780374533557", "Thinking, Fast and Slow"),
                new Book(20, "9780143110439", "Outliers")
        };
        while (true){
            System.out.println("\n===BOOK STORE HOME SCREEN===");
            System.out.println("1. Show Available Books");
            System.out.println("2. Show Checked Out Books");
            System.out.println("3. Exit");
            System.out.println("Enter your choice: ");

            int option = scan.nextInt();

            if(option==1){
                System.out.println("\n Available Books: ");
                for(Book isUse : bookDetails){
                    if(!isUse.isCheckedOut()){
                        System.out.println("ID: " + isUse.getId()+ " " +"  ISBN: " + isUse.getIsbn()+
                                " " +" Title: " + isUse.getTitle());
                    }
                }
                System.out.println("\n Enter Book ID to check out: ");
                int id = scan.nextInt();
                scan.nextLine();
                if(id != 0){
                    Book selectedBook = null;
                    for(Book isUse : bookDetails){
                        if(isUse.getId()== id && !isUse.isCheckedOut()){
                            selectedBook = isUse;
                            break;
                        }
                    }
                    if(selectedBook !=null){
                        System.out.println("Enter your name: ");
                        String name = scan.nextLine();

                        selectedBook.checkOut(name);
                        System.out.println("Your Book is checked out successfully! ");
                    }else {
                        System.out.println("Your enter book id is invalid.");
                    }
                }
            } else if (option==2) {
                System.out.println("Checked Out Books: ");
                for (Book isNotUse : bookDetails){
                    if(isNotUse.isCheckedOut()){
                        System.out.println("ID: " + isNotUse.getId() + " " + "ISBN: " + isNotUse.getIsbn() +
                                " " + "Title: " + isNotUse.getTitle() );

                    }

                }
            }
        }
    }
}
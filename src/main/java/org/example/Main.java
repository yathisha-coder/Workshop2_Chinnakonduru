package org.example;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //Scanner using to ask the user input
        Scanner scan = new Scanner(System.in);

        //create and initialize an array of book objects with sample details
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
        //using while loop because it will run the program until user exits the program
        while (true){
            //Showing the question for user in console
            System.out.println("\n===BOOK STORE HOME SCREEN===");
            System.out.println("1. Show Available Books");
            System.out.println("2. Show Checked Out Books");
            System.out.println("3. Exit");
            System.out.println("Enter your choice: ");

            int option = scan.nextInt();

            //Option 1: Show's the available books and allow the user to check out
            if(option==1){
                System.out.println("\n Available Books: ");
                //using for loop because it will show the only available books
                for(Book isUse : bookDetails){
                    //using if statements because to check the available books
                    if(!isUse.isCheckedOut()){
                        System.out.println("ID: " + isUse.getId()+ " " +"  ISBN: " + isUse.getIsbn()+
                                " " +" Title: " + isUse.getTitle());
                    }
                }
                //Showing to the user to select a book the checkout
                System.out.println("\n Enter Book ID to check out: ");
                int id = scan.nextInt();//it will read the book id that user enter
                scan.nextLine();//it will go to newline
                //it will check the book id, if id is not null.
                if(id != 0){
                    //initialize selected book as null
                    Book selectedBook = null;
                    //searching for selected book id
                    for(Book isUse : bookDetails){
                        //checking if the current book matches the user enter id
                        if(isUse.getId()== id && !isUse.isCheckedOut()){
                            selectedBook = isUse;//assign the matching available book to selected book
                            break;//exit the loop
                        }
                    }
                    //if the book found, then it will proceed with checkout
                    if(selectedBook !=null){
                        System.out.println("Enter your name: ");
                        String name = scan.nextLine();//read user's name

                        selectedBook.checkOut(name);//mark the book as checked out to the user
                        System.out.println("Your Book is checked out successfully! ");
                    }else { //if it not matches, then it will show the invalid (or) it's already checked out
                        System.out.println("Your enter book id is invalid.");
                    }
                }
            }
            //Option 2: Show the checked out books and allow the user to check in the book
            else if (option==2) {
                System.out.println("Checked Out Books: ");
                //it will show the only checked out books
                for (Book isNotUse : bookDetails){
                    //it will check if the current book is checked out
                    if(isNotUse.isCheckedOut()){
                        //Show the details of book
                        System.out.println("ID: " + isNotUse.getId() + " " + "ISBN: " + isNotUse.getIsbn() +
                                " " + "Title: " + isNotUse.getTitle() + " " + "Checked Out: " +isNotUse.getCheckedOutTo() );

                    }
                }
                //It will ask the user to check in book or return to the main menu
                System.out.println("\n Enter C to check in a book or X to go back: ");
                //Read the user choice
                String options = scan.next();
                //if user choose the check in a book
                if(options.equalsIgnoreCase("c")){
                    //Asking for user book id of the book they want check in
                    System.out.println("Enter Book ID: ");
                    //read the book id input
                    int id = scan.nextInt();

                    Book selectedBook = null;

                    //it will search the book to check in
                    for (Book isNotUse : bookDetails){
                        if (isNotUse.getId() == id && isNotUse.isCheckedOut()){
                            selectedBook = isNotUse;
                            break;
                        }
                    }
                    //if it found the book, then check it in
                    if (selectedBook != null){
                        selectedBook.checkIn();
                        System.out.println("Book checked in successfully!");
                    }else {
                        System.out.println("Your Enter book id is invalid!");
                    }
                }
            }
            //Option 3: It will Exit the program
            else if (option == 3) {
                System.out.println("Thank you and Exit!");
                break;
            }
            //it will handle the invalid input
            else {
                System.out.println("Your are enter invalid option. Try again!");
            }
        }
    }
}
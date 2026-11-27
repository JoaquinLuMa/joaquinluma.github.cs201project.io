import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

// Book Class is designed as abstract to allow for a basic structure to allow for multi-variations of same named functions.
// Inheritance through the extention and implementation of BookInterface.
public abstract class Book implements BookInterface{
    private String title, author, genre, bookType;

    // Encapsulation includes restricting a variable to a class, controlling the access with getter methods, with enforced rules through conditionals.
    public Book(String t, String a, String g, boolean bT){
        title = t;
        author = a;
        genre = g;
        if(bT == true){
            bookType = "audio";
        }
        else{
            bookType = "printed";
        }
    }

    //Getter Methods
    public String getTitle(){
        return title;
    }

    public String getAuthor(){
        return author;
    }

    public String getGenre(){
        return genre;
    }

    public String getBookType(){
        return bookType;
    }

    // Overriding counts as polymorphism by using the same method name with different bodies for variation.
    @Override
    public double getTotalCost(ArrayList<Book> list){
        double total = 0.0;

        for(Book book : list){
            total += book.getCost();
        }

        return total;
    }

    @Override
    public Map<String, Integer> numberBooksPerGenre(ArrayList<Book> list){
        Map<String, Integer> genreCounts = new HashMap<>();

        for(Book book : list){
            String genre = book.getGenre();

            if(genreCounts.containsKey(genre)){
                genreCounts.put(genre, genreCounts.get(genre) + 1);
            }
            else{
                genreCounts.put(genre, 1);
            }
        }

        return genreCounts;
    }

    // Abstract method allows for variation of one function into variations of it.
    public abstract double getCost();

    @Override
    public void displayDetails(){
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Genre: " + genre);
        System.out.println("Book Type: " + bookType);
        System.out.println("Cost: $" + getCost());
    }
}

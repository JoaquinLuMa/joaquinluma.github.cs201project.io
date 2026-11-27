import java.util.ArrayList;
import java.util.Map;

// BookInterface provides basic structure of the listed functions.
public interface BookInterface {
    default void displayAllDetails(ArrayList<? extends BookInterface> objects) {
        for(BookInterface obj : objects){
            obj.displayDetails();
        }
    }

    void displayDetails();

    public Map<String, Integer> numberBooksPerGenre(ArrayList<Book> list);

    public double getTotalCost(ArrayList<Book> list);
}

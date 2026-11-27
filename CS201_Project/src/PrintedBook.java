import java.util.ArrayList;

// Inheritance through the extention and implementation of Book class.
public class PrintedBook extends Book{
    private int numberOfPages;
    private static ArrayList<PrintedBook> printedBooks = new ArrayList<>();

    public PrintedBook(String t, String a, String g, int p){
        super(t, a, g, false);
        numberOfPages = p;
        printedBooks.add(this);
    }

    public void setNumberOfPages(int p){
        numberOfPages = p;
    }

    public int getNumberOfPages(){
        return numberOfPages;
    }

    // Encapsulation includes restricting a variable to a class, controlling the access with getter methods, with enforced rules through conditionals.
    public static double avgTotalPrintedBookPages(){
        if(printedBooks.size() == 0){
            return 0;
        }

        int totalPages = 0;

        for(PrintedBook book : printedBooks){
            totalPages += book.getNumberOfPages();
        }

        return (double) totalPages / printedBooks.size();
    }

    // Overriding counts as polymorphism by using the same method name with different bodies for variation.
    @Override
    public double getCost(){
        return numberOfPages * 0.50;
    }

    @Override
    public void displayDetails(){
        super.displayDetails();
        System.out.println("Number of Pages: " + numberOfPages);
    }

    public static void displayLastThreePrintedBooks(){
        int start = Math.max(0, printedBooks.size() - 3);

        for(int i = start; i < printedBooks.size(); i++){
            printedBooks.get(i).displayDetails();
            System.out.println("--------------------");
        }
    }

    public static void clearPrintedBooks() {
        printedBooks.clear();
    }
}

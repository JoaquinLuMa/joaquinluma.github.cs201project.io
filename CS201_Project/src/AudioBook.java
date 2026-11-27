import java.util.ArrayList;

// Inheritance through the extention and implementation of Book class.
public class AudioBook extends Book{
    private double duration;
    private static ArrayList<AudioBook> audioBooks = new ArrayList<>();

    public AudioBook(String t, String a, String g, double d){
        super(t, a, g, true);
        duration = d;
        audioBooks.add(this);
    }

    public void setDuration(int d){
        duration = d;
    }

    public int getDuration(){
        return (int) duration;
    }

    // Encapsulation includes restricting a variable to a class, controlling the access with getter methods, with enforced rules through conditionals.
    public static double avgTotalAudioBookDuration(){
        if(audioBooks.size() == 0){
            return 0;
        }

        int totalMinutes = 0;

        for(AudioBook book : audioBooks){
            totalMinutes += book.getDuration();
        }

        return (double) totalMinutes / audioBooks.size();
    }

    // Overriding counts as polymorphism by using the same method name with different bodies for variation.
    @Override
    public double getCost(){
        return duration * 0.25;
    }

    @Override
    public void displayDetails(){
        super.displayDetails();
        System.out.println("Duration: " + duration + " minutes");
    }

    public static void displayLastThreeAudioBooks(){
        int start = Math.max(0, audioBooks.size() - 3);

        for(int i = start; i < audioBooks.size(); i++){
            audioBooks.get(i).displayDetails();
            System.out.println("--------------------");
        }
    }

    public static void clearAudioBooks() {
        audioBooks.clear();
    }
}

package booktracker.app;

/***
 * This class stores book information.
 */
public class Book {

    private String title, author, dateFinished, notes;
    private int rating;

    /***
     * Creates a book object.
     * @param title title of the book
     * @param author author of the book
     * @param dateFinished date the book was finished
     * @param notes notes about the book
     * @param rating rating the user assigns to the book
     */
    public Book(String title, String author, String dateFinished, String notes, int rating){
        this.title = title;
        this.author = author;
        this.dateFinished = dateFinished;
        this.notes = notes;
        this.rating = rating;
    }

    /**
     * Returns the title of the book.
     * @return the title of the book
     */
    public String getTitle() {return title;}

    /***
     * Returns the author of the book.
     * @return the author of the book
     */
    public String getAuthor() {return author;}

    /***
     * Returns the date the book was finished.
     * @return the date the book was finished
     */
    public String getDateFinished() {return dateFinished;}

    /***
     * Returns the user's notes about the book.
     * @return the notes the user compiled about the book
     */
    public String getNotes() {return notes;}

    /***
     * Returns the rating of the book.
     * @return the rating of the book.
     */
    public int getRating() {return rating;}
}

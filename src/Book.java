public class Book {
    private String titleBook;
    private Author authorBook;
    private int publicationYearBook;

    public Book(String titleBook, Author authorBook, int publicationYearBook) {
        this.titleBook = titleBook;
        this.authorBook = authorBook;
        this.publicationYearBook = publicationYearBook;
    }

    public String getTitleBook() {
        return this.titleBook;
    }

    public Author getAuthorBook() {
        return this.authorBook;
    }

    public int getpublicationYearBook() {
        return this.publicationYearBook;
    }

    public void setPublicationYearBook(int year) {
        this.publicationYearBook = year;
    }

    public void publicationYearBook(int publicationYearBook) {
        if (publicationYearBook < 1000 || publicationYearBook > 2050) {
            System.out.println("Invalid publishing year:" + publicationYearBook);
            return;
        }
        this.publicationYearBook = publicationYearBook;
    }
}

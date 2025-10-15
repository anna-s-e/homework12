public class Main {
    public static void main(String[] args) {
        Author authorBook1 = new Author("Михаил", "Булгаков");
        Book book1 = new Book("Мастер и Маргарита", authorBook1, 1939);
        Author authorBook2 = new Author("Фёдор", "Достоевский");
        Book book2 = new Book("Преступление и наказание", authorBook2, 1866);
        book1.setPublicationYearBook(1940);
        System.out.println("Книга: " + book1.getTitleBook() + " Автор: " + book1.getAuthorBook().getName() + " " + book1.getAuthorBook().getSurname() + " Год: " + book1.getpublicationYearBook());
        System.out.println("Книга: " + book2.getTitleBook() + " Автор: " + book2.getAuthorBook().getName() + " " + book2.getAuthorBook().getSurname() + " Год: " + book2.getpublicationYearBook());
    }
}
package pr2;

public class Book implements Printable {
    private String name;
    private String author;

    public Book(String name, String author) {
        this.name = name;
        this.author = author;
    }

    public String getName() {
        return name;
    }

    @Override
    public void print() {
        System.out.println("Книга: " + name + ", автор: " + author);
    }

    public static void printBooks(Printable[] printable) {
        System.out.println("Список книг:");

        for (Printable item : printable) {
            if (item instanceof Book) {
                Book book = (Book) item;
                System.out.println(book.getName());
            }
        }
    }
}

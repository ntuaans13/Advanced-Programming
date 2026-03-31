public class Book {
    private String title, author;
    private double price;

    public Book(String title, String author, double price) {
        this.title = title;
        this.author = author;
        this.price = price;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null || this.getClass() != obj.getClass())
            return false;

        Book other = (Book) obj;

        return (Double.compare(this.price, other.price) == 0 && this.title.equals(other.title)
                && this.author.equals(author));
    }
}

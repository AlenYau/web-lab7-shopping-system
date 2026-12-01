package vo;
import java.math.BigDecimal;
public class Book {
    private final int id; private final String title, author; private final BigDecimal price;
    public Book(int id, String title, String author, BigDecimal price) { this.id=id; this.title=title; this.author=author; this.price=price; }
    public int getId(){return id;} public String getTitle(){return title;} public String getAuthor(){return author;} public BigDecimal getPrice(){return price;}
}

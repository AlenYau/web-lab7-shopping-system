package vo;
import java.math.BigDecimal;
public class CartItem {
 private final Book book; private int quantity;
 public CartItem(Book book,int quantity){this.book=book;this.quantity=quantity;}
 public Book getBook(){return book;} public int getQuantity(){return quantity;} public void add(int n){quantity+=n;}
 public BigDecimal getSubtotal(){return book.getPrice().multiply(BigDecimal.valueOf(quantity));}
}

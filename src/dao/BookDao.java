package dao;
import vo.Book;
import java.sql.*;
import java.util.*;
public class BookDao {
    private Connection connect() throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");
        String url=System.getenv().getOrDefault("SHOP_DB_URL","jdbc:mysql://localhost:3306/shopping_lab?useUnicode=true&characterEncoding=UTF-8&serverTimezone=Asia/Shanghai");
        return DriverManager.getConnection(url,System.getenv().getOrDefault("SHOP_DB_USER","root"),System.getenv().getOrDefault("SHOP_DB_PASSWORD",""));
    }
    public List<Book> findAll() throws Exception {
        List<Book> books=new ArrayList<>();
        try(Connection c=connect(); PreparedStatement p=c.prepareStatement("SELECT id,title,author,price FROM books ORDER BY id"); ResultSet r=p.executeQuery()) {
            while(r.next()) books.add(new Book(r.getInt("id"),r.getString("title"),r.getString("author"),r.getBigDecimal("price")));
        } return books;
    }
    public Book findById(int id) throws Exception {
        try(Connection c=connect(); PreparedStatement p=c.prepareStatement("SELECT id,title,author,price FROM books WHERE id=?")) {
            p.setInt(1,id); try(ResultSet r=p.executeQuery()) { return r.next()?new Book(r.getInt("id"),r.getString("title"),r.getString("author"),r.getBigDecimal("price")):null; }
        }
    }
}

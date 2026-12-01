package servlet;
import dao.BookDao;
import javax.servlet.*; import javax.servlet.annotation.WebServlet; import javax.servlet.http.*; import java.io.IOException;
@WebServlet("/books")
public class CatalogServlet extends HttpServlet {
 protected void doGet(HttpServletRequest req,HttpServletResponse resp) throws ServletException,IOException {
  try {req.setAttribute("books",new BookDao().findAll());req.getRequestDispatcher("/WEB-INF/books.jsp").forward(req,resp);}
  catch(Exception e){throw new ServletException("无法读取图书，请检查数据库连接",e);}
 }
}

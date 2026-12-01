package servlet;
import dao.BookDao; import vo.Book; import javax.servlet.*; import javax.servlet.annotation.WebServlet; import javax.servlet.http.*; import java.io.IOException;
@WebServlet("/buy") public class BuyServlet extends HttpServlet {
 protected void doGet(HttpServletRequest req,HttpServletResponse resp)throws ServletException,IOException {
  try{ Book b=new BookDao().findById(Integer.parseInt(req.getParameter("id"))); if(b==null){resp.sendError(404);return;} req.setAttribute("book",b); req.getRequestDispatcher("/WEB-INF/buy.jsp").forward(req,resp); }
  catch(NumberFormatException e){resp.sendError(400);} catch(Exception e){throw new ServletException(e);}
 }
}

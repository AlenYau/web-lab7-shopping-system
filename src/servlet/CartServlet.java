package servlet;
import dao.BookDao; import vo.*; import java.util.*; import java.math.BigDecimal;
import javax.servlet.*; import javax.servlet.annotation.WebServlet; import javax.servlet.http.*; import java.io.IOException;
@WebServlet(urlPatterns={"/cart","/cart/add","/cart/remove"}) public class CartServlet extends HttpServlet {
 @SuppressWarnings("unchecked") private Map<Integer,CartItem> cart(HttpSession s){ Map<Integer,CartItem> c=(Map<Integer,CartItem>)s.getAttribute("cart");if(c==null){c=new LinkedHashMap<>();s.setAttribute("cart",c);}return c;}
 protected void doGet(HttpServletRequest req,HttpServletResponse resp)throws ServletException,IOException {
  if(!req.getServletPath().equals("/cart")){resp.sendError(405);return;}
  Map<Integer,CartItem> c=cart(req.getSession()); BigDecimal total=BigDecimal.ZERO; for(CartItem i:c.values())total=total.add(i.getSubtotal());
  req.setAttribute("items",c.values());req.setAttribute("total",total);req.getRequestDispatcher("/WEB-INF/cart.jsp").forward(req,resp);
 }
 protected void doPost(HttpServletRequest req,HttpServletResponse resp)throws ServletException,IOException {
  try { int id=Integer.parseInt(req.getParameter("id")); Map<Integer,CartItem> c=cart(req.getSession());
   if(req.getServletPath().equals("/cart/remove")){c.remove(id);}
   else if(req.getServletPath().equals("/cart/add")){ int q=Integer.parseInt(req.getParameter("quantity"));if(q<1||q>99){resp.sendError(400);return;} Book b=new BookDao().findById(id);if(b==null){resp.sendError(404);return;}CartItem item=c.get(id);if(item==null)c.put(id,new CartItem(b,q));else if(item.getQuantity()+q<=99)item.add(q);else{resp.sendError(400);return;} }
   else{resp.sendError(405);return;} resp.sendRedirect(req.getContextPath()+"/cart");
  }catch(NumberFormatException e){resp.sendError(400);}catch(Exception e){throw new ServletException(e);}
 }
}

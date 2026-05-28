import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import java.sql.*;

public class delete extends HttpServlet
 {
     public void doGet(HttpServletRequest request,HttpServletResponse response)
             throws ServletException,IOException
     {
         
     
PrintWriter out = response.getWriter();

    response.setHeader("Cache-Control", "no-cache, no-store, must-revalidate");
    response.setHeader("Pragma", "no-cache");
    response.setDateHeader("Expires", 0);
HttpSession session=request.getSession();
String user=(String)session.getAttribute("un");
if(user==null)
{
    response.sendRedirect("login.html");
}
String s1 = request.getParameter("u1");

try {
    Class.forName("com.mysql.cj.jdbc.Driver");
    Connection con = DriverManager.getConnection("jdbc:mysql:///prj1", "root", "root");
    Statement st = con.createStatement();

    String query = "delete from ins WHERE ROLLNO='" + s1 + "'";
    
    int result = st.executeUpdate(query);

    if(result > 0) {
        response.sendRedirect("showallDemo");
    } else {
        out.println("Update failed!");
    }

    con.close();
} catch(Exception e) {
    out.println(e);
}
     }
}

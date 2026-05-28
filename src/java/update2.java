import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import java.sql.*;

public class update2 extends HttpServlet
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
String s1 = request.getParameter("n1");
String s2 = request.getParameter("n2");
String s3 = request.getParameter("n3");
String s4 = request.getParameter("n4");
String s5 = request.getParameter("n5");

try {
    Class.forName("com.mysql.cj.jdbc.Driver");
    Connection con = DriverManager.getConnection("jdbc:mysql:///prj1", "root", "root");
    Statement st = con.createStatement();

    String query = "UPDATE ins SET SNAME='" + s2 + "', PHY='" + s3 + "', CHE='" + s4 + "', MATHS='" + s5 + "' WHERE ROLLNO='" + s1 + "'";
    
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
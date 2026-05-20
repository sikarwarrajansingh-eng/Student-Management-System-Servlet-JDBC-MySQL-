import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import java.sql.*;
 public class regisDemo extends HttpServlet
 {
     public void doGet(HttpServletRequest request,HttpServletResponse response)
             throws ServletException,IOException
     {
         
     
  PrintWriter out = response.getWriter();
    
String s1 = request.getParameter("u1");
String s2 = request.getParameter("u2");
String s3 = request.getParameter("u3");

if(s1 == null || s1.trim().isEmpty() ||
  s2 == null || s2.trim().isEmpty() ||
 s3 == null || s3.trim().isEmpty())
{
 out.println("<h2 style='color:red'>All fields are required</h2>");
    return;
}
if(!s1.matches("[a-z A-Z]+"))
{
    out.println("Name must be contain letters");
}
      
if(!s3.matches("\\d{10}")) 
{
  out.println("Contact must be exactly 10 digits");

  return;
}
   if(!s2.matches("^(?=.*[A-Z])(?=.*\\d)(?=.*[@#$%^&+=!]).{6,}$")) {
   out.println("Password must be 6+ chars, 1 uppercase, 1 number, 1 special character");
    return;
   }
   
out.println("<html>");
out.println("<body>");

try{
    Class.forName("com.mysql.cj.jdbc.Driver");
Connection con = DriverManager.getConnection("jdbc:mysql:///prj1","root","root");
   Statement st = con.createStatement();
   st.executeUpdate("insert into regis values('"+s1+"','"+s2+"','"+s3+"')");
   con.close();
   response.sendRedirect("login.html");
}
  catch(Exception e)
  {
     out.println(e);
      
  }
     out.println("</body>");
      out.println("</html>");
    }
}
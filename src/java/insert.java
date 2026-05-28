import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import java.sql.*;

public class insert extends HttpServlet
{
    public void doGet(HttpServletRequest request,HttpServletResponse response) throws ServletException,IOException
    {
        PrintWriter out = response.getWriter();
        
    response.setHeader("Cache-Control", "no-cache, no-store, must-revalidate");
    response.setHeader("Pragma", "no-cache");
    response.setDateHeader("Expires", 0);
HttpSession session=request.getSession(false);

if(session==null)
{
    response.sendRedirect("login.html");
    return;
}

String user=(String)session.getAttribute("un");

if(user==null)
{
    response.sendRedirect("login.html");
    return;
}



        String s1 = request.getParameter("u1");
        String s2 = request.getParameter("u2");
        String s3 = request.getParameter("u3");
         String s4 = request.getParameter("u4");
          String s5 = request.getParameter("u5");
          
         if(!s1.matches("[0-9]+"))
{
    out.println("Roll Number Must Be Numeric...");
    return;
}

if(!s2.matches("[a-zA-Z ]+"))
{
    out.println("Invalid Name Type...");
    return;
}
if(!s3.matches("[0-9]+"))
{
    out.println("Physics Marks Must Be Numeric...");
    return;
}
if(!s4.matches("[0-9]+"))
{
    out.println("Chemistry Marks Must Be Numeric...");
    return;
}

if(!s5.matches("[0-9]+"))
{
    out.println("Maths Marks Must Be Numeric...");
    return;
} 

        out.println("<html>");
        out.println("<body>");

        try
        {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection("jdbc:mysql:///prj1","root","root");

            Statement st = con.createStatement();

            int x = st.executeUpdate("insert into ins values('"+s1+"','"+s2+"','"+s3+"' ,'"+s4+"','"+s5+"')");

            con.close();
        }

        catch(Exception e)
        {
            out.println(e);
        }

        response.sendRedirect("showallDemo");
        
        out.println("<body>");
        out.println("</html>");
    }
}
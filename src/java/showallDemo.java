import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import java.sql.*;
import javax.servlet.annotation.WebServlet;

@WebServlet("/showallDemo")
public class showallDemo extends HttpServlet
{
    public void doGet(HttpServletRequest request,HttpServletResponse response) throws ServletException,IOException
    {
PrintWriter out=response.getWriter();

    response.setHeader("Cache-Control", "no-cache, no-store, must-revalidate");
    response.setHeader("Pragma", "no-cache");
    response.setDateHeader("Expires", 0);
HttpSession session=request.getSession();
String user=(String)session.getAttribute("un");
if(user==null)
{
    response.sendRedirect("login.html");
}
out.println("<html>");
out.println("<head>");
out.println("<link rel='stylesheet' href='abc.css'>");
out.println("</head>");
out.println("<body>");
out.println("<div id='myMenu'>");

out.println("<ul>");
out.println("<li><a href='home.html'> Home </a></li>");

out.println("<li><a href='insert.html'> Insert </a></li>");

out.println("<li><a href='search.html'> Search</a></li>");

out.println("<li><a href='showallDemo'> Showall </a></li>");

out.println("<li><a href='update.html'>Update </a></li>");

out.println("<li><a href='delete.html'>Delete </a></li>");

out.println("<li> About </li> <li> Contact </li> <li><a href='login.html'> Logout </a></li>");

out.println("</ul>");
out.println("</div>");

try
{
Class.forName("com.mysql.cj.jdbc.Driver");

Connection con=DriverManager.getConnection("jdbc:mysql:///prj1","root","root");

Statement st=con.createStatement();

ResultSet rs=st.executeQuery("select * from ins ORDER BY ROLLNO ASC");

out.println("<center>");

out.println("<table cellpadding='12'>");

out.println("<tr>");

out.println("<td> ROLL.NO </td>");

out.println("<td> S.NAME </td>");

out.println("<td> PHYSICS </td>");

out.println("<td> CHEMISTRY </td>");

out.println("<td> MATHS </td>");

out.println("</tr>");

while(rs.next())
{
out.println("<tr>");

out.println("<td>"+rs.getString(1)+"</td>");

out.println("<td>"+rs.getString(2)+"</td>");

out.println("<td>"+rs.getString(3)+"</td>");

out.println("<td>"+rs.getString(4)+"</td>");
out.println("<td>"+rs.getString(5)+"</td>");

out.println("<tr>");

}

out.println("</table>");

out.println("</center>");

con.close();

}
catch(Exception e)
{
out.println(e);
}

out.println("</body>");

out.println("</html>");
    }
}
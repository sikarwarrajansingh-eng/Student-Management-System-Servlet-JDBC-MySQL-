import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import java.sql.*;

public class menudemo1 extends HttpServlet
{
    public void doGet(HttpServletRequest request,HttpServletResponse response) throws ServletException,IOException
    {
PrintWriter out=response.getWriter();
//Cookie ck[]=request.getCookies();

    response.setHeader("Cache-Control", "no-cache, no-store, must-revalidate");
    response.setHeader("Pragma", "no-cache");
    response.setDateHeader("Expires", 0);
HttpSession session=request.getSession();
String s1=(String)session.getAttribute("un");
if(s1!=null)
{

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
out.println("<li> About </li> <li> Contact </li> <li><a href='logoutdemo2'> Logout </a></li>");
out.println("</ul>");
out.println("</div>");
out.println("welcome"+ s1);

 }
else
{
    response.sendRedirect("login.html");   
        }
    }
}
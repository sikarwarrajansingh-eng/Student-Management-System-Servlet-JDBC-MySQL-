import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import java.sql.*;

public class update extends HttpServlet {

    public void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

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
       String s1=request.getParameter("u1");
        out.println("<html>");
        out.println("<head>");
        out.println("<link rel='stylesheet' href='abc.css'>");
        out.println("</head>");
        out.println("<body>");
        out.println("<div id='mymenu'>");
        out.println("<ul>");
        
        out.println("<li><a href='home.html'> Home</a></li>");
        out.println("<li><a href='insert.html'> Insert</a></li>");
        out.println("<li><a href='search.html'> Search</a></li>");
        out.println("<li><a href='showallDemo'> Showall </a></li>");
        out.println("<li><a href='update.html'> Update</a></li>");
        out.println("<li><a href='delete.html'> Delete</a></li>");
        out.println("<li><a href='About.html'> About</a></li>");
        out.println("<li><a href='contact.html'> Contact</a></li>");
        out.println("<li><a href='login.html'> Logout</a></li>");
        out.println("</ul>");
        out.println("</div>");

        out.println("<div id='mydata'>");

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                    "jdbc:mysql:///prj1", "root", "root");

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery("select * from ins where ROLLNO='"+s1+"'");

            out.println("<center>");
           

           if(rs.next())
           {
               out.println("<form action='update2'>");
            out.println("<table cellpadding='12'>");

            out.println("<tr>");
            out.println("<td> ROLL.NO </td>");
            out.println("<td><input type='text' value='" + rs.getString(1) + "' name='n1'></td>");
            out.println("</tr>");
            
            out.println("<tr>");
            out.println("<td> S.NAME </td>");
             out.println("<td><input type='text' value='" + rs.getString(2) + "' name='n2'></td>");
            out.println("</tr>");
            
            out.println("<tr>");
            out.println("<td> PHYSICS </td>");
            out.println("<td><input type='text' value='" + rs.getString(3) + "' name='n3'></td>");
            out.println("</tr>");
            
            out.println("<tr>");
            out.println("<td> CHEMISTRY </td>");
             out.println("<td><input type='text' value='" + rs.getString(4) + "' name='n4'></td>");
            out.println("</tr>");
            
            out.println("<tr>");
            out.println("<td> MATHS </td>");
             out.println("<td><input type='text' value='" + rs.getString(5) + "' name='n5'></td>");
            out.println("</tr>");
              
            out.println("<tr>");
            out.println("<th colspan='2'>");
            out.println("<input type='submit' value='update' class='B'/>");
            out.println("</th>");
            out.println("</tr>");

            out.println("</table>");
            out.println("</form>");
            }
           
           else
           {
               out.println("invalid rno.");
           } 
            out.println("</center>");
            con.close();
        } 
        
        catch (Exception e)
        {
            out.println(e);
        }

        out.println("</div>");
        out.println("</body>");
        out.println("</html>");
    }
}
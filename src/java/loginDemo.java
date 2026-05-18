import java.io.*;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.sql.*;

@WebServlet("/loginDemo")
public class loginDemo extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        PrintWriter out = response.getWriter();
        String s1 = request.getParameter("UNAME");
        String s2 = request.getParameter("UPASS");

        out.println("<html><body>");
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/prj1", "root", "root");
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("select * from regis where UNAME='" + s1 + "' AND UPASS='" + s2 + "'");

            if (rs.next()) 
            {
                HttpSession session=request.getSession();
                session.setAttribute("un",s1);
               // Cookie ck =new Cookie("un","ram");
               // ck.setMaxAge(60*60);
               // response.addCookie(ck);
                
               response.sendRedirect("menudemo1");
            }
            con.close();
        } catch (Exception e) {
            out.println(e);
        }
        out.println("</body></html>");
    }
}
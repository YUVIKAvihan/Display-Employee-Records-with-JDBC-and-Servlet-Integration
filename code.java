// Part B: Display Employee Records with JDBC and Servlet
// (|). Database Setup
CREATE TABLE Employee (
  EmpID INT PRIMARY KEY,
  Name VARCHAR(100),
  Salary DECIMAL(10,2)
);

// (||). HTML Search Form (employeeSearch.html)
<form action="EmployeeServlet" method="post">
  Enter Employee ID: <input type="text" name="empid">
  <input type="submit" value="Search">
</form>

// (|||). Servlet (EmployeeServlet.java)
import java.io.*;
import java.sql.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class EmployeeServlet extends HttpServlet {
  protected void doPost(HttpServletRequest request, HttpServletResponse response)
      throws ServletException, IOException {
    response.setContentType("text/html");
    PrintWriter out = response.getWriter();
    String empid = request.getParameter("empid");

    try {
      Class.forName("com.mysql.cj.jdbc.Driver");
      Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/nimbus", "root", "password");

      Statement stmt = con.createStatement();
      ResultSet rs;

      if (empid != null && !empid.isEmpty()) {
        rs = stmt.executeQuery("SELECT * FROM Employee WHERE EmpID=" + empid);
      } else {
        rs = stmt.executeQuery("SELECT * FROM Employee");
      }

      out.println("<table border='1'><tr><th>EmpID</th><th>Name</th><th>Salary</th></tr>");
      while (rs.next()) {
        out.println("<tr><td>" + rs.getInt("EmpID") + "</td><td>" +
                    rs.getString("Name") + "</td><td>" +
                    rs.getDouble("Salary") + "</td></tr>");
      }
      out.println("</table>");
      con.close();
    } catch (Exception e) {
      out.println("Error: " + e.getMessage());
    }
  }
}



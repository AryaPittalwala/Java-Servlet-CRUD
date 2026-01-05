/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package myservlet;

import com.mysql.cj.xdevapi.Statement;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.CallableStatement;
import java.sql.ResultSet;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.sql.SQLException;

/**
 *
 * @author aryap
 */
@WebServlet("/servlet1")
public class NewServlet extends HttpServlet {

    
    private Connection getConnection() throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");
        return DriverManager.getConnection("jdbc:mysql://localhost:3306/CRUD?useSSL=false&allowPublicKeyRetrieval=true", "root", "Arya2005");
    }

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try (PrintWriter out = response.getWriter()) {
            String action = request.getParameter("action");
            if (action.equals("insert")) {
                insertUser(request, response);
                out.println("RECORD INSERTED");
            }
            else if (action.equals("update")) {
                updateUser(request,response);
                out.println("Record Updated");
            }
            else if(action.equals("delete")){
                deleteUser(request,response);
                out.println("Record Deleted");
            }
            else if(action.equals("view")){
                viewUser(response);
                
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

    private void insertUser(HttpServletRequest request, HttpServletResponse response) throws Exception {
        try (Connection con = getConnection()) {
            PreparedStatement ps = con.prepareStatement("insert into test025(name,email) values(?,?)");
            ps.setString(1, request.getParameter("name"));
            ps.setString(2, request.getParameter("email"));
            int row = ps.executeUpdate();
            response.getWriter().println("No of Records Inserted: " + row);

        }
    }

    private void updateUser(HttpServletRequest request, HttpServletResponse response)throws Exception {
        // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
        try(Connection con = getConnection()){
            PreparedStatement ps = con.prepareStatement("update test025 set name=? where email=?");
            ps.setString(1, request.getParameter("name"));
            ps.setString(2, request.getParameter("email"));
            int row = ps.executeUpdate();
            response.getWriter().println("No of Rows Updated: "+row);
            
        }
    }

    private void deleteUser(HttpServletRequest request, HttpServletResponse response)throws Exception{
        try(Connection con = getConnection()){
            PreparedStatement ps = con.prepareStatement("delete from test025 where name=? and email=?");
            ps.setString(1, request.getParameter("name"));
            ps.setString(2, request.getParameter("email"));
            int row = ps.executeUpdate();
            response.getWriter().println("No of Rows Deleted: "+row);
            
        }
    }

    private void viewUser(HttpServletResponse response)throws Exception{
        try(Connection con = getConnection()){
            PreparedStatement ps = con.prepareStatement("select * from test025");
            ResultSet rs =ps.executeQuery();
            response.getWriter().println("<html><body>");
            response.getWriter().println("<table border=1>");
            response.getWriter().println("<tr><th>NAME</th><th>EMAIL</th></tr>");
            
            while(rs.next()){
                response.getWriter().println("<tr><td>"+rs.getString("name")+"</td><td>"+rs.getString("email")+"</td></tr>");
            }
            
            response.getWriter().println("</table></body></html>");
            
            
        }
        catch(Exception e){
            e.printStackTrace();
        }
    }
    
    
    
    
    
    

}

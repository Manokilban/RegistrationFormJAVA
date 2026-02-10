 package registration_JEE;

import registration_JEE.dao.EmployeeDAO;
import registration_JEE.model.Employee;

import java.io.IOException;
import java.io.PrintWriter;

import com.registration.logic.EmployeeDAOLogic;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class RegisterServlet extends HttpServlet {

    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        // 1. Read parameters
        String name = req.getParameter("name");
        String email = req.getParameter("email");
        String address = req.getParameter("address");
        String phonenumber = req.getParameter("phonenumber");

        String ageParam = req.getParameter("age");

        int age = 0;
        if (ageParam != null && !ageParam.isEmpty()) {
            age = Integer.parseInt(ageParam);
        }

        // 2. Create Employee object (THIS WAS MISSING ❗)
        Employee emp = new Employee(name, email, address, phonenumber, age);

        // 3. DAO call //
        EmployeeDAO dao = new EmployeeDAOLogic();
        dao.addEmployee(emp);

        // 4. Response
        PrintWriter out = resp.getWriter();
        out.println("Hi " + name + ", Registration is Successful");

        System.out.println(emp);
    }
}
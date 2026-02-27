package uz.pdp.oshxona.servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import uz.pdp.oshxona.service.AuthUserService;

import java.io.IOException;

@WebServlet("/user/delete")
public class AuthUserDeleteServlet extends HttpServlet {

    private final AuthUserService service = AuthUserService.getInstance();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String id = req.getParameter("id");
        service.delete(id);
        resp.sendRedirect("/user");
    }
}

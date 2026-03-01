package uz.pdp.oshxona.servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import uz.pdp.oshxona.model.dto.AuthUserDto;
import uz.pdp.oshxona.service.AuthUserService;

import java.io.IOException;

@WebServlet(value = "/user/update")
public class AuthUserUpdateServlet extends HttpServlet {
    private final AuthUserService service = AuthUserService.getInstance();    ;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String id = req.getParameter("id");
        AuthUserDto user = service.get(id);
        req.setAttribute("user", user);
        req.getRequestDispatcher("/user/update.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

//        super.doPost(req, resp);
    }
}
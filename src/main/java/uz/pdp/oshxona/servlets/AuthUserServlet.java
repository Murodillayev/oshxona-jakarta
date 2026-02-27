package uz.pdp.oshxona.servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import uz.pdp.oshxona.model.dto.AuthUserCreateDto;
import uz.pdp.oshxona.model.dto.AuthUserDto;
import uz.pdp.oshxona.service.AuthUserService;

import java.io.IOException;
import java.util.List;

@WebServlet(value = "/user")
public class AuthUserServlet extends HttpServlet {
    private final AuthUserService service = AuthUserService.getInstance();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {


        List<AuthUserDto> users = service.getAll();
        req.setAttribute("users", users);

        req.getRequestDispatcher("/user/list.jsp").forward(req, resp);
    }
}

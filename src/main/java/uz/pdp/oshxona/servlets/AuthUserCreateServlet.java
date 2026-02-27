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

@WebServlet(value = "/user/create")
public class AuthUserCreateServlet extends HttpServlet {

    private final AuthUserService service = AuthUserService.getInstance();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        req.getRequestDispatcher("/user/create.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        String username = req.getParameter("username");
        String password = req.getParameter("password");
        String fullName = req.getParameter("fullName");

        AuthUserDto authUserDto = service.create(
                AuthUserCreateDto.builder()
                        .fullName(fullName)
                        .username(username)
                        .password(password)
                        .build()
                , req);

        if (authUserDto.getErrors() != null && !authUserDto.getErrors().isEmpty()) {
            req.setAttribute("errors", authUserDto.getErrors());
            resp.sendRedirect("/user/create");
        } else {
            resp.sendRedirect("/user");
        }

    }
}

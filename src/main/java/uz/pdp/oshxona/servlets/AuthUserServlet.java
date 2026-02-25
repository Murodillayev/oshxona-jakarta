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

@WebServlet(value = "/user")
public class AuthUserServlet extends HttpServlet {
    private final AuthUserService service = AuthUserService.getInstance();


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
        );

        if (authUserDto.getErrors().isEmpty()) {

            // redirect users page
        } else {

            req.setAttribute("errors", authUserDto.getErrors());
            //  // redirect register page
        }

        super.doPost(req, resp);
    }
}

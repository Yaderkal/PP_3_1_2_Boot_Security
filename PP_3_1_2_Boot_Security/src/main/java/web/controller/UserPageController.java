package web.controller;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import web.Dto.UserDto;
import web.model.User;
import web.repository.UserRepository;
import web.service.UserService;

@Controller
public class UserPageController {
    @GetMapping("/user")
    public String userPage() {
        return "user";
    }

}
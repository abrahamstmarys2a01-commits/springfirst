package controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class logincontroller {

    @GetMapping("/login/{name}/{password}")
    public String loginUser(@PathVariable String name,
                            @PathVariable String password) {

        if (name.equals("Admin") && password.equals("2345")) {
            return "login success";
        } else {
            return "login fail";
        }
    }
}

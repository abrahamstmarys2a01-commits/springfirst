package controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class employeeIDcontroller {

    @GetMapping("/employee/{id}/{name}")
    public String employee(@PathVariable String id,
                           @PathVariable String name) {
        return "Employee ID: " + id + ", Employee Name: " + name;
    }
}

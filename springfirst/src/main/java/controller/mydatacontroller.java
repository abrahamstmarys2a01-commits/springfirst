package controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class mydatacontroller {

    @GetMapping("/birth/{name}/{year}")
    public String birthYear(@PathVariable String name,
                            @PathVariable int year) {

        int age =   2025-year;

		return "your name is:"+name+"Your age is: " +age;
    }
}

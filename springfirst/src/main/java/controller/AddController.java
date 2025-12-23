package controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController

public class AddController {
	@GetMapping("/add")
	public String add(@RequestParam int a, @RequestParam int b) {;
	return "sum="+(a+b);
	}
	@GetMapping("/sub")
	public String sub(@RequestParam int a, @RequestParam int b) {;
	return "sum="+(a-b);
	}
	@GetMapping("/mul")
	public String mul(@RequestParam int a, @RequestParam int b) {;
	return "sum="+(a*b);
	}
	@GetMapping("/div")
	public String div(@RequestParam int a, @RequestParam int b) {;
	return "sum="+(a%b);
	}
	
}



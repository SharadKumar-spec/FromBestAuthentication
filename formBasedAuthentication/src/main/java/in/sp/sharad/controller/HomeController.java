package in.sp.sharad.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

	@GetMapping("/index")
	public String welcomeHome() {
		return "index";
	}

	@GetMapping("/admin")
	public String adminHome() {
		return "admin";
	}

	@GetMapping("/login")
	public String loginpage() {
		return "login";
	}

	@GetMapping("/member")
	public String memberHome() {
		return "member";
	}

}

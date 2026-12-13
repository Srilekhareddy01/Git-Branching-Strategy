package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/hello")
    public String hello() {
        return "Hello Version 1";
    }
    @GetMapping("/version")
    public String version(){
	    return "Hello Version 1.0";}
<<<<<<< HEAD
=======
    @GetMapping("/healthcheck")
    public String healthcheck(){
	    return "UP";}
>>>>>>> feature/health-check
}

package com.fifaliana.SpringBoot_CRUD;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Controller {

    @GetMapping("/hello")
    public String helloworld(){
        return "Premier API dans SpringBoot";
    }

}

package com.example.iniciandocomspring.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.iniciandocomspring.domain.User;
import com.example.iniciandocomspring.service.HelloWorldService;


@RestController//Indica que essa classe é um controller rest - não mantem o status da requisição - condensa as anotações @controller e @ResponseBody
@RequestMapping("/helloworld") //é um rest controller que escuta todas as requisições que chegar no end point /helloworld
public class HelloWorldController {

    @Autowired //substitui todo o construtor
    private HelloWorldService helloWorldService;

   /* public HelloWorldController(HelloWorldService helloWorldService){
        this.helloWorldService = helloWorldService;

    }*/ 
    
    @GetMapping //Responde no método GET
    public String helloWorld(){
        //return "Hello World"; //Agora isso vai ser passado pela classe de service
       return helloWorldService.helloWorld(" Gustavo");
    }

   @PostMapping("")
    public String helloWorldPost(@RequestBody User body) {
        
        return "Hello World "+body.getNome();
    }

   @PostMapping("/autenticar")
    public ResponseEntity<String> autenticar(@RequestBody User user) {
        if ("admin".equals(user.getNome()) && "teste@teste".equals(user.getEmail())) {
            return ResponseEntity.ok("Login ok");
        } else {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Usuário ou email inválidos");
        }
    }
    
    
}

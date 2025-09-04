package com.example.demo;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CalculatorController {

    @GetMapping("/calc/somar")
    public int soma(@RequestParam int a, @RequestParam int b){
        return a + b;
    }

    @GetMapping("/calc/subtrair")
    public int subtrair(@RequestParam int a, @RequestParam int b){
        return a - b;
    }

    @GetMapping("/calc/multiplicar")
    public int multiplicar(@RequestParam int a, @RequestParam int b){
        return a * b;
    }

    @GetMapping("/calc/dividir")
    public int dividir(@RequestParam int a, @RequestParam int b){
        return a / b;
    }

}

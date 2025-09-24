package com.example.demo.Controller;

import com.example.demo.Service.MathService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/math")
public class MathController {

    private final MathService mathService;

    public MathController(MathService mathService) {
        this.mathService = mathService;
    }

    @GetMapping("/add")
    public double add(@RequestParam double a, @RequestParam double b) {
        return mathService.add(a, b);
    }

    @GetMapping("/sub")
    public double sub(@RequestParam double a, @RequestParam double b) {
        return mathService.sub(a, b);
    }

    @GetMapping("/mul")
    public double mul(@RequestParam double a, @RequestParam double b) {
        return mathService.mul(a, b);
    }

    @GetMapping("/div")
    public double div(@RequestParam double a, @RequestParam double b) {
        return mathService.div(a,b);
}
}
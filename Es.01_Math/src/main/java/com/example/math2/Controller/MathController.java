package com.example.math2.Controller;

import com.example.math2.Service.MathService;
import com.example.math2.Service.Operazione;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/math")
public class MathController {

    private final MathService mathService;

    public MathController(MathService mathService) {
        this.mathService = mathService;
    }

    // 1. Query Params
    @GetMapping("/add")
    public double add(@RequestParam double a, @RequestParam double b) {
        return mathService.add(a, b);
    }

    @GetMapping("/sub")
    public double sub(@RequestParam double a, @RequestParam double b) {
        return mathService.sub(a, b);
    }

    // 2. Path Variable
    @GetMapping("/mul/{a}/{b}")
    public double mulPathVariable(@PathVariable double a, @PathVariable double b) {
        return mathService.mul(a, b);
    }

    @GetMapping("/div/{a}/{b}")
    public double divPathVariable(@PathVariable double a, @PathVariable double b) {
        return mathService.div(a, b);
    }

    // 3. JSON (Richiesta POST)
    @PostMapping("/add")
    public double addJson(@RequestBody Operazione operazione) {
        return mathService.add(operazione.getA(), operazione.getB());
    }

    @PostMapping("/sub")
    public double subJson(@RequestBody Operazione operazione) {
        return mathService.sub(operazione.getA(), operazione.getB());
    }
}
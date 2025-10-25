package com.yaseen.fancy.controller;

import com.yaseen.fancy.service.FancyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/fancy")
public class FancyController {

    @Autowired
    private FancyService fancyService;

    @GetMapping("/rate")
    public double getFancinessRating(@RequestParam String number) {
        if (number == null || !number.matches("\\d{4}")) {
            throw new IllegalArgumentException("Invalid input: number must be exactly 4 digits");
        }
        return fancyService.calculateFancyRating(number);
    }
}

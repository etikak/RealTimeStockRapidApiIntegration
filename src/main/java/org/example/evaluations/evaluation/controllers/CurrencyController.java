package org.example.evaluations.evaluation.controllers;

import java.util.List;

import org.example.evaluations.evaluation.models.News;
import org.example.evaluations.evaluation.services.ICurrencyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/currency")
public class CurrencyController {

    @Autowired
    private ICurrencyService currencyService;

     
     @GetMapping("/conversionNews")
     public List<News> getCurrencyNews(@RequestParam(required = true) String from_symbol, @RequestParam(required = true) String to_symbol) {
         return currencyService.getCurrencyNews(from_symbol,to_symbol);
     }
}


package org.example.evaluations.evaluation.controllers;

import java.util.List;

import org.example.evaluations.evaluation.models.CashFlow;
import org.example.evaluations.evaluation.models.News;
import org.example.evaluations.evaluation.services.IStockService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/company")
public class CompanyController {

    @Autowired
    private IStockService companyService;

    @GetMapping("/stockNews")
    public List<News> getCompanyStockNews(@RequestParam String symbol )
    {
        return companyService.getStockNews(symbol);
    }
    @GetMapping("/cashFlow")
    public List<CashFlow> getCompanyCashFlow(@RequestParam(required = true) String symbol) {
        return companyService.getCompanyCashFlow(symbol);
    }
}

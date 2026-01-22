package org.example.evaluations.evaluation.services;

import org.example.evaluations.evaluation.dtos.RealTimeCashFlowResult;
import org.example.evaluations.evaluation.dtos.RealTimeNewsResult;
import org.example.evaluations.evaluation.models.CashFlow;
import org.example.evaluations.evaluation.models.News;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;


import java.util.List;

@Service
public class CompanyStockService implements IStockService {

    @Autowired
    private RestTemplateBuilder restTemplateBuilder;
    public List<News> getStockNews(String symbol) {
        String url = "https://real-time-finance-data.p.rapidapi.com/stock-news?symbol={symbol}";
        RealTimeNewsResult result = fetchData(url, symbol, RealTimeNewsResult.class);
        return result.getData().getNews();
    }
    public List<CashFlow> getCompanyCashFlow(String symbol) {
        String url = "https://real-time-finance-data.p.rapidapi.com/company-cash-flow?symbol={symbol}";
        RealTimeCashFlowResult result = fetchData(url, symbol, RealTimeCashFlowResult.class);
        return result.getData().getCash_flow();
    }

    private <R> R fetchData(String url, String symbol, Class<R> responseType) {
        RestTemplate restTemplate = restTemplateBuilder.build();
        HttpHeaders headers = new HttpHeaders();
        headers.set("x-rapidapi-key", "8cc49232acmshc27ade12c94a282p1b6131jsn79a8c1039706");
        HttpEntity<String> entity = new HttpEntity<>(headers);
        ResponseEntity<R> responseEntity = restTemplate.exchange(url, HttpMethod.GET, entity, responseType, symbol);
        return responseEntity.getBody();
    }
}

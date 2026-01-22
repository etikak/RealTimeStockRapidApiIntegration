package org.example.evaluations.evaluation.services;

import org.example.evaluations.evaluation.dtos.RealTimeNewsResult;
import org.example.evaluations.evaluation.models.News;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.stereotype.Service;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Service
public class CurrencyNewsService implements ICurrencyService {
    @Autowired
    private RestTemplateBuilder restTemplateBuilder;
    public List<News> getCurrencyNews(String fromCurrency, String toCurrency) {
        String url = "https://real-time-finance-data.p.rapidapi.com/currency-news?from_symbol={currency1}&to_symbol={currency2}";
        RealTimeNewsResult realTimeNewsResult = fetchData(url, fromCurrency, toCurrency, RealTimeNewsResult.class);
        return realTimeNewsResult.getData().getNews();
    }

    private <R> R fetchData(String url, String fromCurrency,String toCurrency, Class<R> responseType) {
        RestTemplate restTemplate = restTemplateBuilder.build();
        HttpHeaders headers = new HttpHeaders();
        headers.set("x-rapidapi-key", "8cc49232acmshc27ade12c94a282p1b6131jsn79a8c1039706");
        HttpEntity<String> entity = new HttpEntity<>(headers);
        ResponseEntity<R> responseEntity = restTemplate.exchange(url, HttpMethod.GET, entity, responseType, fromCurrency, toCurrency);
        return responseEntity.getBody();
    }

   
}

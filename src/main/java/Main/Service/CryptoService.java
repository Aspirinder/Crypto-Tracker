package Main.Service;


import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.math.BigDecimal;
import java.util.Map;

@Service
public class CryptoService {

    private final WebClient webClient =  WebClient.create("https://api.binance.com/api/v3");

    @Cacheable("prices")
    public BigDecimal getPrice(String symbol) {
        return webClient.get().uri(uriBuilder ->  uriBuilder.path("/ticker/price")
                .queryParam("symbol", symbol.toUpperCase() + "USDT").build())
                .retrieve().bodyToMono(Map.class).map(response -> {
                    String price = (String) response.get("price");
                    return new BigDecimal(price);
                }).block();
    }
}

package cl.duoc.venta.configurations;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class WebClientConfig {

    @Bean
    public WebClient webCliente(){
        return WebClient.builder()
        .baseUrl("http://localhost:8083") // aca va el puerto del otro microservicio que estoy apuntando
        .build();
    }

    
}

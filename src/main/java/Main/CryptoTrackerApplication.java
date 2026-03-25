package Main;

import Main.Entity.User;
import Main.Repository.UserRepository;
import Main.Service.CryptoService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.context.annotation.Bean;

import java.math.BigDecimal;

@SpringBootApplication
@EnableCaching
public class CryptoTrackerApplication {

    public static void main(String[] args) {
        SpringApplication.run(CryptoTrackerApplication.class, args);
    }


    @Bean
    public CommandLineRunner initData(UserRepository userRepository, CryptoService cryptoService) {
        return (args) -> {
            if (userRepository.count() == 0) {
                User user = new User();
                user.setEmail("admin@crypto.com");
                user.setTotalBalance(BigDecimal.ZERO);
                userRepository.save(user);
            }

            BigDecimal btcPrice = cryptoService.getPrice("BTC");
            System.out.println("Bitcoin: $" + btcPrice);
        };
    }
}

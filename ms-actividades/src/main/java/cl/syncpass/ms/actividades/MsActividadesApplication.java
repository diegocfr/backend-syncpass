package cl.syncpass.ms.actividades;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.security.servlet.UserDetailsServiceAutoConfiguration;

@SpringBootApplication(exclude = UserDetailsServiceAutoConfiguration.class)
public class MsActividadesApplication {
    public static void main(String[] args) {
        SpringApplication.run(MsActividadesApplication.class, args);
    }
}

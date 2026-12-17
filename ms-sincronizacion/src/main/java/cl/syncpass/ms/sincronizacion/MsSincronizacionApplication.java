package cl.syncpass.ms.sincronizacion;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.security.servlet.UserDetailsServiceAutoConfiguration;

@SpringBootApplication(exclude = UserDetailsServiceAutoConfiguration.class)
public class MsSincronizacionApplication {
    public static void main(String[] args) {
        SpringApplication.run(MsSincronizacionApplication.class, args);
    }
}

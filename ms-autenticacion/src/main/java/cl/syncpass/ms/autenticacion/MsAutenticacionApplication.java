package cl.syncpass.ms.autenticacion;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.security.servlet.UserDetailsServiceAutoConfiguration;

@SpringBootApplication(exclude = UserDetailsServiceAutoConfiguration.class)
public class MsAutenticacionApplication {
    public static void main(String[] args) {
        SpringApplication.run(MsAutenticacionApplication.class, args);
    }
}

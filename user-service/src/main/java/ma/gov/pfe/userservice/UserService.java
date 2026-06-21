package ma.gov.pfe.userservice;

import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.core.env.Environment;

import java.net.UnknownHostException;

@SpringBootApplication
@Slf4j
public class UserService {

    public static void main(String[] args) throws UnknownHostException {

        SpringApplication app = new SpringApplication(UserService.class);
        Environment env = app.run(args).getEnvironment();

        String port = env.getProperty("server.port");

        log.info("""
                Access URLs:
                Swagger UI:            http://127.0.0.1:%s/swagger-ui/index.html
                H2 Console:            http://127.0.0.1:%s/h2-console
                """.formatted(port, port));
    }
}

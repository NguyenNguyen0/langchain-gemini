package main.langchaingemini;

import io.github.cdimascio.dotenv.Dotenv;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class LangchainGeminiApplication {

    public static void main(String[] args) {
        Dotenv.load().entries().forEach(dotenvEntry -> {
            System.setProperty(dotenvEntry.getKey(), dotenvEntry.getValue());
        });

        System.setProperty("user.timezone", "Asia/Ho_Chi_Minh");
        SpringApplication.run(LangchainGeminiApplication.class, args);
    }

}

package SimpleMoneyTransfer.System.example.SimpleMoneyTransferSystem;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SimpleMoneyTransferSystemApplication {

	public static void main(String[] args) {
		SpringApplication.run(SimpleMoneyTransferSystemApplication.class, args);
		System.out.println("=================================");
		System.out.println("💰 Money Transfer System Started!");
		System.out.println("📊 H2 Console: http://localhost:8080/h2-console");
		System.out.println("🚀 API Docs: http://localhost:8080/api");
		System.out.println("=================================");

	}

}

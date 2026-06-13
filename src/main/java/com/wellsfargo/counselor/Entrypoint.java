package com.wellsfargo.counselor;

import com.wellsfargo.counselor.entity.Advisor;
import com.wellsfargo.counselor.entity.Client;
import com.wellsfargo.counselor.entity.Portfolio;
import com.wellsfargo.counselor.entity.Security;
import com.wellsfargo.counselor.repository.AdvisorRepository;
import com.wellsfargo.counselor.repository.ClientRepository;
import com.wellsfargo.counselor.repository.PortfolioRepository;
import com.wellsfargo.counselor.repository.SecurityRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.time.LocalDateTime;

@SpringBootApplication
public class Entrypoint {

    public static void main(String[] args) {
        SpringApplication.run(Entrypoint.class, args);
    }

    @Bean
    public CommandLineRunner demo(
            AdvisorRepository advisorRepository,
            ClientRepository clientRepository,
            PortfolioRepository portfolioRepository,
            SecurityRepository securityRepository
    ) {
        return args -> {
            System.out.println("==================================================");
            System.out.println("RUNNING WELLS FARGO TASK 2 DATA MODEL DEMO...");
            System.out.println("==================================================");

            // 1. Create and save Advisor
            Advisor advisor = new Advisor("John", "Doe", "123 Financial Way", "555-0199", "john.doe@wellsfargo.com");
            advisorRepository.save(advisor);
            System.out.println("Saved Advisor: ID=" + advisor.getAdvisorId() + ", Name=" + advisor.getFirstName() + " " + advisor.getLastName());

            // 2. Create and save Client linked to Advisor
            Client client = new Client("Jane", "Smith", "jane.smith@client.com", "555-0244", LocalDateTime.now(), advisor);
            clientRepository.save(client);
            System.out.println("Saved Client: ID=" + client.getClientId() + ", Name=" + client.getFirstName() + " " + client.getLastName() + ", Advisor ID=" + client.getAdvisor().getAdvisorId());

            // 3. Create and save Portfolio linked to Client
            Portfolio portfolio = new Portfolio("Retirement Fund", LocalDateTime.now(), client);
            portfolioRepository.save(portfolio);
            System.out.println("Saved Portfolio: ID=" + portfolio.getPortfolioId() + ", Name=" + portfolio.getPortfolioName() + ", Client ID=" + portfolio.getClient().getClientId());

            // 4. Create and save Security linked to Portfolio
            Security security = new Security("Wells Fargo Core Stock", "Equities", LocalDateTime.now(), 45.50, 100, portfolio);
            securityRepository.save(security);
            System.out.println("Saved Security: ID=" + security.getSecurityId() + ", Name=" + security.getSecurityName() + ", Price=$" + security.getPurchasePrice() + ", Quantity=" + security.getQuantity() + ", Portfolio ID=" + security.getPortfolio().getPortfolioId());

            System.out.println("==================================================");
            System.out.println("DEMO COMPLETED SUCCESSFULLY!");
            System.out.println("==================================================");
        };
    }
}


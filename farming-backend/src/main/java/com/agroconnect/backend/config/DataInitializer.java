package com.agroconnect.backend.config;

import com.agroconnect.backend.model.Article;
import com.agroconnect.backend.model.Initiative;
import com.agroconnect.backend.model.User;
import com.agroconnect.backend.repository.ArticleRepository;
import com.agroconnect.backend.repository.InitiativeRepository;
import com.agroconnect.backend.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final ArticleRepository articleRepository;
    private final InitiativeRepository initiativeRepository;
    private final PasswordEncoder passwordEncoder;

    public DataInitializer(UserRepository userRepository, ArticleRepository articleRepository, InitiativeRepository initiativeRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.articleRepository = articleRepository;
        this.initiativeRepository = initiativeRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) throws Exception {
        if (userRepository.count() == 0) {
            User admin = new User();
            admin.setName("Admin User");
            admin.setEmail("admin@agro.com");
            admin.setPassword(passwordEncoder.encode("admin123"));
            admin.setRole("admin");
            userRepository.save(admin);

            User farmer = new User();
            farmer.setName("Ravi Kumar");
            farmer.setEmail("farmer@agro.com");
            farmer.setPassword(passwordEncoder.encode("farmer123"));
            farmer.setRole("farmer");
            farmer.setLocation("Punjab, India");
            userRepository.save(farmer);
        }

        if (articleRepository.count() == 0) {
            createArticle("Crop Science", "Modern Techniques for Wheat Cultivation", "Dr. Meena Sharma", "6 min", "Comprehensive guide on adapts wheat farming for water-scarce regions.");
            createArticle("Finance", "Government Subsidies & Schemes 2026", "Agri Ministry", "4 min", "Complete list of central and state government schemes for farmers.");
        }

        if (initiativeRepository.count() == 0) {
            createInitiative("Farmer-to-Consumer Direct Link", "Market", "Active", 1240);
            createInitiative("Organic Farming Cluster Initiative", "Organic", "Active", 874);
        }
    }

    private void createArticle(String tag, String title, String author, String readTime, String desc) {
        Article a = new Article();
        a.setTag(tag);
        a.setTitle(title);
        a.setAuthor(author);
        a.setReadTime(readTime);
        a.setDescription(desc);
        a.setDateStr("Feb 20, 2026");
        articleRepository.save(a);
    }

    private void createInitiative(String title, String sector, String status, int participants) {
        Initiative i = new Initiative();
        i.setTitle(title);
        i.setSector(sector);
        i.setStatus(status);
        i.setParticipants(participants);
        initiativeRepository.save(i);
    }
}

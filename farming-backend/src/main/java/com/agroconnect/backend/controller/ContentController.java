package com.agroconnect.backend.controller;

import com.agroconnect.backend.model.Article;
import com.agroconnect.backend.model.Initiative;
import com.agroconnect.backend.repository.ArticleRepository;
import com.agroconnect.backend.repository.InitiativeRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/content")
public class ContentController {

    private final ArticleRepository articleRepository;
    private final InitiativeRepository initiativeRepository;

    public ContentController(ArticleRepository articleRepository, InitiativeRepository initiativeRepository) {
        this.articleRepository = articleRepository;
        this.initiativeRepository = initiativeRepository;
    }

    @GetMapping("/articles")
    public ResponseEntity<List<Article>> getAllArticles() {
        return ResponseEntity.ok(articleRepository.findAll());
    }

    @PostMapping("/articles")
    public ResponseEntity<Article> createArticle(@RequestBody Article article) {
        return ResponseEntity.ok(articleRepository.save(article));
    }

    @GetMapping("/initiatives")
    public ResponseEntity<List<Initiative>> getAllInitiatives() {
        return ResponseEntity.ok(initiativeRepository.findAll());
    }

    @PostMapping("/initiatives")
    public ResponseEntity<Initiative> createInitiative(@RequestBody Initiative initiative) {
        return ResponseEntity.ok(initiativeRepository.save(initiative));
    }
}

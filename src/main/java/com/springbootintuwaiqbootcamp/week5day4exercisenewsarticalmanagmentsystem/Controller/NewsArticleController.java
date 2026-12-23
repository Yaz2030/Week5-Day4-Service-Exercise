package com.springbootintuwaiqbootcamp.week5day4exercisenewsarticalmanagmentsystem.Controller;

import com.springbootintuwaiqbootcamp.week5day4exercisenewsarticalmanagmentsystem.Api.ApiResponse;
import com.springbootintuwaiqbootcamp.week5day4exercisenewsarticalmanagmentsystem.Model.NewsArticle;
import com.springbootintuwaiqbootcamp.week5day4exercisenewsarticalmanagmentsystem.Service.NewsArticleService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("api/v1/news-article")
@RequiredArgsConstructor
public class NewsArticleController {
    private final NewsArticleService newsArticleService;


    @GetMapping("/get")
    public ResponseEntity<?> getAllNews(){
        return ResponseEntity.status(200).body(newsArticleService.getAllNewsArticles());
    }

    @PostMapping("add")
    public ResponseEntity<?> addNewsArticle(@RequestBody @Valid NewsArticle newsArticle, Errors errors){
        if (errors.hasErrors()){
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }
        newsArticleService.addNewsArticle(newsArticle);
        return ResponseEntity.status(200).body(new ApiResponse("News Article Added"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateNewsِArticle(@PathVariable String id, @RequestBody @Valid NewsArticle newsArticle, Errors errors){
        if (errors.hasErrors()){
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }

        if (newsArticleService.updateNewsArticle(id, newsArticle)){
            return ResponseEntity.status(200).body(new ApiResponse("News Article updated"));
        }

        return ResponseEntity.status(404).body(new ApiResponse("News article is not found"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteNewsArticle(@PathVariable String id){
        if (newsArticleService.deleteNewsArticle(id)){
            return ResponseEntity.status(200).body(new ApiResponse("News article deleted"));
        }
        return ResponseEntity.status(404).body(new ApiResponse("News Article is not found!"));
    }


    @PutMapping("/publish/{id}")
    public ResponseEntity<?> publishNewsArticle(@PathVariable String id) {

        int result = newsArticleService.publishNewsArticle(id);

        if (result == 1) {
            return ResponseEntity.status(400).body(new ApiResponse("The news article is already published"));

        } else if (result == 2) {
            return ResponseEntity.status(200).body(new ApiResponse("News article published successfully"));

        } else {
            return ResponseEntity.status(404).body(new ApiResponse("News article is not found"));
        }
    }

    @GetMapping("get-published")
    public ResponseEntity<?> getPublishedList(){
        ArrayList<NewsArticle> publishedList = newsArticleService.getPuplishedlist();
        if (publishedList.isEmpty()){
            return ResponseEntity.status(404).body(new ApiResponse("Not found any published news article"));
        }
        return ResponseEntity.status(200).body(publishedList);
    }

    @GetMapping("/get-by-category/{category}")
    public ResponseEntity<?> getNewsArticleByCategory(@PathVariable String category){
        ArrayList<NewsArticle> newsArticlesByCategory = newsArticleService.getNewsArticleByCategory(category);

        if (newsArticlesByCategory.isEmpty()){
            return ResponseEntity.status(404).body(new ApiResponse("Any news article with defined category Not found"));
        }

        return ResponseEntity.status(200).body(newsArticlesByCategory);
    }
}

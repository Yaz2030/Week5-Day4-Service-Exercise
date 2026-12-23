package com.springbootintuwaiqbootcamp.week5day4exercisenewsarticalmanagmentsystem.Model;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
public class NewsArticle {
    @NotEmpty(message = "ID cannot be empty")
    private String ID;

    @NotEmpty(message = "title cannot be empty")
    @Size(max = 100, message = "maximum length of title is 100 characters")
    private String title;

    @NotEmpty(message = "author cannot be null")
    @Size(min = 5, max = 20, message = "author's length must be between 5 - 20")
    private String author;

    @NotEmpty(message = "content cannot be empty")
    @Size(min = 201, message = "content must be more than 200 characters")
    private String content;

    @NotEmpty(message = "category cannot be null")
    @Pattern(regexp = "^(politics|sports|technology)$",
            message = "Category must be one of ( politics / sports / technology ) only")
    private String category;

    @NotEmpty(message = "imageURL cannot be empty")
    private String imageUrl;

    private Boolean published = false;

    @NotNull(message = "published date cannot be empty")
    @FutureOrPresent(message = "published date must be in the future or present only")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss") // should handle the error format
    private LocalDateTime publishedDate;
}

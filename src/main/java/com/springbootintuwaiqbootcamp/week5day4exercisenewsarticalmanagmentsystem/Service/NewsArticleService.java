package com.springbootintuwaiqbootcamp.week5day4exercisenewsarticalmanagmentsystem.Service;

import com.springbootintuwaiqbootcamp.week5day4exercisenewsarticalmanagmentsystem.Model.NewsArticle;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class NewsArticleService {
    ArrayList<NewsArticle> newsArticleArrayList = new ArrayList<>();

    public ArrayList<NewsArticle> getAllNewsArticles(){
        return newsArticleArrayList;
    }

    public void addNewsArticle(NewsArticle newsArticle){
        if (newsArticle.getPublished() == null) {
            newsArticle.setPublished(false);
        }
        newsArticleArrayList.add(newsArticle);
    }

    public boolean updateNewsArticle(String id, NewsArticle newsArticle){
        for (NewsArticle oldNews : newsArticleArrayList){
            if (oldNews.getID().equalsIgnoreCase(id)){
                newsArticle.setID(oldNews.getID());
                newsArticle.setPublished(oldNews.getPublished());
                newsArticleArrayList.set(newsArticleArrayList.indexOf(oldNews), newsArticle);

                return true;
            }
        }
        return false;
    }

    public boolean deleteNewsArticle(String id){
        for (NewsArticle newsArticle : newsArticleArrayList){
            if (newsArticle.getID().equalsIgnoreCase(id)){
                newsArticleArrayList.remove(newsArticle);
                return true;
            }
        }
        return false;
    }

    public int publishNewsArticle(String id){
        for (NewsArticle news : newsArticleArrayList){
            if (news.getID().equalsIgnoreCase(id)){
                if (news.getPublished()){
                    return 1; //1 = already published.
                }
                news.setPublished(true);
                return 2; // News Article published successfully
            }
        }
        return 3; // Not found
    }


    public ArrayList<NewsArticle> getPuplishedlist(){
        ArrayList<NewsArticle> publishedList = new ArrayList<>();

        for (NewsArticle newsArticle : newsArticleArrayList){
            if (newsArticle.getPublished()){
                publishedList.add(newsArticle);
            }
        }
        return publishedList;
    }


    public ArrayList<NewsArticle> getNewsArticleByCategory(String category){
        ArrayList<NewsArticle> newsArticlesByCategory = new ArrayList<>();

        for (NewsArticle newsArticle : newsArticleArrayList){
            if (newsArticle.getCategory().equalsIgnoreCase(category)){
                newsArticlesByCategory.add(newsArticle);
            }
        }
        return newsArticlesByCategory;
    }
}

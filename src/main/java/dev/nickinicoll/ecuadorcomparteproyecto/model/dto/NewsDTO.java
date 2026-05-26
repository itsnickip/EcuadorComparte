package dev.nickinicoll.ecuadorcomparteproyecto.model.dto;

import dev.nickinicoll.ecuadorcomparteproyecto.model.constant.NewsState;
import dev.nickinicoll.ecuadorcomparteproyecto.model.entity.News;

import java.time.LocalDate;

public record NewsDTO(
        String title,
        String summary,
        String content,
        String imageUrl,
        String author,
        LocalDate publicationDate,
        NewsState state
) {
    public News toEntity() {
        News news = new News();
        news.setTitle(title);
        news.setSummary(summary);
        news.setContent(content);
        news.setImageUrl(imageUrl);
        news.setAuthor(author);
        news.setPublicationDate(publicationDate);
        news.setState(state);
        return news;
    }
}

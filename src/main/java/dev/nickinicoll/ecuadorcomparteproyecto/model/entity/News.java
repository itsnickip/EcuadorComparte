package dev.nickinicoll.ecuadorcomparteproyecto.model.entity;

import dev.nickinicoll.ecuadorcomparteproyecto.model.constant.NewsState;
import dev.nickinicoll.ecuadorcomparteproyecto.model.dto.NewsDTO;
import jakarta.persistence.*;

import java.time.LocalDate;
@Entity
@Table(name = "news")
public class News {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    @Column(columnDefinition = "TEXT")
    private String summary;

    @Column(columnDefinition = "TEXT")
    private String content;

    @Column(name = "image_url")
    private String imageUrl;

    private String author;

    @Column(name = "publication_date")
    private LocalDate publicationDate;

    @Enumerated(EnumType.STRING)
    private NewsState state;

    public News() {}

    public Long getId() { return id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getSummary() { return summary; }
    public void setSummary(String summary) { this.summary = summary; }

    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }

    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }

    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }

    public LocalDate getPublicationDate() { return publicationDate; }
    public void setPublicationDate(LocalDate publicationDate) { this.publicationDate = publicationDate; }

    public NewsState getState() { return state; }
    public void setState(NewsState state) { this.state = state; }

    public void replaceFieldsWith(NewsDTO dto) {
        setTitle(dto.title());
        setSummary(dto.summary());
        setContent(dto.content());
        setImageUrl(dto.imageUrl());
        setAuthor(dto.author());
        setPublicationDate(dto.publicationDate());
        setState(dto.state());
    }
}

package org.utsav.web.popcorn.entity;

import jakarta.persistence.*;
import org.utsav.web.popcorn.converter.GenreSetConverter;
import org.utsav.web.popcorn.enums.Genre;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "movies")
public class Movie {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "movie_name", nullable = false, length = 150)
    private String movieName;

    @Column(name = "title", nullable = false, length = 200)
    private String title;

    @Column(name = "description", columnDefinition = "TEXT")
    private String description;

    @Convert(converter = GenreSetConverter.class)
    @Column(name = "genre", nullable = false, columnDefinition = "SET('ACTION','COMEDY','DRAMA','HORROR','SCI_FI','THRILLER','ROMANCE','ANIMATION','DOCUMENTARY')")
    private Set<Genre> genre = new HashSet<>();

    @Column(name = "image_url", length = 500)
    private String imageUrl;

    @Column(name = "released_date")
    private LocalDate releasedDate;

    @Column(name = "rating", precision = 3, scale = 1)
    private BigDecimal rating;

    @Column(name = "created_by")
    private Integer createdBy;

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    public Movie() {
    }

    public Movie(Integer id, String movieName, String title, String description, Set<Genre> genre,
                 String imageUrl, LocalDate releasedDate, BigDecimal rating,
                 Integer createdBy, LocalDateTime createdAt) {
        this.id = id;
        this.movieName = movieName;
        this.title = title;
        this.description = description;
        this.genre = genre;
        this.imageUrl = imageUrl;
        this.releasedDate = releasedDate;
        this.rating = rating;
        this.createdBy = createdBy;
        this.createdAt = createdAt;
    }

    @PrePersist
    protected void onCreate() {
        if (this.createdAt == null) {
            this.createdAt = LocalDateTime.now();
        }
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getMovieName() {
        return movieName;
    }

    public void setMovieName(String movieName) {
        this.movieName = movieName;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Set<Genre> getGenre() {
        return genre;
    }

    public void setGenre(Set<Genre> genre) {
        this.genre = genre;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public LocalDate getReleasedDate() {
        return releasedDate;
    }

    public void setReleasedDate(LocalDate releasedDate) {
        this.releasedDate = releasedDate;
    }

    public BigDecimal getRating() {
        return rating;
    }

    public void setRating(BigDecimal rating) {
        this.rating = rating;
    }

    public Integer getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(Integer createdBy) {
        this.createdBy = createdBy;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    @Override
    public String toString() {
        return "Movie{" +
                "id=" + id +
                ", movieName='" + movieName + '\'' +
                ", title='" + title + '\'' +
                ", genre=" + genre +
                ", releasedDate=" + releasedDate +
                ", rating=" + rating +
                ", createdBy=" + createdBy +
                ", createdAt=" + createdAt +
                '}';
    }
}
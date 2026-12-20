package org.utsav.web.popcorn.dao;

import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;
import org.utsav.web.popcorn.entity.Movie;
import org.utsav.web.popcorn.exception.movie.MovieAlreadyExistsException;
import org.utsav.web.popcorn.exception.movie.MovieNotFoundException;
import org.utsav.web.popcorn.repository.IMovieRepository;

import java.util.Iterator;
import java.util.Optional;

@Component
public class MovieDAO implements IMovieDAO {

    @Autowired
    IMovieRepository movieRepository;

    public Iterator<Movie> getAllMovies() {
        return movieRepository.findAll().iterator();
    }

    public Iterator<Movie> getMoviePage(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<Movie> moviePage = movieRepository.findAll(pageable);
        return moviePage.iterator();
    }

    public void addMovie(Movie movie) {
        Optional<Movie> existing = movieRepository.findByMovieName(movie.getMovieName());
        if (existing.isPresent())
            throw new MovieAlreadyExistsException("Movie already exists with name: " + movie.getMovieName());
        movieRepository.save(movie);
    }

    public void updateMovie(int id, Movie movie) throws EntityNotFoundException {
        Movie existing = movieRepository.findById(id).orElseThrow(() -> new MovieNotFoundException("Movie not found with id: " + id));

        if (movie.getMovieName() != null) existing.setMovieName(movie.getMovieName());
        if (movie.getTitle() != null) existing.setTitle(movie.getTitle());
        if (movie.getDescription() != null) existing.setDescription(movie.getDescription());
        if (movie.getGenre() != null && !movie.getGenre().isEmpty()) existing.setGenre(movie.getGenre());
        if (movie.getImageUrl() != null) existing.setImageUrl(movie.getImageUrl());
        if (movie.getReleasedDate() != null) existing.setReleasedDate(movie.getReleasedDate());
        if (movie.getRating() != null) existing.setRating(movie.getRating());

        movieRepository.save(existing);
    }

    public void deleteMovie(int id) throws EntityNotFoundException {
        if (!movieRepository.existsById(id)) {
            throw new MovieNotFoundException("Movie not found with id: " + id);
        }
        movieRepository.deleteById(id);
    }
}

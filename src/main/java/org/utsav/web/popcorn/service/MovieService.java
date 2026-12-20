package org.utsav.web.popcorn.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.utsav.web.popcorn.dao.IMovieDAO;
import org.utsav.web.popcorn.dto.MovieDTO;
import org.utsav.web.popcorn.entity.Movie;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

@Service
public class MovieService implements IMovieService {

    @Autowired
    IMovieDAO movieDAO;

    @Override
    public Iterator<MovieDTO> getAllMovies() {
        Iterator<Movie> movies = movieDAO.getAllMovies();
        ArrayList<MovieDTO> movieDTOList = new ArrayList<>();
        while (movies.hasNext()) {
            movieDTOList.add(toDTO(movies.next()));
        }
        return movieDTOList.iterator();
    }

    @Override
    public Iterator<MovieDTO> getMoviePage(int page, int size) {
        Iterator<Movie> movies = movieDAO.getMoviePage(page, size);
        ArrayList<MovieDTO> movieDTOList = new ArrayList<>();
        while (movies.hasNext()) {
            movieDTOList.add(toDTO(movies.next()));
        }
        return movieDTOList.iterator();
    }

    @Override
    public void addMovie(MovieDTO movieDTO) {
        movieDAO.addMovie(toEntity(movieDTO));
    }

    @Override
    public void updateMovie(int id, MovieDTO movieDTO) {
        movieDAO.updateMovie(id, toEntity(movieDTO));
    }

    @Override
    public void deleteMovie(int id) {
        movieDAO.deleteMovie(id);
    }

    private Movie toEntity(MovieDTO dto) {
        Movie movie = new Movie();
        movie.setMovieName(dto.movieName());
        movie.setTitle(dto.title());
        movie.setDescription(dto.description());
        movie.setGenre(dto.genre() != null ? new HashSet<>(dto.genre()) : new HashSet<>());
        movie.setImageUrl(dto.imageUrl());
        movie.setReleasedDate(dto.releasedDate());
        movie.setRating(dto.rating());
        movie.setCreatedBy(dto.createdBy());
        return movie;
    }

    private MovieDTO toDTO(Movie movie) {
        return new MovieDTO(
                movie.getId(),
                movie.getMovieName(),
                movie.getTitle(),
                movie.getDescription(),
                movie.getGenre(),
                movie.getImageUrl(),
                movie.getReleasedDate(),
                movie.getRating(),
                movie.getCreatedBy(),
                movie.getCreatedAt()
        );
    }
}

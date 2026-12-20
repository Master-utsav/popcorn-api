package org.utsav.web.popcorn.service;

import org.utsav.web.popcorn.dto.MovieDTO;

import java.util.Iterator;

public interface IMovieService {
    Iterator<MovieDTO> getAllMovies();

    Iterator<MovieDTO> getMoviePage(int pageNumber, int size);

    void addMovie(MovieDTO movieDTO);

    void updateMovie(int id, MovieDTO movieDTO);

    void deleteMovie(int id);
}

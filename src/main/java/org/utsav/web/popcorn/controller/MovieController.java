package org.utsav.web.popcorn.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import org.utsav.web.popcorn.dto.ApiResponse;
import org.utsav.web.popcorn.dto.MovieDTO;
import org.utsav.web.popcorn.enums.ResponseType;
import org.utsav.web.popcorn.service.IMovieService;

import java.util.Iterator;

@RestController
@RequestMapping("/movie")
public class MovieController {

    @Autowired
    IMovieService movieService;

    @GetMapping
    public ResponseEntity<ApiResponse<Iterator<MovieDTO>>> moviesGetMapper() {
        Iterator<MovieDTO> movies = movieService.getAllMovies();
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(new ApiResponse<>(HttpStatus.OK.value(), ResponseType.SUCCESS, "Movies fetched successfully", movies));
    }

    @GetMapping("/{pageNumber}/{size}")
    public ResponseEntity<ApiResponse<Iterator<MovieDTO>>> moviePagesGetMapper(@PathVariable("pageNumber") Integer pageNumber, @PathVariable("size") Integer size) {
        Iterator<MovieDTO> movies = movieService.getMoviePage(pageNumber, size);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(new ApiResponse<>(HttpStatus.OK.value(), ResponseType.SUCCESS, "Movies fetched successfully", movies));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<MovieDTO>> moviesPostMapper(@RequestBody MovieDTO movieDTO) {
        movieService.addMovie(movieDTO);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(new ApiResponse<>(HttpStatus.CREATED.value(), ResponseType.SUCCESS, "Movie added successfully", movieDTO));
    }


    @PatchMapping("/{id}")
    public ResponseEntity<ApiResponse<MovieDTO>> moviesPatchMapper(@PathVariable int id, @RequestBody MovieDTO movieDTO) {
        movieService.updateMovie(id, movieDTO);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(new ApiResponse<>(HttpStatus.OK.value(), ResponseType.SUCCESS, "Movie updated successfully", movieDTO));
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> movieDeleteMapper(@PathVariable int id) {
        movieService.deleteMovie(id);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(new ApiResponse<>(HttpStatus.OK.value(), ResponseType.SUCCESS, "Movie deleted successfully", null));
    }
}

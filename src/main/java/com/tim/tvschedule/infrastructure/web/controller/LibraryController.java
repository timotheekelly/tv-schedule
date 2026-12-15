package com.tim.tvschedule.infrastructure.web.controller;

import com.tim.tvschedule.infrastructure.web.dto.ProgramContentResponse;
import com.tim.tvschedule.domain.library.service.LibrarySearchService;
import com.tim.tvschedule.domain.program.model.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/library")
public class LibraryController {

    private final LibrarySearchService librarySearchService;

    LibraryController(LibrarySearchService librarySearchService) {
        this.librarySearchService = librarySearchService;
    }

    // http://localhost:8080/api/library/movies?title=Iron+Man
    @GetMapping("/movies")
    List<ProgramContentResponse> searchMovies(
            @RequestParam String title
    ) {
        return librarySearchService.librarySearch(MediaType.MOVIE, title);
    }

    // http://localhost:8080/api/library/shows?title=friends
    @GetMapping("/shows")
    List<ProgramContentResponse> searchShows(
            @RequestParam String title
    ) {
        return librarySearchService.librarySearch(MediaType.TV_SHOW, title);
    }
}

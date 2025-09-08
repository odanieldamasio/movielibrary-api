package com.odanieldamasio.movielibrary.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

import lombok.Getter;
import lombok.Setter;

@Entity
@Getter @Setter
public class Movie {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Title is required")
    private String title;

    @NotBlank(message = "Director is required")
    private String director;

    @Min(value = 1888, message = "Year must be after 1888")
    @Max(value = 2100, message = "Year must be reasonable")
    private int year;

    @NotBlank(message = "Genre is required")
    private String genre;
}

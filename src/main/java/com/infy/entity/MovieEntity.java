package com.infy.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "movie_details")
public @Data class MovieEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer movieId;
    private String name;
    private Float rating;

}

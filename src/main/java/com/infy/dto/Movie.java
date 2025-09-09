package com.infy.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

//code
public @Data class Movie {
    //code
    //null
    //@Null(message = "Movie Id must be Null!!")
    private Integer movieId;
    @NotNull(message = "Movie Name must not be Null!!")
    @NotBlank(message = "Movie Name must not be Blank!!")
    @NotEmpty(message = "Movie Name must not be Empty!!")
    private String name;
    @NotNull(message = "Movie Rating must not be Null!!")
    private Float rating;
}

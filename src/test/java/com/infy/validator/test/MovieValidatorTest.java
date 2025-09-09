package com.infy.validator.test;

import com.infy.exception.MovieException;
import com.infy.validator.MovieValidator;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class MovieValidatorTest {

    @Test
    void validateRatingTestValidRating1() throws Exception {
        MovieValidator.validateRating(5.5f);
    }

    @Test
    void validateRatingTestInvalidRating1() throws Exception {
        Exception ex = Assertions.assertThrows(MovieException.class, () -> MovieValidator.validateRating(10.5f));
        Assertions.assertEquals("MovieValidator.INVALID_RATING", ex.getMessage());
    }

    @Test
    void validateRatingTestValidRating2() throws Exception {
        MovieValidator.validateRating(9.9f);
    }

    @Test
    void validateRatingTestInvalidRating2() throws Exception {
        Exception ex = Assertions.assertThrows(MovieException.class, () -> MovieValidator.validateRating(10.1f));
        Assertions.assertEquals("MovieValidator.INVALID_RATING", ex.getMessage());
    }

    @Test
    void validateRatingTestValidRating3() throws Exception {
        MovieValidator.validateRating(0.1f);
    }

    @Test
    void validateRatingTestInvalidRating3() throws Exception {
        Exception ex = Assertions.assertThrows(MovieException.class, () -> MovieValidator.validateRating(-1.0f));
        Assertions.assertEquals("MovieValidator.INVALID_RATING", ex.getMessage());
    }

    @Test
    void validateRatingTestValidRating4() throws Exception {
        MovieValidator.validateRating(0.5f);
    }

    @Test
    void validateRatingTestInvalidRating4() throws Exception {
        Exception ex = Assertions.assertThrows(MovieException.class, () -> MovieValidator.validateRating(-9.0f));
        Assertions.assertEquals("MovieValidator.INVALID_RATING", ex.getMessage());
    }

}

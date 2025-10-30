package com.project.ecommerce.dtos.reviewOfUser;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;
import jakarta.validation.constraints.*;

@Data//toString
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ReviewOfUserDto {
    @JsonProperty("user_id")
    private Long user_id;

    @JsonProperty("product_id")
    private Long product_id;

    @Min(value = 1, message = "Rating must be greater than or equal to 1")
    @Max(value = 5, message = "Rating must be less than or equal to 5")
    private Integer rating;

    @NotBlank(message = "detail review is required")
    @Size(min = 3, max = 200, message = "detail review must be between 3 and 200 characters")
    private String detailReview;
}

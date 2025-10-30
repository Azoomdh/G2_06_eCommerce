package com.project.ecommerce.responses;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.project.ecommerce.models.ReviewOfUser;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ReviewOfUserResponse {
    private Long id;

    @JsonProperty("user_id")
    private Long userId;

    @JsonProperty("product_id")
    private Long productId;

    @JsonProperty("rating")
    private Integer rating;

    @JsonProperty("detailReview")
    private String detailReview;

    public static ReviewOfUserResponse fromReviewOfUser(ReviewOfUser reviewOfUser){
        return ReviewOfUserResponse.builder()
            .id(
                reviewOfUser.getId()
            )
            .userId(
                reviewOfUser.getUser().getId()
            )
            .productId(
                reviewOfUser.getProduct().getId()
            )
            .rating(
                reviewOfUser.getRating()
            )
            .detailReview(
                reviewOfUser.getDetailReview()
            )
            .build();
    }
}

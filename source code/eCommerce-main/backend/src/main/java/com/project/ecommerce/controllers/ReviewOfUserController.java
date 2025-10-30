package com.project.ecommerce.controllers;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.project.ecommerce.dtos.order.OrderDetailDTO;
import com.project.ecommerce.dtos.reviewOfUser.ReviewOfUserDto;
import com.project.ecommerce.models.OrderDetail;
import com.project.ecommerce.models.ReviewOfUser;
import com.project.ecommerce.repositories.ReviewOfUserReposistory;
import com.project.ecommerce.responses.OrderDetailResponse;
import com.project.ecommerce.responses.ResponseObject;
import com.project.ecommerce.responses.ReviewOfUserResponse;
import com.project.ecommerce.services.reviewOfUser.IReviewOfUserService;
import com.project.ecommerce.utils.MessageKeys;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("${api.prefix}/review_of_user")
@RequiredArgsConstructor
public class ReviewOfUserController {
    
    private final IReviewOfUserService reviewOfUserService;

    //Thêm mới 1 order detail
    @PostMapping("")
    @PreAuthorize("hasRole('ROLE_ADMIN') or hasRole('ROLE_USER')")
    public ResponseEntity<ResponseObject> createOrderDetail
    (
        @Valid  @RequestBody ReviewOfUserDto reviewOfUserDTO
    ) 
    {
        ReviewOfUser newReviewOfUser = reviewOfUserService.createReviewOfUser(reviewOfUserDTO);
        ReviewOfUserResponse reviewOfUserResponse = ReviewOfUserResponse.fromReviewOfUser(newReviewOfUser);

        return 
            ResponseEntity
                .ok()
                .body(
                    ResponseObject.builder()
                        .message("Create order detail successfully")
                        .status(HttpStatus.CREATED)
                        .data(reviewOfUserResponse)
                        .build()
                );

    }

    @GetMapping("/{id}")
    public ResponseEntity<ResponseObject> getReviewOfUser
    (
        @Valid @PathVariable("id") Long id
    )
    {
        ReviewOfUser reviewOfUser = this.reviewOfUserService.getReviewOfUser(id);

        ReviewOfUserResponse reviewOfUserResponse = ReviewOfUserResponse.fromReviewOfUser(reviewOfUser);

        return ResponseEntity
            .ok()
            .body(
                ResponseObject.builder()
                    .status(HttpStatus.OK)
                    .data(reviewOfUserResponse)
                    .message("Success!")
                    .build()
            );
    }

    // lấy danh sách
    @GetMapping("/product/{productId}")
    public ResponseEntity<ResponseObject> getReviewOfUserByProducId
    (
        @Valid @PathVariable("productId") Long productId
    )
    {
        List<ReviewOfUser> listReviewOfUser = this.reviewOfUserService.findByProductId(productId);
        List<ReviewOfUserResponse> listReviewOfUserResponse = 
            listReviewOfUser
                .stream()
                .map(ReviewOfUserResponse::fromReviewOfUser)
                .toList();

        return ResponseEntity
            .ok(
                ResponseObject.builder()
                    .status(HttpStatus.OK)
                    .data(listReviewOfUserResponse)
                    .message("Success!")
                    .build());
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ROLE_ADMIN') or hasRole('ROLE_USER')")
    public ResponseEntity<ResponseObject> updateReviewOfUser
    (
            @Valid @PathVariable("id") Long id,
            @Valid @RequestBody ReviewOfUserDto reviewOfUserDTO
    )
    {

        ReviewOfUser reviewOfUser = this.reviewOfUserService.updateReviewOfUser(id, reviewOfUserDTO);
        return 
            ResponseEntity
                .ok()
                .body(
                    ResponseObject.builder()
                        .status(HttpStatus.OK)
                        .data(reviewOfUser)
                        .build()
                );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ResponseObject> deleteReviewOfUser
    (
        @Valid @PathVariable("id") Long id
    )
    {
        this.reviewOfUserService.deleteById(id);

        return ResponseEntity
            .ok()
            .body(
                ResponseObject.builder()
                    .status(HttpStatus.OK)
                    .message(MessageKeys.DELETE_REVIEWOFUSER_SUCCESSFULLY)
                    .build()
            );
    }
}

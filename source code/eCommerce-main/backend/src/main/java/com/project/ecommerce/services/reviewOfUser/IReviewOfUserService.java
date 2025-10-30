package com.project.ecommerce.services.reviewOfUser;

import java.util.List;

import com.project.ecommerce.dtos.reviewOfUser.ReviewOfUserDto;
import com.project.ecommerce.exceptions.DataNotFoundException;
import com.project.ecommerce.models.ReviewOfUser;

public interface IReviewOfUserService {
    ReviewOfUser createReviewOfUser(ReviewOfUserDto newReviewOfUserDto);
    ReviewOfUser getReviewOfUser(Long id) throws DataNotFoundException;
    ReviewOfUser updateReviewOfUser(Long id, ReviewOfUserDto newReviewOfUserDto) throws DataNotFoundException;
    void deleteById(Long id);
    List<ReviewOfUser> findByProductId(Long productId);
}

package com.project.ecommerce.services.reviewOfUser;

import java.util.List;

import org.springframework.stereotype.Service;

import com.project.ecommerce.dtos.reviewOfUser.ReviewOfUserDto;
import com.project.ecommerce.exceptions.DataNotFoundException;
import com.project.ecommerce.models.Product;
import com.project.ecommerce.models.ReviewOfUser;
import com.project.ecommerce.models.User;
import com.project.ecommerce.repositories.ProductRepository;
import com.project.ecommerce.repositories.ReviewOfUserReposistory;
import com.project.ecommerce.repositories.UserRepository;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class ReviewOfUserService 
    implements IReviewOfUserService
{
    private final UserRepository userRepository;
    private final ProductRepository productRepository;
    private final ReviewOfUserReposistory reviewOfUserReposistory;

    @Override
    public ReviewOfUser createReviewOfUser(ReviewOfUserDto newReviewOfUserDto) {
        User user = 
            userRepository
                .findById(newReviewOfUserDto.getUser_id())
                .orElseThrow(
                    ()-> new DataNotFoundException(
                        "Cannot find user with id : " + newReviewOfUserDto.getUser_id()
                    )
                );

        Product product =
            productRepository
                .findById(newReviewOfUserDto.getProduct_id())
                .orElseThrow(
                    ()-> new DataNotFoundException(
                        "Cannot find product with id : " + newReviewOfUserDto.getProduct_id()
                    )
                );

        ReviewOfUser reviewOfUser = new ReviewOfUser(
            null,
            user,
            product,
            newReviewOfUserDto.getRating(),
            newReviewOfUserDto.getDetailReview()
        );

        return reviewOfUserReposistory.save(reviewOfUser);
    }

    @Override
    public ReviewOfUser getReviewOfUser(Long id) throws DataNotFoundException {
        return reviewOfUserReposistory
            .findById(id)
            .orElseThrow(
                ()-> new DataNotFoundException(
                    "Cannot find OrderDetail with id: " + id
                )
            );
    }

    @Override
    public ReviewOfUser updateReviewOfUser(Long id, ReviewOfUserDto newReviewOfUserDto) throws DataNotFoundException {
        ReviewOfUser reviewOfUser = 
            reviewOfUserReposistory.findById(id)
            .orElseThrow(
                ()-> new DataNotFoundException(
                    "Can not find ReviewOfUserId : " + id
                )
            );
        User user = 
            userRepository
                .findById(newReviewOfUserDto.getUser_id())
                .orElseThrow(
                    ()-> new DataNotFoundException(
                        "Cannot find user with id : " + newReviewOfUserDto.getUser_id()
                    )
                );

        Product product =
            productRepository
                .findById(newReviewOfUserDto.getProduct_id())
                .orElseThrow(
                    ()-> new DataNotFoundException(
                        "Cannot find product with id : " + newReviewOfUserDto.getProduct_id()
                    )
                );
        
        ReviewOfUser newReviewOfUser = new ReviewOfUser(
            id,
            user,
            product,
            newReviewOfUserDto.getRating(),
            newReviewOfUserDto.getDetailReview()
        );

        return reviewOfUserReposistory.save(newReviewOfUser);
    }
    
    @Override
    public void deleteById(Long id) {
        reviewOfUserReposistory.deleteById(id);
    }

    @Override
    public List<ReviewOfUser> findByProductId(Long productId) {
        return reviewOfUserReposistory.findByProductId(productId);
    }

}

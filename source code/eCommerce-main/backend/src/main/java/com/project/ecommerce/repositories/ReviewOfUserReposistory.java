package com.project.ecommerce.repositories;


import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.project.ecommerce.models.ReviewOfUser;

public interface ReviewOfUserReposistory 
    extends JpaRepository<ReviewOfUser, Long>
{
    List<ReviewOfUser> findByProductId(Long productId);

    List<ReviewOfUser> findByUserId(Long userId);
}

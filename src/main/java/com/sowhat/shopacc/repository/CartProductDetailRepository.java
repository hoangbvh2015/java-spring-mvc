package com.sowhat.shopacc.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.sowhat.shopacc.domain.CartProductDetail;

@Repository
public interface CartProductDetailRepository extends JpaRepository<CartProductDetail, Long> {
    CartProductDetail save(CartProductDetail cartProductDetail);

    CartProductDetail findByCartIdAndProductId(long cartId, long productId);

    CartProductDetail findById(long id);

}

package com.sowhat.shopacc.service;

import org.springframework.stereotype.Service;

import com.sowhat.shopacc.domain.CartProductDetail;
import com.sowhat.shopacc.repository.CartProductDetailRepository;

@Service
public class CartProductDetailService {
    private final CartProductDetailRepository cartProductDetailRepository;


    public CartProductDetailService(CartProductDetailRepository cartProductDetailRepository) {
        this.cartProductDetailRepository = cartProductDetailRepository;
    }

    public CartProductDetail save(CartProductDetail cartProductDetail) {
        return this.cartProductDetailRepository.save(cartProductDetail);
    }


}

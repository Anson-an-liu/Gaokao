package com.example.gaokao.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.gaokao.dto.WishListRequest;
import com.example.gaokao.entity.WishList;
import com.example.gaokao.entity.WishListItem;

import java.util.List;

public interface WishListService extends IService<WishList> {

    List<WishList> getWishListsByUserId(Long userId);

    WishList getWishListById(Long id);

    WishList createWishList(Long userId, WishListRequest request);

    WishList updateWishList(Long id, WishListRequest request);

    void deleteWishList(Long id);

    WishListItem addItem(Long wishListId, Long universityId, Long majorId, Integer priority);

    void removeItem(Long itemId);

    List<WishListItem> getItemsByWishListId(Long wishListId);
}

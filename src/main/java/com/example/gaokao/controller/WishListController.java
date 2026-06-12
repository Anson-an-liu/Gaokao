package com.example.gaokao.controller;

import com.example.gaokao.dto.WishListRequest;
import com.example.gaokao.entity.WishList;
import com.example.gaokao.entity.WishListItem;
import com.example.gaokao.service.WishListService;
import com.example.gaokao.utils.JwtUtils;
import com.example.gaokao.utils.Result;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/wishlists")
public class WishListController {

    @Autowired
    private WishListService wishListService;

    @Autowired
    private JwtUtils jwtUtils;

    @GetMapping
    public Result<List<WishList>> getWishLists(@RequestHeader("Authorization") String authHeader) {
        try {
            String token = authHeader.replace("Bearer ", "");
            Long userId = jwtUtils.getUserId(token);
            List<WishList> wishLists = wishListService.getWishListsByUserId(userId);
            return Result.success(wishLists);
        } catch (Exception e) {
            return Result.unauthorized("token无效");
        }
    }

    @PostMapping
    public Result<WishList> createWishList(@RequestHeader("Authorization") String authHeader,
                                           @Valid @RequestBody WishListRequest request) {
        try {
            String token = authHeader.replace("Bearer ", "");
            Long userId = jwtUtils.getUserId(token);
            WishList wishList = wishListService.createWishList(userId, request);
            return Result.success("创建成功", wishList);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @GetMapping("/{id}")
    public Result<WishList> getWishListById(@PathVariable Long id) {
        WishList wishList = wishListService.getWishListById(id);
        if (wishList == null) {
            return Result.notFound("志愿表不存在");
        }
        return Result.success(wishList);
    }

    @PutMapping("/{id}")
    public Result<WishList> updateWishList(@PathVariable Long id,
                                           @Valid @RequestBody WishListRequest request) {
        try {
            WishList wishList = wishListService.updateWishList(id, request);
            return Result.success("更新成功", wishList);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public Result<Void> deleteWishList(@PathVariable Long id) {
        try {
            wishListService.deleteWishList(id);
            return Result.success("删除成功", null);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @PostMapping("/{id}/items")
    public Result<WishListItem> addItem(@PathVariable Long id,
                                        @RequestBody WishListItem item) {
        try {
            WishListItem newItem = wishListService.addItem(id, item.getUniversityId(),
                    item.getMajorId(), item.getPriority());
            return Result.success("添加成功", newItem);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @DeleteMapping("/{id}/items/{itemId}")
    public Result<Void> removeItem(@PathVariable Long id, @PathVariable Long itemId) {
        try {
            wishListService.removeItem(itemId);
            return Result.success("删除成功", null);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @GetMapping("/{id}/items")
    public Result<List<WishListItem>> getItems(@PathVariable Long id) {
        List<WishListItem> items = wishListService.getItemsByWishListId(id);
        return Result.success(items);
    }
}

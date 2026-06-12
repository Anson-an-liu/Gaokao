package com.example.gaokao.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.gaokao.dto.WishListRequest;
import com.example.gaokao.entity.WishList;
import com.example.gaokao.entity.WishListItem;
import com.example.gaokao.mapper.WishListMapper;
import com.example.gaokao.mapper.WishListItemMapper;
import com.example.gaokao.service.WishListService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class WishListServiceImpl extends ServiceImpl<WishListMapper, WishList> implements WishListService {

    @Autowired
    private WishListMapper wishListMapper;

    @Autowired
    private WishListItemMapper wishListItemMapper;

    @Override
    public List<WishList> getWishListsByUserId(Long userId) {
        LambdaQueryWrapper<WishList> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(WishList::getUserId, userId)
                .orderByDesc(WishList::getUpdatedAt);
        return wishListMapper.selectList(wrapper);
    }

    @Override
    public WishList getWishListById(Long id) {
        return wishListMapper.selectById(id);
    }

    @Override
    public WishList createWishList(Long userId, WishListRequest request) {
        WishList wishList = new WishList();
        wishList.setUserId(userId);
        wishList.setName(request.getName());
        wishList.setProvince(request.getProvince());
        wishList.setAdmissionYear(request.getYear());
        wishList.setStatus(1);

        wishListMapper.insert(wishList);
        return wishList;
    }

    @Override
    public WishList updateWishList(Long id, WishListRequest request) {
        WishList wishList = wishListMapper.selectById(id);
        if (wishList == null) {
            throw new RuntimeException("志愿表不存在");
        }

        wishList.setName(request.getName());
        wishList.setProvince(request.getProvince());
        wishList.setAdmissionYear(request.getYear());

        wishListMapper.updateById(wishList);
        return wishList;
    }

    @Override
    @Transactional
    public void deleteWishList(Long id) {
        // 先删除志愿详情
        LambdaQueryWrapper<WishListItem> itemWrapper = new LambdaQueryWrapper<>();
        itemWrapper.eq(WishListItem::getWishListId, id);
        wishListItemMapper.delete(itemWrapper);

        // 再删除志愿表
        wishListMapper.deleteById(id);
    }

    @Override
    public WishListItem addItem(Long wishListId, Long universityId, Long majorId, Integer priority) {
        WishListItem item = new WishListItem();
        item.setWishListId(wishListId);
        item.setUniversityId(universityId);
        item.setMajorId(majorId);
        item.setPriority(priority);
        item.setStatus(1);

        wishListItemMapper.insert(item);
        return item;
    }

    @Override
    public void removeItem(Long itemId) {
        wishListItemMapper.deleteById(itemId);
    }

    @Override
    public List<WishListItem> getItemsByWishListId(Long wishListId) {
        LambdaQueryWrapper<WishListItem> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(WishListItem::getWishListId, wishListId)
                .orderByAsc(WishListItem::getPriority);
        return wishListItemMapper.selectList(wrapper);
    }
}

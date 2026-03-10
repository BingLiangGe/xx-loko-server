package com.lkl.hotel.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.lkl.common.constant.UserConstants;
import com.lkl.common.utils.DateUtils;
import com.lkl.hotel.domain.Store;
import com.lkl.hotel.domain.DTO.StoreDto;
import com.lkl.hotel.mapper.StoreMapper;
import com.lkl.hotel.service.IStoreService;

/**
 * 门店Service业务层处理
 *
 * @author lkl
 * @date 2025-05-16
 */
@Service
public class StoreServiceImpl implements IStoreService {
    @Autowired
    private StoreMapper storeMapper;

    @Override
    public List<StoreDto> queryStoreList(Store store) {
        return storeMapper.selectStoreDtoList(store);
    }

    @Override
    public List<Store> selectStoreList(Store store) {
        return storeMapper.selectStoreList(store);
    }

    @Override
    public Store selectStoreById(Long id) {
        return storeMapper.selectStoreById(id);
    }

    @Override
    public StoreDto selectStoreDtoById(Long id) {
        return storeMapper.selectStoreDtoById(id);
    }

    @Override
    public boolean checkNameUnique(Long brandId, Long id, String name) {
        List<Store> list = storeMapper.selectStoreByName(brandId, name);
        if (list == null || list.isEmpty()) {
            return UserConstants.UNIQUE;
        } else if (id == null) {
            return UserConstants.NOT_UNIQUE;
        } else {
            for (Store s : list) {
                if (!s.getId().equals(id)) {
                    return UserConstants.NOT_UNIQUE;
                }
            }
        }
        return UserConstants.UNIQUE;
    }

    @Override
    public int insertStore(Store store) {
        store.setCreateTime(DateUtils.getNowDate());
        return storeMapper.insertStore(store);
    }

    @Override
    public int updateStore(Store store) {
        store.setUpdateTime(DateUtils.getNowDate());
        return storeMapper.updateStore(store);
    }

    @Override
    public int deleteStoreById(Long id) {
        return storeMapper.deleteStoreById(id);
    }

    @Override
    public int deleteStoreByIds(Long[] ids) {
        return storeMapper.deleteStoreByIds(ids);
    }
}

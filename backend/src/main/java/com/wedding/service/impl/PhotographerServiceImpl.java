package com.wedding.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.wedding.entity.Photographer;
import com.wedding.mapper.PhotographerMapper;
import com.wedding.service.PhotographerService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PhotographerServiceImpl extends ServiceImpl<PhotographerMapper, Photographer> implements PhotographerService {

    @Override
    public List<Photographer> getAllPhotographers() {
        LambdaQueryWrapper<Photographer> wrapper = new LambdaQueryWrapper<>();
        wrapper.orderByAsc(Photographer::getId);
        return list(wrapper);
    }

    @Override
    public Photographer getPhotographerById(Long id) {
        return getById(id);
    }
}

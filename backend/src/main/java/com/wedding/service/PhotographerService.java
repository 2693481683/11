package com.wedding.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.wedding.entity.Photographer;

import java.util.List;

public interface PhotographerService extends IService<Photographer> {
    List<Photographer> getAllPhotographers();
    Photographer getPhotographerById(Long id);
}

package com.wedding.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.wedding.entity.Package;
import com.wedding.mapper.PackageMapper;
import com.wedding.service.PackageService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PackageServiceImpl extends ServiceImpl<PackageMapper, Package> implements PackageService {

    @Override
    public List<Package> getAllPackages() {
        LambdaQueryWrapper<Package> wrapper = new LambdaQueryWrapper<>();
        wrapper.orderByAsc(Package::getId);
        return list(wrapper);
    }

    @Override
    public Package getPackageById(Long id) {
        return getById(id);
    }
}

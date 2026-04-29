package com.wedding.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.wedding.entity.Package;
import com.wedding.mapper.PackageMapper;
import com.wedding.service.PackageService;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.List;
import java.util.stream.Collectors;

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

    @Override
    public List<Package> getPackagesByCategory(String category) {
        LambdaQueryWrapper<Package> wrapper = new LambdaQueryWrapper<>();
        if (StringUtils.hasText(category)) {
            wrapper.eq(Package::getCategory, category);
        }
        wrapper.orderByAsc(Package::getId);
        return list(wrapper);
    }

    @Override
    public List<String> getAllCategories() {
        LambdaQueryWrapper<Package> wrapper = new LambdaQueryWrapper<>();
        wrapper.select(Package::getCategory);
        wrapper.isNotNull(Package::getCategory);
        wrapper.groupBy(Package::getCategory);
        List<Package> packages = list(wrapper);
        return packages.stream()
                .map(Package::getCategory)
                .filter(StringUtils::hasText)
                .collect(Collectors.toList());
    }

    @Override
    public Page<Package> getPackagesPage(int page, int size, String category) {
        Page<Package> pageParam = new Page<>(page, size);
        LambdaQueryWrapper<Package> wrapper = new LambdaQueryWrapper<>();
        if (StringUtils.hasText(category)) {
            wrapper.eq(Package::getCategory, category);
        }
        wrapper.orderByAsc(Package::getId);
        return page(pageParam, wrapper);
    }
}

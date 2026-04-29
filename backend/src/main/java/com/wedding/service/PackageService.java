package com.wedding.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.wedding.entity.Package;

import java.util.List;

public interface PackageService extends IService<Package> {
    List<Package> getAllPackages();
    Package getPackageById(Long id);
}

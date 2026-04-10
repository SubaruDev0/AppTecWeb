package com.example.test02.interfaces;

import com.example.test02.entity.RemedioEntity;
import java.util.List;

public interface IRemedioService {
    List<RemedioEntity> findAll();
    RemedioEntity findById(Long id);
    void save(RemedioEntity remedio);
    void deleteById(Long id);
}

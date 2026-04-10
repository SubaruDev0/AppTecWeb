package com.example.test02.service;

import com.example.test02.entity.RemedioEntity;
import com.example.test02.interfaces.IRemedioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Arrays;
import java.util.List;

@Service
public class RemedioServiceImp implements IRemedioService {

    private final String URL = "http://localhost:6789/remedio";

    @Autowired
    private RestTemplate restTemplate;

    @Override
    public List<RemedioEntity> findAll() {
        RemedioEntity[] remedios = restTemplate.getForObject(URL, RemedioEntity[].class);
        return Arrays.asList(remedios);
    }

    @Override
    public RemedioEntity findById(Long id) {
        return restTemplate.getForObject(URL + "/" + id, RemedioEntity.class);
    }

    @Override
    public void save(RemedioEntity remedio) {
        if (remedio.getId() != null && remedio.getId() > 0) {
            restTemplate.put(URL + "/" + remedio.getId(), remedio);
        } else {
            restTemplate.postForObject(URL, remedio, RemedioEntity.class);
        }
    }

    @Override
    public void deleteById(Long id) {
        restTemplate.delete(URL + "/" + id);
    }
}

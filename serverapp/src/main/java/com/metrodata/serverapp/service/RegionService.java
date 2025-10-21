package com.metrodata.serverapp.service;

import com.metrodata.serverapp.models.Region;
import com.metrodata.serverapp.repository.RegionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class RegionService {

    @Autowired
    private RegionRepository regionRepository;

    public List<Region> getAll() {
        return regionRepository.findAll();
    }

    public Optional<Region> getById(Integer id) {
        return regionRepository.findById(id);
    }

    public Region create(Region region) {
        return regionRepository.save(region);
    }

    public Region update(Integer id, Region region) {
        region.setId(id);
        return regionRepository.save(region);
    }

    public void delete(Integer id) {
        regionRepository.deleteById(id);
    }
}

package com.examly.springapp.service;

import com.examly.springapp.model.MembershipType;
import com.examly.springapp.repository.MembershipTypeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MembershipTypeServiceImpl implements MembershipTypeService {

    @Autowired
    private MembershipTypeRepository repository;

    @Override
    public MembershipType save(MembershipType type) {
        return repository.save(type);
    }

    @Override
    public MembershipType update(Long id, MembershipType type) {
        MembershipType existing = repository.findById(id).orElseThrow();
        existing.setTypeName(type.getTypeName());
        existing.setPrice(type.getPrice());
        existing.setDurationInMonths(type.getDurationInMonths());
        return repository.save(existing);
    }

    @Override
    public List<MembershipType> getAll() {
        return repository.findAll();
    }

    @Override
    public MembershipType getById(Long id) {
        return repository.findById(id).orElseThrow();
    }

    @Override
    public List<MembershipType> getByName(String name) {
        return repository.findByTypeName(name);
    }

    @Override
    public List<MembershipType> getByPriceRange(double min, double max) {
        return repository.findByPriceBetween(min, max);
    }

    @Override
    public List<MembershipType> getByPriceLess(double price) {
        return repository.findByPriceLessThan(price);
    }

    @Override
    public List<MembershipType> getByDurationGreater(int duration) {
        return repository.findByDurationInMonthsGreaterThan(duration);
    }
}

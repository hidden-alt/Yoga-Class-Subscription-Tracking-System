package com.examly.springapp.service;

import com.examly.springapp.model.MembershipType;
import java.util.List;

public interface MembershipTypeService {

    MembershipType save(MembershipType type);

    MembershipType update(Long id, MembershipType type);

    List<MembershipType> getAll();

    MembershipType getById(Long id);

    List<MembershipType> getByName(String name);

    List<MembershipType> getByPriceRange(double min, double max);

    List<MembershipType> getByPriceLess(double price);

    List<MembershipType> getByDurationGreater(int duration);
}

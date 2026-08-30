package com.realestate.service;

import com.realestate.model.Property;
import com.realestate.repository.PropertyRepository;
import java.util.List;

public class PropertyService {
    private final PropertyRepository repository;
    public PropertyService(PropertyRepository repository){this.repository=repository;}
    public List<Property> getAllProperties(){return repository.findAll();}
    public void addProperty(Property property){repository.save(property);}
}

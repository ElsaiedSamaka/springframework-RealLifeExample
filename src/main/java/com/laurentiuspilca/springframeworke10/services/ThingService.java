package com.laurentiuspilca.springframeworke10.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.laurentiuspilca.springframeworke10.models.Thing;
import com.laurentiuspilca.springframeworke10.repositories.ThingRepository;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class ThingService {

    @Autowired
    private ThingRepository thingRepository;

    public Thing addThing(Thing thing) {
        return thingRepository.save(thing);
    }

    public Thing addThing(String name, int price) {
        Thing thing = new Thing(name, price);
        return thingRepository.save(thing);
    }

    public void removeThing(String name) {
        Optional<Thing> thing = thingRepository.findByName(name);
        thing.ifPresent(t -> thingRepository.delete(t));
    }

    public void removeThingById(Long id) {
        thingRepository.deleteById(id);
    }

    public List<Thing> listThings() {
        return thingRepository.findAll();
    }

    public Optional<Thing> findThingByName(String name) {
        return thingRepository.findByName(name);
    }

    public Optional<Thing> findThingById(Long id) {
        return thingRepository.findById(id);
    }

    public Thing updateThingName(String oldName, String newName) {
        Optional<Thing> thingOpt = thingRepository.findByName(oldName);
        if (thingOpt.isPresent()) {
            Thing thing = thingOpt.get();
            thing.setName(newName);
            return thingRepository.save(thing);
        }
        return null;
    }

    public Thing updateThingPrice(Long id, int newPrice) {
        Optional<Thing> thingOpt = thingRepository.findById(id);
        if (thingOpt.isPresent()) {
            Thing thing = thingOpt.get();
            thing.setPrice(newPrice);
            return thingRepository.save(thing);
        }
        return null;
    }

    public List<Thing> findThingsByPriceRange(int minPrice, int maxPrice) {
        return thingRepository.findByPriceRange(minPrice, maxPrice);
    }

    public List<Thing> findExpensiveThings(int priceThreshold) {
        return thingRepository.findByPriceGreaterThan(priceThreshold);
    }

    public List<Thing> findCheapThings(int priceThreshold) {
        return thingRepository.findByPriceLessThan(priceThreshold);
    }

    public List<Thing> findByNamePattern(String namePattern) {
        return thingRepository.findByNamePattern(namePattern);
    }
}

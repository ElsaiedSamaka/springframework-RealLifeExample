package com.laurentiuspilca.springframeworke10.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.laurentiuspilca.springframeworke10.models.Thing;
import com.laurentiuspilca.springframeworke10.services.ThingService;

@RestController
@RequestMapping(path = "/thing")
public class ThingContronller {

    @Autowired
    private ThingService thingService;

    @RequestMapping(path = "/hello")
    public String hello() {
        return "Hello!";
    }

    @RequestMapping(path = "/get-all-things")
    public Iterable<Thing> getAllThings() {
        return thingService.listThings();
    }

    @RequestMapping(path = "/create-thing")
    public Thing createThing(@RequestBody Thing thing) {
        thingService.addThing(thing);
        return thing;
    }

    @PostMapping(path = "/add-thing")
    public Thing addThing(@RequestBody Thing thing) {
        thingService.addThing(thing.getName(), thing.getPrice());
        return thing;
    }

    @DeleteMapping(path = "/delete-thing-by-name")
    public void deleteThing(@RequestParam String name) {
        thingService.removeThing(name);
    }

    @DeleteMapping(path = "/delete-thing-by-id/{id}")
    public void deleteThingById(@PathVariable Long id) {
        thingService.removeThingById(id);
    }

    @GetMapping(path = "/find-thing-by-name")
    public Thing findThingByName(@RequestParam String name) {
        return thingService.findThingByName(name).orElse(null);
    }

    @GetMapping(path = "/find-thing-by-id/{id}")
    public Thing findThingById(@PathVariable Long id) {
        return thingService.findThingById(id).orElse(null);
    }

    @PatchMapping(path = "/update-thing-name")
    public Thing updateThingName(@RequestParam String oldName, @RequestParam String newName) {
        return thingService.updateThingName(oldName, newName);
    }

    @PatchMapping(path = "/update-thing-price/{id}")
    public Thing updateThingPrice(@PathVariable Long id, @RequestParam int newPrice) {
        return thingService.updateThingPrice(id, newPrice);
    }

    @GetMapping(path = "/find-things-by-price-range")
    public Iterable<Thing> findThingsByPriceRange(@RequestParam int minPrice, @RequestParam int maxPrice) {
        return thingService.findThingsByPriceRange(minPrice, maxPrice);
    }

    @GetMapping(path = "/find-expensive-things")
    public Iterable<Thing> findExpensiveThings(@RequestParam int priceThreshold) {
        return thingService.findExpensiveThings(priceThreshold);
    }

    @GetMapping(path = "/find-cheap-things")
    public Iterable<Thing> findCheapThings(@RequestParam int priceThreshold) {
        return thingService.findCheapThings(priceThreshold);
    }

    @GetMapping(path = "/find-things")
    public Iterable<Thing> findThings(@RequestBody Thing thing) {
        return thingService.findByNamePattern(thing.getName());
    }
}

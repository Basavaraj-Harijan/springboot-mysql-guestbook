package com.basu.firstapp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
public class BusController {

    @Autowired
    private BusRepository repo;

    @PostMapping("/add-bus")
    public Bus addNewBus(@RequestBody Bus bus) {
        return repo.save(bus);
    }

    @GetMapping("/all-buses")
    public List<Bus> getAllBuses() {
        return repo.findAll();
    }
    @PutMapping("/update-bus/{id}")
    public Bus updateBus(@PathVariable Long id, @RequestBody Bus newBusData) {
        Bus existingBus = repo.findById(id).orElseThrow();
        existingBus.setBusNumber(newBusData.getBusNumber());
        existingBus.setRoute(newBusData.getRoute());
        return repo.save(existingBus);
    }
    @DeleteMapping("/delete-bus/{id}")
    public String deleteBus(@PathVariable Long id) {
        repo.deleteById(id);
        return "Bus with ID " + id + " deleted successfully!";
    }
}
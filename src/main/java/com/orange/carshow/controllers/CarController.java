package com.orange.carshow.controllers;

import com.orange.carshow.services.dto.CarRequest;
import com.orange.carshow.services.dto.CardDto;
import org.springframework.web.bind.annotation.*;

import com.orange.carshow.services.CarService;

import java.util.List;


@RestController
@RequestMapping("/cars")
public class CarController {
    
    private final CarService carService;

    public CarController(CarService carService) {
        this.carService = carService;
    }
    @GetMapping("/filter")
public List<CardDto> filterCars(
        @RequestParam(defaultValue = "") String name) {
    return  carService.filter(name);
}
    @GetMapping("/most_expensive")
public CardDto getMostExp(){
    return  carService.getMostExpensive();
}
    @GetMapping
    public List<CardDto> getAllCars() {
        return carService.getCars();
    }
    @PostMapping
    public void addCar(@RequestBody CarRequest carRequest) {
         carService.addCar(carRequest);
    }
        @GetMapping("/{id}")
    public CardDto getCarById(@PathVariable long id) {
        return carService.getCarById(id);
    }
    @DeleteMapping("/{id}")
    public void deleteCar(@PathVariable long id) {
        carService.deleteCar(id);
    }


}

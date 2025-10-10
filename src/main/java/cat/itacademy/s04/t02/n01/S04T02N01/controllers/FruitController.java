package cat.itacademy.s04.t02.n01.S04T02N01.controllers;

import cat.itacademy.s04.t02.n01.S04T02N01.model.Fruit;
import cat.itacademy.s04.t02.n01.S04T02N01.services.FruitService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/fruit")
public class FruitController {
    private final FruitService fruitService;

    public FruitController(FruitService fruitService) {
        this.fruitService = fruitService;
    }

    @PostMapping("add")
    public ResponseEntity<Fruit> createFruit(@Valid @RequestBody Fruit fruit) {
        Fruit savedFruit = fruitService.save(fruit);
        URI location = URI.create("/fruit/getOne/" + savedFruit.getId());
        return ResponseEntity.created(location).body(savedFruit);
    }

    @PutMapping("update/{id}")
    public ResponseEntity<Fruit> updateFruit(@PathVariable Integer id, @Valid @RequestBody Fruit fruit) {
        Fruit updatedFruit = fruitService.update(id, fruit);
        return ResponseEntity.ok(updatedFruit);
    }

    @DeleteMapping("delete/{id}")
    public ResponseEntity<Void> deleteFruit(@PathVariable Integer id) {
        fruitService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("getOne/{id}")
    public ResponseEntity<Fruit> getFruitById(@PathVariable Integer id) {
        Fruit fruit = fruitService.findById(id);
        return ResponseEntity.ok(fruit);
    }

    @GetMapping({"getAll/", "getAll"})
    public ResponseEntity<List<Fruit>> getAllFruits() {
        List<Fruit> fruits = fruitService.findAll();
        return ResponseEntity.ok(fruits);
    }
}

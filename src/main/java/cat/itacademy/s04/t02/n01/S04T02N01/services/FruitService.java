package cat.itacademy.s04.t02.n01.S04T02N01.services;

import cat.itacademy.s04.t02.n01.S04T02N01.exception.FruitDuplicateException;
import cat.itacademy.s04.t02.n01.S04T02N01.exception.FruitNotFoundException;
import cat.itacademy.s04.t02.n01.S04T02N01.model.Fruit;
import cat.itacademy.s04.t02.n01.S04T02N01.repository.FruitRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FruitService {
    private final FruitRepository fruitRepository;

    public FruitService(FruitRepository fruitRepository) {
        this.fruitRepository = fruitRepository;
    }

    public List<Fruit> findAll() {
        return fruitRepository.findAll();
    }

    public Fruit findById(Integer id) {
        return fruitRepository.findById(id).orElseThrow(() -> new FruitNotFoundException(id));
    }

    @Transactional
    public Fruit save(Fruit fruit) {
        if(fruitRepository.findByName(fruit.getName()).isPresent()) {
            throw new FruitDuplicateException(fruit.getName());
        }
        return fruitRepository.save(fruit);
    }

    @Transactional
    public Fruit update(Integer id, Fruit fruit) {
        Fruit fruitDB = findById(id);
        fruitRepository.findByName(fruit.getName()).ifPresent(existingFruit -> {
            if(!existingFruit.getId().equals(fruitDB.getId())){
                throw new FruitDuplicateException(fruit.getName());
            }
        });
        fruitDB.setName(fruit.getName());
        fruitDB.setQuantityKilos(fruit.getQuantityKilos());
        return fruitRepository.save(fruitDB);
    }

    @Transactional
    public void delete(Integer id) {
        Fruit existing = findById(id);
        fruitRepository.delete(existing);
    }
}


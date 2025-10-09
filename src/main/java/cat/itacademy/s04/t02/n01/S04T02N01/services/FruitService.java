package cat.itacademy.s04.t02.n01.S04T02N01.services;

import cat.itacademy.s04.t02.n01.S04T02N01.exception.FruitListEmpyException;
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
        if(fruitRepository.findAll().isEmpty()) {
            throw new FruitListEmpyException();
        }
        return fruitRepository.findAll();
    }

    public Fruit findById(Integer id) {
        return fruitRepository.findById(id).orElseThrow(() -> new FruitNotFoundException(id));
    }

    @Transactional
    public Fruit save(Fruit fruit) {
        return fruitRepository.save(fruit);
    }

    @Transactional
    public Fruit update(Integer id, Fruit fruit) {
        Fruit existing = findById(id);
        existing.setName(fruit.getName());
        existing.setQuantityKilos(fruit.getQuantityKilos());
        return fruitRepository.save(existing);
    }

    @Transactional
    public void delete(Integer id) {
        Fruit existing = findById(id);
        fruitRepository.delete(existing);
    }
}


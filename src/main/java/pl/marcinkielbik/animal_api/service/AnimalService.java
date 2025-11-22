package pl.marcinkielbik.animal_api.service;

import pl.marcinkielbik.animal_api.model.Animal;

import java.util.List;
import java.util.Optional;

public interface AnimalService {
    List<Animal> getAll();
    Optional<Animal> getOneAnimal(Long id);
    Animal add(Animal animal);
    Animal update(Long id, Animal animal);
    void delete(Long id);
}

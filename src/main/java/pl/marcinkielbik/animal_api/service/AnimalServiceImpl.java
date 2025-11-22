package pl.marcinkielbik.animal_api.service;

import org.springframework.stereotype.Service;
import pl.marcinkielbik.animal_api.model.Animal;
import pl.marcinkielbik.animal_api.repository.AnimalRepository;

import java.util.List;
import java.util.Optional;

@Service
public class AnimalServiceImpl implements AnimalService{

    private final AnimalRepository animalRepository;

    public AnimalServiceImpl(AnimalRepository animalRepository) {
        this.animalRepository = animalRepository;
    }

    @Override
    public List<Animal> getAll() {
        return animalRepository.findAll();
    }

    @Override
    public Optional<Animal> getOneAnimal(Long id) {
        return animalRepository.findById(id);
    }

    @Override
    public Animal add(Animal animal) {
        return animalRepository.save(animal);
    }

    @Override
    public Animal update(Long id, Animal animal) {
        Animal existingAnimal = animalRepository.findById(id).orElseThrow(() -> new RuntimeException("Animal not found"));

        existingAnimal.setName(animal.getName());
        existingAnimal.setSpecies(animal.getSpecies());
        existingAnimal.setWeight(animal.getWeight());

        return animalRepository.save(existingAnimal);
    }

    @Override
    public void delete(Long id) {
        animalRepository.deleteById(id);
    }
}

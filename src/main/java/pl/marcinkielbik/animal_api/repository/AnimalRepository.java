package pl.marcinkielbik.animal_api.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import pl.marcinkielbik.animal_api.model.Animal;

@Repository
public interface AnimalRepository extends JpaRepository<Animal, Long> {
}

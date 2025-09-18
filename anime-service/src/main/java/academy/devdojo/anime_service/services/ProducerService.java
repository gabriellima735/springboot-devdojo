package academy.devdojo.anime_service.services;

import academy.devdojo.anime_service.domain.Producer;
import academy.devdojo.anime_service.repository.ProducerHardCodedRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProducerService {
    private final ProducerHardCodedRepository repository;

    public List<Producer> findAll(String name){
        return name == null? repository.findAll() : repository.findByName(name);
    }

    public Producer findByIdOrThrowNotFound(Long id){
        return repository
                .findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Producer Not Found"));
    }

    public Producer save(Producer producer){
        return repository.save(producer);
    }

    public void deleteById(Long id){
        Producer producer = findByIdOrThrowNotFound(id);
        repository.delete(producer);
    }

    public void uptade(Producer producerToUpdate){
        var producer = findByIdOrThrowNotFound(producerToUpdate.getId());
        deleteById(producer.getId());
        producerToUpdate.setCreatedAt(producer.getCreatedAt());
        repository.update(producerToUpdate);
    }
}

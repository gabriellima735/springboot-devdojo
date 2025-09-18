package academy.devdojo.anime_service.services;

import academy.devdojo.anime_service.domain.Anime;
import academy.devdojo.anime_service.repository.AnimeHardCodedRepository;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

public class AnimeService {
    private AnimeHardCodedRepository repository;
    public AnimeService(){
        this.repository = new AnimeHardCodedRepository();
    }

    public List<Anime> findAll(String name){
        return name == null ? repository.findAll() : repository.findByName(name);
    }

    public Anime findByIdOrThrowNotFound(Long id){
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Anime Not Found"
                ));
    }

    public Anime save(Anime anime){
        return repository.save(anime);
    }

    public void deleteById(Long id){
        Anime anime = findByIdOrThrowNotFound(id);
        repository.delete(anime);
    }

    public void update(Anime animeToUpdate){
        var anime = findByIdOrThrowNotFound(animeToUpdate.getId());
        repository.update(anime);
    }
}

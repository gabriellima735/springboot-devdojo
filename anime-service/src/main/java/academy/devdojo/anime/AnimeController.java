package academy.devdojo.anime;

import academy.devdojo.domain.Anime;
import academy.devdojo.exception.DefaultErrorMessage;
import academy.devdojo.exception.NotFoundException;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("v1/animes")
public class AnimeController {
    private final AnimeService service;
    private final AnimeMapper MAPPER;

    @GetMapping
    public ResponseEntity<List<AnimeGetResponse>> listAll(@RequestParam(required = false) String name) {

        var animesGetResponse = MAPPER.toListAnimeGetResponse(
                service.findAll(name));

        return ResponseEntity.ok(animesGetResponse);
    }

    @GetMapping("/paginated")
    public ResponseEntity<Page<AnimeGetResponse>> listAllPagineted(Pageable pageable) {

        var pageAnimeGetResponse = service.findAllPaginated(pageable).map(MAPPER::toAnimeGetResponse);

        return ResponseEntity.ok(pageAnimeGetResponse);
    }

    @GetMapping("{id}")
    public ResponseEntity<AnimeGetResponse> findById(@PathVariable Long id) {

        var animeGetResponse =
                MAPPER.toAnimeGetResponse(service.findByIdOrThrowNotFound(id));

        return ResponseEntity.ok().body(animeGetResponse);
    }

    @PostMapping
    public ResponseEntity<AnimePostResponse>
        save(@RequestBody @Valid AnimePostRequest animePostRequest){

        var anime = MAPPER.toAnime(animePostRequest);
        var response = MAPPER.toAnimePostResponse(
                        service.save(anime));

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @DeleteMapping("{id}")
    public ResponseEntity<Void> deleteById(@PathVariable Long id) {

        service.deleteById(id);

        return ResponseEntity.noContent().build();
    }

    @PutMapping()
    public ResponseEntity<Void> updateById(@RequestBody @Valid AnimePutRequest request) {

        service.update(MAPPER.toAnime(request));

        return ResponseEntity.noContent().build();
    }


    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<DefaultErrorMessage> handleNotFoundException(NotFoundException e) {
        var error = new DefaultErrorMessage(HttpStatus.NOT_FOUND.value(), e.getReason());

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
    }
}

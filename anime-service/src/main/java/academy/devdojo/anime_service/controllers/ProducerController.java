package academy.devdojo.anime_service.controllers;

import academy.devdojo.anime_service.mapper.ProducerMapper;
import academy.devdojo.anime_service.request.*;
import academy.devdojo.anime_service.response.ProducerGetResponse;
import academy.devdojo.anime_service.response.ProducerPostResponse;
import academy.devdojo.anime_service.services.ProducerService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("v1/producers")
@Slf4j
public class ProducerController {

    private ProducerService service;

    public ProducerController(){
        this.service = new ProducerService();
    }

    private static final ProducerMapper MAPPER = ProducerMapper.INSTANCE;

    @GetMapping
    public ResponseEntity<List<ProducerGetResponse>>
        listAll(@RequestParam(required = false) String name) {
        log.debug("GET listAll '{}'", name);

        var producers = service.findAll(name);
        var producerGetResponse = MAPPER.toListProducersGetResponse(producers);

        return ResponseEntity.ok(producerGetResponse);
    }

    @GetMapping("{id}")
    public ResponseEntity<ProducerGetResponse>
        findById(@PathVariable Long id) {
        log.debug("GET findById '{}'", id);

        var producer = service.findByIdOrThrowNotFound(id);
        var producerGetResponse = MAPPER.toProducerGetResponse(producer);

        return ResponseEntity.ok(producerGetResponse);
    }

    @PostMapping
    public ResponseEntity<ProducerPostResponse>
        save(@RequestBody ProducerPostRequest producerPostRequest) {

        var producer = MAPPER.toProducer(producerPostRequest);
        var producerSaved = service.save(producer);
        var response = MAPPER.toProducerPostResponse(service.save(producerSaved));

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @DeleteMapping("{id}")
    public ResponseEntity<Void> deleteById(@PathVariable Long id) {
        service.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping()
    public ResponseEntity<Void> updateById(@RequestBody ProducerPutRequest request) {
        var producerUptated = MAPPER.toProducer(request);
        service.uptade(producerUptated);
        return ResponseEntity.noContent().build();
    }

}

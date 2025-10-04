package academy.devdojo.controllers;

import academy.devdojo.mapper.ProducerMapper;
import academy.devdojo.request.*;
import academy.devdojo.request.ProducerPostRequest;
import academy.devdojo.request.ProducerPutRequest;
import academy.devdojo.response.ProducerGetResponse;
import academy.devdojo.response.ProducerPostResponse;
import academy.devdojo.services.ProducerService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("v1/producers")
public class ProducerController {
    private final ProducerService service;
    private final ProducerMapper MAPPER;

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
        save(@RequestBody @Valid ProducerPostRequest producerPostRequest) {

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
    public ResponseEntity<Void> updateById(@RequestBody @Valid ProducerPutRequest request) {
        var producerUptated = MAPPER.toProducer(request);
        service.uptade(producerUptated);
        return ResponseEntity.noContent().build();
    }

}

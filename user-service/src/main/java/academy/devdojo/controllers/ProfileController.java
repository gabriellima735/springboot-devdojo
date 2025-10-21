package academy.devdojo.controllers;

import academy.devdojo.mapper.ProfileMapper;
import academy.devdojo.request.ProfilePostRequest;
import academy.devdojo.response.ProfileGetResponse;
import academy.devdojo.response.ProfilePostResponse;
import academy.devdojo.services.ProfileService;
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
@RequestMapping("v1/profiles")
public class ProfileController {
    private final ProfileService service;
    private final ProfileMapper MAPPER;

    @GetMapping
    public ResponseEntity<List<ProfileGetResponse>> listAll() {
        var profiles = service.findAll();
        var profilesGetResponse = MAPPER.toListProfileGetResponse(profiles);
        return ResponseEntity.ok(profilesGetResponse);
    }

    @PostMapping
    public ResponseEntity<ProfilePostResponse> save(@RequestBody @Valid ProfilePostRequest request){
        var profile = MAPPER.toProfile(request);
        var response = MAPPER.toProfilePostResponse(service.save(profile));
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }



}

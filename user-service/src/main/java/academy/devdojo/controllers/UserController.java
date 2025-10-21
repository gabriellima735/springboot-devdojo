package academy.devdojo.controllers;

import academy.devdojo.mapper.UserMapper;
import academy.devdojo.request.UserPostRequest;
import academy.devdojo.request.UserPutRequest;
import academy.devdojo.response.UserGetResponse;
import academy.devdojo.response.UserPostResponse;
import academy.devdojo.services.UserService;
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
@RequestMapping("v1/users")
public class UserController {
    private final UserService service;
    private final UserMapper MAPPER;

    @GetMapping
    public ResponseEntity<List<UserGetResponse>> listAll(@RequestParam(required = false) String firstName) {

        var usersGetResponse = MAPPER.toListUserGetResponse(
                service.findAll(firstName));

        return ResponseEntity.ok(usersGetResponse);
    }

    @GetMapping("{id}")
    public ResponseEntity<UserGetResponse> findById(@PathVariable Long id) {

        var userGetResponse =
                MAPPER.toUserGetResponse(service.findByIdOrThrowNotFound(id));

        return ResponseEntity.ok().body(userGetResponse);
    }

    @PostMapping
    public ResponseEntity<UserPostResponse>
        save(@RequestBody @Valid UserPostRequest userPostRequest){

        var user = MAPPER.toUser(userPostRequest);
        var response = MAPPER.toUserPostResponse(
                        service.save(user));

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @DeleteMapping("{id}")
    public ResponseEntity<Void> deleteById(@PathVariable Long id) {

        service.deleteById(id);

        return ResponseEntity.noContent().build();
    }

    @PutMapping()
    public ResponseEntity<Void> updateById(@RequestBody @Valid UserPutRequest request) {

        service.update(MAPPER.toUser(request));

        return ResponseEntity.noContent().build();
    }
}

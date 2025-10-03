package academy.devdojo.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserPutRequest {
    @NotNull(message = "The field 'fristName' cannot be null")
    private Long id;
    @NotBlank(message = "The field 'fristName' is required")
    private String fristName;
    @NotBlank(message = "The field 'lastName' is required")
    private String lastName;
    @NotBlank(message = "The field 'email' is required")
    @Email(message = "e-mail is not valid")
    private String email;
}


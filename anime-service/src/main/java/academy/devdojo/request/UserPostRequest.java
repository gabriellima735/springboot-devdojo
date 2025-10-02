package academy.devdojo.request;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserPostRequest {
    private String fristName;
    private String lastName;
    private String email;
}

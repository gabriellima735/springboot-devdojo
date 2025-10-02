package academy.devdojo.request;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserPutRequest {
    private Long id;
    private String fristName;
    private String lastName;
    private String email;
}

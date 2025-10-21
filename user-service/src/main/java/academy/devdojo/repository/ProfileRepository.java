package academy.devdojo.repository;

import academy.devdojo.domain.Profile;
import academy.devdojo.domain.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ProfileRepository extends JpaRepository<Profile, Long> {
}

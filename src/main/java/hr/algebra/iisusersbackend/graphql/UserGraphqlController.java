package hr.algebra.iisusersbackend.graphql;

import hr.algebra.iisusersbackend.model.AppUser;
import hr.algebra.iisusersbackend.repository.AppUserRepository;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;

import java.util.List;
import java.util.Optional;

@Controller
public class UserGraphqlController {

    private final AppUserRepository repository;

    public UserGraphqlController(AppUserRepository repository) {
        this.repository = repository;
    }

    @QueryMapping
    public List<AppUser> users() {
        requireLoggedIn();
        return repository.findAll();
    }

    @QueryMapping
    public AppUser user(@Argument Long id) {
        requireLoggedIn();
        return repository.findById(id).orElse(null);
    }

    @MutationMapping
    public AppUser createUser(@Argument UserInput input) {
        requireFullAccess();

        AppUser user = new AppUser();
        user.setFirstName(input.getFirstName());
        user.setLastName(input.getLastName());
        user.setEmail(input.getEmail());
        user.setUsername(input.getUsername());
        user.setRole(input.getRole());

        return repository.save(user);
    }

    @MutationMapping
    public AppUser updateUser(@Argument Long id, @Argument UserInput input) {
        requireFullAccess();

        Optional<AppUser> existingUser = repository.findById(id);

        if (existingUser.isEmpty()) {
            return null;
        }

        AppUser user = existingUser.get();
        user.setFirstName(input.getFirstName());
        user.setLastName(input.getLastName());
        user.setEmail(input.getEmail());
        user.setUsername(input.getUsername());
        user.setRole(input.getRole());

        return repository.save(user);
    }

    @MutationMapping
    public Boolean deleteUser(@Argument Long id) {
        requireFullAccess();

        if (!repository.existsById(id)) {
            return false;
        }

        repository.deleteById(id);
        return true;
    }

    private void requireLoggedIn() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        if (authentication == null || !authentication.isAuthenticated() || "anonymousUser".equals(authentication.getPrincipal())) {
            throw new RuntimeException("Login is required");
        }
    }

    private void requireFullAccess() {
        requireLoggedIn();

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        boolean hasFullAccess = authentication.getAuthorities().stream()
                .anyMatch(authority -> "ROLE_FULL_ACCESS".equals(authority.getAuthority()));

        if (!hasFullAccess) {
            throw new RuntimeException("FULL_ACCESS role is required");
        }
    }
}
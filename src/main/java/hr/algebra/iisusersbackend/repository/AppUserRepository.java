package hr.algebra.iisusersbackend.repository;

import hr.algebra.iisusersbackend.model.AppUser;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AppUserRepository extends JpaRepository<AppUser, Long> {
}
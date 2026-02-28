package projetodio.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import projetodio.entity.Status;

public interface StatusRepository extends JpaRepository<Status, Long> {
}

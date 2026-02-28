package projetodio.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import projetodio.entity.Channel;

public interface ChannelRepository extends JpaRepository<Channel, Long> {
}

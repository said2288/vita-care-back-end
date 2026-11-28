package backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import backend.entity.PlayEntity;

/**
 *
 * @author mohamad
 */

@Repository
public interface PlayRepository extends JpaRepository<PlayEntity, Long> {

}
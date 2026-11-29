package backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.List;
import java.util.Optional;

import backend.entity.PersonalDataEntity;

/**
 *
 * @author mohamad
 */

@Repository
public interface PersonalDataRepository extends JpaRepository<PersonalDataEntity, Long> {

    @Override
    Optional<PersonalDataEntity> findById(Long id);

    List<PersonalDataEntity> findAllByActiveTrueOrderByChildsNameAsc();

    List<PersonalDataEntity> findAllByActiveFalseOrderByChildsNameAsc();

    @Query("SELECT COUNT(p) > 0 FROM PersonalDataEntity p WHERE p.childsName = :childsName")
    boolean existsByName(@Param("childsName") String childsName);

}

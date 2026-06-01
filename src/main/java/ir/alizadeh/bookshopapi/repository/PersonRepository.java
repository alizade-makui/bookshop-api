package ir.alizadeh.bookshopapi.repository;

import ir.alizadeh.bookshopapi.model.entity.PersonEntity;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PersonRepository extends JpaRepository<PersonEntity, Long> {

    Optional<PersonEntity> findByNameOrLastName(String name, String lastName);

    List<PersonEntity> findAllByIdIn(List<Long> ids);

    Optional<PersonEntity> findByNameAndLastName(String name, String lastName);

    @Query(value = """
                        select p from person p
                        where p.name= :name
            """, nativeQuery = true)
    Optional<PersonEntity> findByPersonName(@Param("name") String name);

    Optional<PersonEntity> findTopByCreatedDateIsNotNull(Sort sort);
}

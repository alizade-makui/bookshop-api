package ir.alizadeh.bookshopapi.repository;


import ir.alizadeh.bookshopapi.model.entity.Factor;
import ir.alizadeh.bookshopapi.model.entity.User;
import ir.alizadeh.bookshopapi.model.enums.Payed;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface FactorRepository extends JpaRepository<Factor, Long> {

    Optional<Factor> findByUserAndPayed(User user, Payed payed);
}

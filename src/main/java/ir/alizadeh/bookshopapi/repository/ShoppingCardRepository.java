package ir.alizadeh.bookshopapi.repository;

import ir.alizadeh.bookshopapi.model.entity.ShoppingCard;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ShoppingCardRepository extends JpaRepository<ShoppingCard, Long> {
}

package ir.alizadeh.bookshopapi.model.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.SQLRestriction;

@Getter
@Setter
@Entity
@Builder
@AllArgsConstructor
@NoArgsConstructor
@SQLDelete(sql = "UPDATE book SET is_deleted = 1 WHERE id = ?")           //TODO: used for automated soft delete
@SQLRestriction("is_deleted = false")                                     //TODO: used for getAll
@Table(schema = SchemaName.SchemaName)
public class Book extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private long price;
}

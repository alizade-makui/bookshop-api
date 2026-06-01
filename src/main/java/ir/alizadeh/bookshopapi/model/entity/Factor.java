package ir.alizadeh.bookshopapi.model.entity;

import ir.alizadeh.bookshopapi.model.enums.Payed;
import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@Entity
@Table(schema = SchemaName.SchemaName)
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Factor extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private User user;

    @Enumerated(EnumType.STRING)
    private Payed payed;
}

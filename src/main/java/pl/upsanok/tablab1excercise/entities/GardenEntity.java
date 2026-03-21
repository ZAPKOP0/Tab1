package pl.upsanok.tablab1excercise.entities;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "garden")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@IdClass(GardenId.class)
public class GardenEntity {
    @Id
    @ManyToOne
    @JoinColumn(name = "flower_id")
    private FlowerEntity flowerEntity;
    @Id
    @ManyToOne
    @JoinColumn(name = "user_id")
    private User userEntity;

}

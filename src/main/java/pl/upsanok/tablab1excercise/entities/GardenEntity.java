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
//@IdClass(GardenId.class)
public class GardenEntity {
    @EmbeddedId
    private GardenId gardenId;

 //   @Id
    @ManyToOne
    @MapsId("flowerId")
    @JoinColumn(name = "flower_id")
    private FlowerEntity flowerEntity;

//    @Id
    @ManyToOne
    @MapsId("userId")
    @JoinColumn(name = "user_id")
    private User userEntity;

}

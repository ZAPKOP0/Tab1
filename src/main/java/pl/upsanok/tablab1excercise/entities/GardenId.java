package pl.upsanok.tablab1excercise.entities;

import jakarta.persistence.Embeddable;
import lombok.*;

import java.io.Serializable;

@AllArgsConstructor
@Getter
@Setter
@Builder
@EqualsAndHashCode
@NoArgsConstructor

public class GardenId implements Serializable {
    private int flowerEntity;
    private int userEntity;
}
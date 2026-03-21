package pl.upsanok.tablab1excercise.service;


import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import pl.upsanok.tablab1excercise.entities.FlowerEntity;
import pl.upsanok.tablab1excercise.entities.GardenEntity;
import pl.upsanok.tablab1excercise.entities.User;
import pl.upsanok.tablab1excercise.entities.dto.Flower;
import pl.upsanok.tablab1excercise.repositories.FlowerRepository;
import pl.upsanok.tablab1excercise.repositories.GardenRepository;
import pl.upsanok.tablab1excercise.repositories.UserRepository;
import java.util.Optional;

import java.util.List;

@Service
@AllArgsConstructor
public class FlowersService {

    private final FlowerRepository flowerRepository;
    private final UserRepository userRepository;
    private final GardenRepository gardenRepository;


    public List<Flower> getAllFlowers() {
        return flowerRepository.findAll().stream()
                .map(entity -> Flower.builder()
                        .id(entity.getId())
                        .name(entity.getFlowerName())
                        .build())
                .toList();
    }

    public Flower getFavouriteFlowerForUser(String userName) {
        return userRepository.findByName(userName)
                .map(User::getFlower)
                .flatMap(flower -> flowerRepository.findById(flower.getId()))
                .map(entity -> Flower.builder()
                        .id(entity.getId())
                        .name(entity.getFlowerName())
                        .build())
                .orElse(Flower.builder().name("").build());
    }


    public boolean saveFavouriteFlowerFor(String userName, String flowerName) {
        FlowerEntity flower = flowerRepository.findByFlowerName(flowerName)
                .orElseThrow(() -> new RuntimeException("flower not found"));
        User user = userRepository.findByName(userName)
                .orElse(User.builder().name(userName).build());

        user.setFlower(flower);
        userRepository.save(user);
        return true;
    }

    public List<Flower> getFlowersInGardenFor(String userName) {
        List<GardenEntity> allGardensAllUsers = gardenRepository.findAll();
        return allGardensAllUsers.stream()
                .filter(gardenEntity -> gardenEntity.getUserEntity().getName().equals(userName))
                .map(garden -> garden.getFlowerEntity())
                .map((FlowerEntity flowerEntity) -> Flower.builder()
                        .name(flowerEntity.getFlowerName())
                        .build())
                .toList();
    }

    @Transactional
    public boolean saveFlowerInGardenForUser(String userName, String flowerName) {
        Optional<User> userOptional = userRepository.findAll().stream()
                .filter(userEntity -> userEntity.getName().equals(userName))
                .findFirst();
        if (userOptional.isEmpty()) {
            User userEntity = User.builder().name(userName).build();
            User user = userRepository.save(userEntity);
            userOptional = Optional.of(user);
        }
        Optional<FlowerEntity> flowerOptional = flowerRepository.findAll().stream()
                .filter(flowerEntity -> flowerEntity.getFlowerName().equals(flowerName))
                .findFirst();
        if (flowerOptional.isPresent() && userOptional.isPresent()) {
            gardenRepository.save(
                    GardenEntity.builder()
                            //.gardenId(GardenIdEmbedded.builder().userId(userOptional.get().getId()).flowerId(flowerOptional.get().getId()).build())
                            .flowerEntity(flowerOptional.get())
                            .userEntity(userOptional.get())
                            .build()
            );
            return true;
        }
        throw new IllegalArgumentException("Flower or user not found");
    }


}

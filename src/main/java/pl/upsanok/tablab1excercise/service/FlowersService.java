package pl.upsanok.tablab1excercise.service;

import lombok.extern.slf4j.Slf4j;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import pl.upsanok.tablab1excercise.entities.FlowerEntity;
import pl.upsanok.tablab1excercise.entities.GardenEntity;
import pl.upsanok.tablab1excercise.entities.GardenId;
import pl.upsanok.tablab1excercise.entities.User;
import pl.upsanok.tablab1excercise.entities.dto.Flower;
import pl.upsanok.tablab1excercise.repositories.FlowerRepository;
import pl.upsanok.tablab1excercise.repositories.GardenRepository;
import pl.upsanok.tablab1excercise.repositories.UserRepository;

import java.util.ArrayList;
import java.util.Optional;

import java.util.List;
@Slf4j
@Service
@AllArgsConstructor
public class FlowersService {

    private final FlowerRepository flowerRepository;
    private final UserRepository userRepository;
    private final GardenRepository gardenRepository;

    @Transactional
    public List<Flower> getAllFlowers() {
        var allFlowers = flowerRepository.findAll().stream()
                .map(flowerEntity ->
                        Flower.builder().id(flowerEntity.getId()).name(flowerEntity.getFlowerName())
                                .build())
                .toList();
        log.info("All flowers size before: {}", allFlowers.size());
        try {
            Thread.sleep(3_000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        allFlowers = flowerRepository.findAll().stream()
                .map(flowerEntity ->
                        Flower.builder().id(flowerEntity.getId()).name(flowerEntity.getFlowerName())
                                .build())
                .toList();
        log.info("All flowers size after: {}", allFlowers.size());
        return allFlowers;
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

    @Transactional
    public int saveNewFlower(String flowerName) {
        var result = flowerRepository.save(
                FlowerEntity.builder()
                        .flowerName(flowerName)
                        .build()
        ).getId();

        try {
            Thread.sleep(1_000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        log.info("Flower saved with id: {}", result);
        return result;
    }

    public boolean saveFlowerInGardenForUser(String userName, String
            flowerName) {
        Optional<User> userOptional =
                userRepository.findAll().stream()
                        .filter(userEntity -> userEntity.getName().equals(userName))
                        .findFirst();
        Optional<FlowerEntity> flowerOptional =
                flowerRepository.findAll().stream()
                        .filter(flowerEntity ->
                                flowerEntity.getFlowerName().equals(flowerName)).findFirst();
        if (userOptional.isEmpty()) {
            List<FlowerEntity> flowersInGarden = new ArrayList<>();
            flowersInGarden.add(flowerOptional.get());
            User userEntity = User.builder()
                    .name(userName)
                    .build();
            userRepository.save(userEntity);
        }
        gardenRepository.save(
                GardenEntity.builder()
                        .gardenId(GardenId.builder()
                                .userId(userOptional.get().getId())
                                .flowerId(flowerOptional.get().getId())
                                .build())
                        .flowerEntity(flowerOptional.get())
                        .userEntity(userOptional.get())
                        .build());
        return true;
    }

}
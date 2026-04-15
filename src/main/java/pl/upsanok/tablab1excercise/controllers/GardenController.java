package pl.upsanok.tablab1excercise.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pl.upsanok.tablab1excercise.entities.dto.Flower;
import pl.upsanok.tablab1excercise.service.FlowersService;

import java.util.List;

@RestController
@CrossOrigin(origins = {
        "http://localhost:3000",
        "https://tab-front-production.up.railway.app"
})
public class GardenController {

    private final FlowersService flowersService;

    @Autowired
    public GardenController(FlowersService flowersService) {
        this.flowersService = flowersService;
    }

    @GetMapping("/users/{userName}/garden")
    public ResponseEntity<List<Flower>> getGardenFlowersForUser(
            @PathVariable String userName
    ) {
        List<Flower> result = List.of(flowersService.getFavouriteFlowerForUser(userName));
        return ResponseEntity.ok(result);
    }

    @PostMapping("/users/{userName}/garden/flowers/{flowerName}")
    public ResponseEntity<Boolean> plantFlowerInUsersGarden(
            @PathVariable String userName,
            @PathVariable String flowerName
    ) {
        Boolean result = flowersService.saveFlowerInGardenForUser(userName, flowerName);
        return ResponseEntity.ok(result);
    }
}
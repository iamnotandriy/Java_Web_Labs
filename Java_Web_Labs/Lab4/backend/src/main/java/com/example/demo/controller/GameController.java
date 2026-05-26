package com.example.demo.controller;

import com.example.demo.model.Game;
import com.example.demo.repository.GameRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/api/items")
@CrossOrigin(origins = "*")
public class GameController {

    @Autowired
    private GameRepository repository;

    @GetMapping
    public List<Game> getAllGames() {
        log.info("Отримання списку всіх ігор (GET /api/items)");
        return repository.findAll();
    }

    @PostMapping
    public Game createGame(@RequestBody Game game) {
        log.info("Додавання нової гри: {}", game.getName());
        return repository.save(game);
    }

    @DeleteMapping("/{id}")
    public void deleteGame(@PathVariable Long id) {
        log.info("Видалення гри з ID: {}", id);
        repository.deleteById(id);
    }
}

package com.Antiscammer.Initiation.Service;

import java.util.List;
import org.springframework.stereotype.Service;
import com.Antiscammer.Initiation.Model.Games;
import com.Antiscammer.Initiation.Repository.GameRepository;

@Service
public class GameService {
    private final GameRepository gameRepository;

    public GameService(GameRepository gameRepository) {
        this.gameRepository = gameRepository;
    }

    public List<Games> getAll() {
        return gameRepository.findAll();
    }

    public Games save(Games game) {
        return gameRepository.save(game);
    }
    
}
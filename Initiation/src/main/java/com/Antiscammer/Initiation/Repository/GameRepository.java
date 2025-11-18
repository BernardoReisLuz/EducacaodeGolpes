package com.Antiscammer.Initiation.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.Antiscammer.Initiation.Model.Games;

@Repository
public interface GameRepository extends JpaRepository<Games, Long> {
    
}

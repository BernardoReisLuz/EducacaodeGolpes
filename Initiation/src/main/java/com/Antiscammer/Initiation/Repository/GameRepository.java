package com.Antiscammer.Initiation.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.Antiscammer.Initiation.Model.Games;

@Repository
public interface GameRepository extends JpaRepository<Games, Long> {
	List<Games> findAllByOrderByScoreDesc();
    
}

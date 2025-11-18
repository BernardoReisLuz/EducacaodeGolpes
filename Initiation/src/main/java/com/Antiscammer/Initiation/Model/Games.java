package com.Antiscammer.Initiation.Model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
@Entity
//@Table(name = "/game")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class Games {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; // id do jogador
    private String playerName; // nome do jogador
    private int score; // pontuação do jogador
    public Games(String playerName, int score) {
        this.playerName = playerName;
        this.score = score;
    }
    public Long getId() { return id; }
    public String getNome() { return playerName; }
    public int getPontos() { return score; }

    public void setId(Long id) { this.id = id; }
    public void setNome(String playerName) { this.playerName = playerName; }
    public void setPontos(int score) { this.score = score; }
}
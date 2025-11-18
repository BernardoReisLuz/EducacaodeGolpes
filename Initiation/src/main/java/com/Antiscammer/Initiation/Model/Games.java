package com.Antiscammer.Initiation.Model;

import java.time.LocalDate;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
@Entity
@Table(name = "/game")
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
    private LocalDate playDate; // data do jogo
}
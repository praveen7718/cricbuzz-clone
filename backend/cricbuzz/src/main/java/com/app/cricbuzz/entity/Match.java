package com.app.cricbuzz.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.*;

@Entity
@Table(name = "matches")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Match {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @ManyToOne()
    @JoinColumn(name = "team1_id")
    private Team team1;

    @ManyToOne
    @JoinColumn(name = "team2_id")
    private Team team2;

    private String venue;

    private LocalDateTime matchDate;

    private String matchType;

    private String status;

    @ManyToOne
    @JoinColumn(name = "toss_winner_id")
    private Team tossWinner;

    private String tossDesicion;

    @ManyToOne
    @JoinColumn(name = "winner_team_id")
    private Team winnerTeam;

}

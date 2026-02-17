package com.app.cricbuzz.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.*;

@Entity
@Table(name = "ball_by_ball")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BallByBall {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "innings_id")
    private Innings innings;

    private Integer overNumber;
    private Integer ballNumber;

    @ManyToOne
    @JoinColumn(name = "striker_id")
    private Player striker;

    @ManyToOne
    @JoinColumn(name = "bowler_id")
    private Player bowler;

    private Integer runsScored;
    private String extraType; // WIDE, NO_BALL, BYES

    private Boolean isWicket = false;

    @Column(columnDefinition = "TEXT")
    private String commentary;

    private LocalDateTime createdAt = LocalDateTime.now();

}

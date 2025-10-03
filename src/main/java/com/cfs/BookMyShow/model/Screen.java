package com.cfs.BookMyShow.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Screen {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private Integer totalSeats;

    private String name;

    @OneToMany(mappedBy = "screen",cascade = CascadeType.ALL)
    private List<Seats> seatsList;

    @OneToMany(mappedBy = "screen", cascade = CascadeType.ALL)
    private Show show;

    @ManyToOne
    @JoinColumn(name = "theater_id")
    private Theater theater;
}

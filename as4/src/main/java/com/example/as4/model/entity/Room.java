package com.example.as4.model.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "users")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Room {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String roomname;
    @Column(nullable = false)
    private String booked_by;
    private String date;
    private String start_time;
    private String end_time;
    private int number_of_students;
}

package com.example.as4.model.dto;


import jakarta.persistence.Column;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RoomDTO {
    private Long id;
    private String roomname;
    private String booked_by;
    private String date;
    private String start_time;
    private String end_time;
    private int number_of_students;
}
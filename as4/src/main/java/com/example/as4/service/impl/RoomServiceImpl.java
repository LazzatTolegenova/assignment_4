package com.example.as4.service.impl;

import com.example.as4.model.dto.RoomDTO;
import com.example.as4.model.entity.Room;
import com.example.as4.repository.RoomRepository;
import com.example.as4.service.RoomService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class RoomServiceImpl implements RoomService {
    private final RoomRepository roomRepository;
@Autowired
    public RoomServiceImpl(RoomRepository roomRepository){
        this.roomRepository = roomRepository;
    }
    @Override
    public RoomDTO create(RoomDTO dto) {
        Room room = Room.builder()
                .roomname(dto.getRoomname())
                .booked_by(dto.getBooked_by())
                .date(dto.getDate())
                .start_time(dto.getStart_time())
                .end_time(dto.getEnd_time())
                .number_of_students(dto.getNumber_of_students())
                .build();

        room = roomRepository.save(room);
        return mapToDTO(room);
    }
    @Override
    public RoomDTO getById(Long id) {
        Room room = roomRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
        return mapToDTO(room);
    }



    @Override
    public List<RoomDTO> getAll() {
        return roomRepository.findAll()
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }
    private RoomDTO mapToDTO(Room room) {
        return RoomDTO.builder()
                .id(room.getId())
                .roomname(room.getRoomname())
                .booked_by(room.getBooked_by())
                .date(room.getDate())
                .start_time(room.getStart_time())
                .end_time(room.getEnd_time())
                .number_of_students(room.getNumber_of_students())
                .build();
    }
}
















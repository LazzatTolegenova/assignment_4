package com.example.as4.service;




import com.example.as4.model.dto.RoomDTO;

import java.util.List;

public interface RoomService {
    RoomDTO create(RoomDTO dto);
    RoomDTO getById(Long id);
    List<RoomDTO> getAll();
}










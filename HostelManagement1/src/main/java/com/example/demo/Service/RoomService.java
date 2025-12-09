package com.example.demo.Service;

import java.util.List;

import com.example.demo.DTO.RoomDTO;
import com.example.demo.entity.Room;

public interface RoomService {
void saveRoom(Room dto, int fID);
List<Room> getAllRooms();
Room getRoomById(int id);

 
}

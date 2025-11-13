package com.sarthak.projects.airBnbApp.repository;

import com.sarthak.projects.airBnbApp.entity.Room;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoomRepository extends JpaRepository<Room, Long> {
}

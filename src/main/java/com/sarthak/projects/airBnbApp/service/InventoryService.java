package com.sarthak.projects.airBnbApp.service;

import com.codingshuttle.projects.airBnbApp.dto.*;
import com.sarthak.projects.airBnbApp.dto.HotelPriceResponseDto;
import com.sarthak.projects.airBnbApp.dto.HotelSearchRequest;
import com.sarthak.projects.airBnbApp.dto.InventoryDto;
import com.sarthak.projects.airBnbApp.dto.UpdateInventoryRequestDto;
import com.sarthak.projects.airBnbApp.entity.Room;
import org.springframework.data.domain.Page;

import java.util.List;

public interface InventoryService {

    void initializeRoomForAYear(Room room);

    void deleteAllInventories(Room room);

    Page<HotelPriceResponseDto> searchHotels(HotelSearchRequest hotelSearchRequest);

    List<InventoryDto> getAllInventoryByRoom(Long roomId);

    void updateInventory(Long roomId, UpdateInventoryRequestDto updateInventoryRequestDto);
}

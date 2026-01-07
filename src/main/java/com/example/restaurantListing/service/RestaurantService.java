package com.example.restaurantListing.service;

import com.example.restaurantListing.dto.RestaurantDTO;
import com.example.restaurantListing.entity.Restaurant;
import com.example.restaurantListing.mapper.RestaurantMapper;
import com.example.restaurantListing.repo.RestaurantRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class RestaurantService {

    @Autowired
    RestaurantRepo restaurantRepo;

    public List<RestaurantDTO> findAllRestaurants() {
        List<Restaurant> restaurants = restaurantRepo.findAll();

        //map it to List of DTOs.
        List<RestaurantDTO> restaurantDTOS = restaurants.stream().map(restaurant -> RestaurantMapper.INSTANCE.mapRestaurantToRestaurantDTO(restaurant)).collect(Collectors.toList());
        return restaurantDTOS;
    }

    public RestaurantDTO addRestaurantInDB(RestaurantDTO restaurantDTO) {
        Restaurant restaurantEntity = RestaurantMapper.INSTANCE.mapRestaurantDTOToRestaurant(restaurantDTO);
        Restaurant savedRestaurantEntity = restaurantRepo.save(restaurantEntity);
        return RestaurantMapper.INSTANCE.mapRestaurantToRestaurantDTO(savedRestaurantEntity);
    }

    public RestaurantDTO fetchRestaurantById(int id){
        Optional<Restaurant> byId = restaurantRepo.findById(id);
        if(byId.isPresent()){
            return RestaurantMapper.INSTANCE.mapRestaurantToRestaurantDTO(byId.get());
        }
        return null;
    }
}

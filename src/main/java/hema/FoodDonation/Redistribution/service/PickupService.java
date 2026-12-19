package hema.FoodDonation.Redistribution.service;

import java.util.List;

import hema.FoodDonation.Redistribution.model.Pickup;

public interface PickupService {

    Pickup createPickup(Pickup pickup);

    List<Pickup> getAllPickups();

    Pickup getPickupById(Long id);

    Pickup updatePickup(Long id, Pickup pickup);

    void deletePickup(Long id);
}
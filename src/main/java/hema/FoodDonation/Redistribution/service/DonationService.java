package hema.FoodDonation.Redistribution.service;

import java.util.List;

import hema.FoodDonation.Redistribution.model.Donation;

public interface DonationService {

    Donation createDonation(Donation donation);

    List<Donation> getAllDonations();

    Donation getDonationById(Long id);

    Donation updateDonation(Long id, Donation donation);

    void deleteDonation(Long id);
}
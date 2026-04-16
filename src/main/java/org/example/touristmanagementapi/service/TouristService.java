package org.example.touristmanagementapi.service;

import org.example.touristmanagementapi.exceptions.TouristNotFoundException;
import org.example.touristmanagementapi.model.Tourist;
import org.example.touristmanagementapi.repository.ITouristRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TouristService implements ITouristService{

    private ITouristRepo repo;

    @Autowired
    public void setRepo(ITouristRepo repo) {
        this.repo = repo;
    }

    @Override
    public String registerTourist(Tourist tourist) {
        Tourist tour = repo.save(tourist);
        return "Registration Successful with id "+tour.getId();
    }

    @Override
    public Tourist fetchDetailsById(Integer id) throws TouristNotFoundException {
        /*Optional<Tourist> result = repo.findById(id);
        if(result.isPresent())
        {
            return result.get();
        }
        else {
            throw new TouristNotFoundException("Tourist with given id not found");
        }*/

        //better way of writing above code
        return repo.findById(id).orElseThrow(()->new TouristNotFoundException
                ("Tourist with given id not found"));
    }

    @Override
    public List<Tourist> fetchAllTouristInfo() {
        return repo.findAll();
    }

    @Override
    public String updateTouristInfo(Tourist tourist) {
        Optional<Tourist> optional = repo.findById(tourist.getId());
        if(optional.isPresent())
        {
            repo.save(tourist);
            return "Tourist info updated successfully!";
        }
        else {
            throw new TouristNotFoundException("Tourist with given id not found for updation");
        }
    }

    @Override
    public String updateTouristBudget(Integer id, Double budget) {
        Optional<Tourist> optional = repo.findById(id);
        if(optional.isPresent())
        {
            Tourist tourist = optional.get();
            tourist.setBudget(budget);
            repo.save(tourist);
            return "Tourist info updated successfully!";
        }
        else {
            throw new TouristNotFoundException("Tourist with given id not found for updation");
        }
    }

    @Override
    public String deleteTouristInfoById(Integer id) {
        Optional<Tourist> optional = repo.findById(id);
        if(optional.isPresent())
        {
            repo.deleteById(id);
            return "Tourist with id "+id+" deleted successfully";
        }
        else {
            throw new TouristNotFoundException("Tourist with given id not found for deletion");
        }
    }
}

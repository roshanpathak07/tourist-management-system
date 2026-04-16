package org.example.touristmanagementapi.service;

import org.example.touristmanagementapi.exceptions.TouristNotFoundException;
import org.example.touristmanagementapi.model.Tourist;
import java.util.List;

public interface ITouristService {

    public String registerTourist(Tourist tourist);
    public Tourist fetchDetailsById(Integer id) throws TouristNotFoundException;
    public List<Tourist> fetchAllTouristInfo();
    public String updateTouristInfo(Tourist tourist);
    public String updateTouristBudget(Integer id, Double budget);
    public String deleteTouristInfoById(Integer id);
}

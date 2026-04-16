package org.example.touristmanagementapi.rest;

import org.example.touristmanagementapi.exceptions.TouristNotFoundException;
import org.example.touristmanagementapi.model.Tourist;
import org.example.touristmanagementapi.service.ITouristService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
//@RestController == @Controller + @ResponseBody
public class TouristRestAPIs {

    private ITouristService service;

    @Autowired
    public void setService(ITouristService service) {
        this.service = service;
    }

    @PostMapping("/regtourist")
    public ResponseEntity<String> registerTheTourist(@RequestBody Tourist tourist){
        String resp = service.registerTourist(tourist);
        return new ResponseEntity<String>(resp, HttpStatus.CREATED);
    }

    @GetMapping("/gettourist/{id}")
    public ResponseEntity<?> getTourist(@PathVariable("id") Integer id){

        try
        {
            Tourist resp = service.fetchDetailsById(id);
            return new ResponseEntity<Tourist>(resp, HttpStatus.CREATED);
        } catch (TouristNotFoundException e) {
            return new ResponseEntity<String>("Not Found with id "+id, HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping("/getalltourist")
    public ResponseEntity<?> getAllTourist(){

        try
        {
            List<Tourist> response = service.fetchAllTouristInfo();
            return new ResponseEntity<List>(response, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<String>("Some Problem in Fetching...", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PutMapping("/updatetourist")
    public ResponseEntity<String> UpdateTheTourist(@RequestBody Tourist tourist){

        try
        {
            String response = service.updateTouristInfo(tourist);
            return new ResponseEntity<String>(response, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<String>(e.getMessage(), HttpStatus.BAD_REQUEST);
        }
    }

    @PatchMapping("/updatetouristbudget/{id}/{budget}")
    public ResponseEntity<?> UpdateTouristBudget(@PathVariable("id") Integer id,
                                                 @PathVariable("budget") Double budget){

        try
        {
            String response = service.updateTouristBudget(id, budget);
            return new ResponseEntity<String>(response, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<String>(e.getMessage(), HttpStatus.BAD_REQUEST);
        }
    }

    @DeleteMapping("/deletetourist/{id}")
    public ResponseEntity<String> deleteTouristInfoById(@PathVariable("id") Integer id)
    {
        try {
            String resp = service.deleteTouristInfoById(id);
            return new ResponseEntity<String>(resp, HttpStatus.OK);
        }
        catch (Exception e) {
            return new ResponseEntity<String>(e.getMessage(), HttpStatus.BAD_REQUEST);
        }
    }
}

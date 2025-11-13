package RatingService.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import RatingService.model.Rating;
import RatingService.service.RatingServiceIn;

@RestController
@RequestMapping("/rating")
public class Ratingcontroller {
@Autowired
private RatingServiceIn ratingServiceIn;

@PostMapping("/save")
public Rating save(@RequestBody Rating rating) {
	return ratingServiceIn.saveRating(rating);	
}

@GetMapping("/getAll")
public List<Rating> getAll(){
return ratingServiceIn.getAllRating();	
}
@GetMapping("/getById/{id}")
public Rating getById(@PathVariable("id") long id) {
	return ratingServiceIn.getRatingById(id);
	
} 
@DeleteMapping("/deleteById/{id}")
public void deleteById(@PathVariable("id") Long id) {
	ratingServiceIn.deletebyId(id);
}
@DeleteMapping("/deleteAll")
public void deleteAll() {
	ratingServiceIn.deleteAll();
}
@PutMapping("/update/{id}")
public Rating update(@PathVariable("id") Long id,@RequestBody Rating newrating) {
	return ratingServiceIn.updateRating(id, newrating);
	
}
@GetMapping("/getrate/{id}")
public List<Rating> findByuserId(@PathVariable("id") String userId){
	return ratingServiceIn.findByUserId(userId);
 	 
}
@GetMapping("/gethotel/{id}")
public List<Rating> findByHoteId(@PathVariable("id") String hotelId){
return ratingServiceIn.findByHotelId(hotelId);
}
}

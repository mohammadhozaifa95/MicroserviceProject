package RatingService.service;

import java.util.List;
import java.util.Optional;

import RatingService.model.Rating;

public interface RatingServiceIn {

	public Rating saveRating(Rating save);
	
	public List<Rating> getAllRating();
	
	public Rating getRatingById(Long id);
	
	public Rating updateRating(Long id, Rating newratiRating);
	
	public void deletebyId(Long id);
	
	
	public void deleteAll();
	
	List<Rating> findByUserId(String userId);

    List<Rating> findByHotelId(String hotelId);

}

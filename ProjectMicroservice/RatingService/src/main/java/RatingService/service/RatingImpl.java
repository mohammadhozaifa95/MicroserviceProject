package RatingService.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import RatingService.model.Rating;
import RatingService.repo.RatingRepositry;

@Service
public class RatingImpl implements RatingServiceIn {
     @Autowired
	private RatingRepositry ratingRepositry;
	
	
	@Override
	public Rating saveRating(Rating save) {
		// TODO Auto-generated method stub
		return ratingRepositry.save(save);
	}

	@Override
	public List<Rating> getAllRating() {
		// TODO Auto-generated method stub
		return ratingRepositry.findAll();
	}

	@Override
	public Rating getRatingById(Long id) {
		// TODO Auto-generated method stub
		 return ratingRepositry.findById(id)
		.orElseThrow(() -> new RuntimeException("Id not found"));
		 
	}

	@Override
	public Rating updateRating(Long id, Rating newratiRating) {
		// TODO Auto-generated method stub
		Optional<Rating> rating=ratingRepositry.findById(id);
		if (rating.isPresent()) {
			Rating r=rating.get();
			r.setHotelId(newratiRating.getHotelId());
			r.setRating(newratiRating.getRating());
			r.setFeedback(newratiRating.getFeedback());
			r.setUserId(newratiRating.getUserId());
			ratingRepositry.save(r);
		}
		throw new RuntimeException("User Not Found:");
	}

	@Override
	public void deletebyId(Long id) {
		// TODO Auto-generated method stub
		ratingRepositry.deleteById(id);;
		
	}

	@Override
	public void deleteAll() {
		// TODO Auto-generated method stub
		ratingRepositry.deleteAll();
	}

	@Override
	public List<Rating> findByUserId(String usesrId) {
		// TODO Auto-generated method stub
		return ratingRepositry.findByUserId(usesrId);
	}

	@Override
	public List<Rating> findByHotelId(String hotelId) {
		// TODO Auto-generated method stub
		return ratingRepositry.findByHotelId(hotelId);
	}

}

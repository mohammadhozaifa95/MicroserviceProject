package RatingService.repo;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import RatingService.model.Rating;
@Repository
public interface  RatingRepositry extends JpaRepository<Rating, Long> {
	
	    List<Rating> findByUserId(String userId);

	    List<Rating> findByHotelId(String hotelId);
	

}

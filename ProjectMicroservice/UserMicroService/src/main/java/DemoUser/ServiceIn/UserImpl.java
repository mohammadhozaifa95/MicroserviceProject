package DemoUser.ServiceIn;

import java.util.List;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import DemoUser.Userepo.UserRepositry;
import DemoUser.dto.Hotel;
import DemoUser.dto.Rating;
import DemoUser.dto.UserRequestDto;
import DemoUser.external.HotelDemoService;
import DemoUser.external.RatingService;
import DemoUser.model.User;

@Service
public class UserImpl implements UserIn {
    @Autowired
	private UserRepositry userRepositry;
    @Autowired
   private HotelDemoService hotelService;// Feign Client
   @Autowired
   private RatingService ratingService; //feign Client
    
    //Using Rest Templet
   // private RestTemplate template;
    private Logger log=LoggerFactory.getLogger(UserImpl.class);
    
	@Override
	public User saveUser(UserRequestDto requestDto) {
		// TODO Auto-generated method stub
		User user=new User();
		user.setUserId(requestDto.getUserId());
	    user.setUserName(requestDto.getUserName());
	    user.setEmail(requestDto.getEmail());
	    user.setAbout(requestDto.getAbout());
	    
		  User saveUser = userRepositry.save(user);
		  
		  Rating ratingRequest =requestDto.getRating();
		  ratingRequest.setUserId(saveUser.getUserId());
		  
		 // Rating rating = template.postForObject("http://RATINGSERVICE/rating/save",ratingRequest, Rating.class);
		   Rating rating = ratingService.saveRating(ratingRequest); 
		   log.info("Rating Response: {}", rating);
		 //Hotel forObject = template.getForObject("http://HOTELDEMO/hotel/getById/"+rating.getHotelId(), Hotel.class);
	      Hotel hotel = hotelService.getHotel(rating.getHotelId());
	      
	      log.info("Hotel Response: {}", hotel);
		 saveUser.setRating(rating);
		 saveUser.setHotel(hotel);
		 return saveUser;
	}

	@Override
	public List<User> getAllUser() {
		// TODO Auto-generated method stub
		return userRepositry.findAll();
	}

	@Override
	public User getById(String id) {
		// TODO Auto-generated method stub
		User user = userRepositry.findById(id).orElseThrow(()->new RuntimeException("user not found"));
	
 // Rating rating= template.getForObject("http://RATINGSERVICE/rating/getById/3", Rating.class);
     //  user.setRating(rating);
		//log.info(" "+rating);
		System.out.println("Rating SERVICE RUNING.................");
		//Long raId = Long.valueOf(user.getRating().getRatingId());
		Rating rating=  ratingService.getRating(3L);
		//Hotel hotel=template.getForObject("http://HOTELDEMO/hotel/getById/101", Hotel.class);
		//log.info("{}",hotel);
	    // user.setHotel(hotel);
		
		user.setRating(rating);
		return user;
	}
	@Override
	public User updateUser(String id, User newUser) {
		// TODO Auto-generated method stub
	Optional<User> user1 = userRepositry.findById(id);
		if (user1.isPresent() ) {
			User user=user1.get();
			user.setAbout(newUser.getAbout());
			user.setEmail(newUser.getEmail());
			user.setUserName(newUser.getUserName());
			return userRepositry.save(user);
		}
		throw new RuntimeException("User not Found:");
	}

	@Override
	public void deleteById(String id) {
		// TODO Auto-generated method stub
		userRepositry.deleteById(id);
	}

	@Override
	public void deleteAll() {
		// TODO Auto-generated method stub
		userRepositry.deleteAll();
		
	}

}

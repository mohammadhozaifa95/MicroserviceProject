package HotelMicroservice.HotelService;

import java.util.List;
import java.util.Optional;

import HotelMicroservice.model.Hotel;

public interface HotelService {

	public Hotel save(Hotel savHotel);
	
	public List<Hotel> getAll();
	
	public Optional<Hotel> getById(String id);
	
	public Hotel update(String id,Hotel newhHotel);
	
	public void deleteById(String id);
	
	public void deleteAll();
}

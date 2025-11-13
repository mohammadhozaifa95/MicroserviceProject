package HotelMicroservice.HotelService;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import HotelMicroservice.HotelRepositry.HotelRepositry;
import HotelMicroservice.model.Hotel;

@Service
public class HotelImp implements HotelService {
     @Autowired
	private HotelRepositry hotelRepositry;
	
	@Override
	public Hotel save(Hotel savHotel) {
		// TODO Auto-generated method stub
		return hotelRepositry.save(savHotel);
	}

	@Override
	public List<Hotel> getAll() {
		// TODO Auto-generated method stub
		return hotelRepositry.findAll();
	}

	@Override
	public Optional<Hotel> getById(String id) {
		// TODO Auto-generated method stub
		return hotelRepositry.findById(id);
	}

	@Override
	public Hotel update(String id, Hotel newhHotel) {
		// TODO Auto-generated method stub
		Optional<Hotel> byId = hotelRepositry.findById(id);
		if (byId.isPresent()) {
			Hotel hotel=byId.get();
			hotel.setLocation(newhHotel.getLocation());
			hotel.setAbout(newhHotel.getAbout());
			hotel.setName(newhHotel.getName());
			return hotelRepositry.save(hotel);
		}
		throw new RuntimeException("User Not Found Exception:");
	}

	@Override
	public void deleteById(String id) {
		// TODO Auto-generated method stub
		hotelRepositry.deleteById(id);
		
	}

	@Override
	public void deleteAll() {
		// TODO Auto-generated method stub
		hotelRepositry.deleteAll();
	}

}

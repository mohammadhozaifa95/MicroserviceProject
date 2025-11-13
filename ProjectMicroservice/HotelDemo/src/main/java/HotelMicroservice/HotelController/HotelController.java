package HotelMicroservice.HotelController;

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

import HotelMicroservice.HotelService.HotelImp;
import HotelMicroservice.HotelService.HotelService;
import HotelMicroservice.model.Hotel;

@RestController
@RequestMapping("/hotel")
public class HotelController {
@Autowired
private HotelService hotelImp;

@PostMapping("/save")
public Hotel save(@RequestBody Hotel savHotel) {
	return hotelImp.save(savHotel);
	
}
@GetMapping("/getAll")
public List<Hotel> getAll(){
	return hotelImp.getAll();
}
@GetMapping("/getById/{id}")
public Optional<Hotel> getById(@PathVariable("id") String id) {
	return hotelImp.getById(id);
	
}
@PutMapping("/update/{id}")
public Hotel update(@PathVariable("id") String id,@RequestBody Hotel newhotel ) {
return hotelImp.update(id, newhotel);
	
}
@DeleteMapping("/deleteById/{id}")
public void deleteById(@PathVariable("id") String id){
	 hotelImp.deleteById(id);
}
@DeleteMapping("/deleteAll")
public void deleteAll() {
	hotelImp.deleteAll();
}
}

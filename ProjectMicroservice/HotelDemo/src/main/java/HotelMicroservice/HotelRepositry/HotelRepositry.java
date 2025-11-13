package HotelMicroservice.HotelRepositry;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import HotelMicroservice.model.Hotel;

@Repository
public interface HotelRepositry  extends JpaRepository<Hotel, String>{

}

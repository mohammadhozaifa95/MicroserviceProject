package DemoUser.external;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import DemoUser.dto.Hotel;
@FeignClient(name = "HOTELDEMO")
public interface HotelDemoService {

    @GetMapping("/hotel/getById/{id}")
    Hotel getHotel(@PathVariable("id") String id);

}




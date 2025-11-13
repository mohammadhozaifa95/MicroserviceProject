package DemoUser.external;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import DemoUser.dto.Rating;

@FeignClient(name = "RATINGSERVICE")

public interface RatingService {

    @PostMapping("/rating/save")
    Rating saveRating(@RequestBody Rating userRequestDto);
    
    @GetMapping("/rating/getById/{id}")
    Rating getRating(@PathVariable("id") Long id);

}


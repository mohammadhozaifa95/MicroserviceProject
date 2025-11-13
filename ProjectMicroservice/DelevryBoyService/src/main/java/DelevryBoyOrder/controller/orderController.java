package DelevryBoyOrder.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import DelevryBoyOrder.model.Order;
import DelevryBoyOrder.service.orderService;

@RestController
@RequestMapping("/o")
public class orderController {
    @Autowired
	private orderService orderService;
    @PostMapping("/order")
    public String sendOrder(@RequestBody Order order) {
    	orderService.serOrder(order);
		return "Order Reached sucessfully";
    	
    }
}

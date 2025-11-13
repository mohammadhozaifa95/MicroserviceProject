package DelevryBoyOrder.service;


import org.apache.kafka.common.internals.Topic;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import DelevryBoyOrder.model.Order;

@Service
public class orderService {
	private static final String TOPIC="user";
    @Autowired
	private KafkaTemplate<String, Order> kafkaTemplate;
    
    public void serOrder(Order order) {
    	kafkaTemplate.send(TOPIC,order);
    	System.out.println("Send Topic Sucessfully....");
    }
}

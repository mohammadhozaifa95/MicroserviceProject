package DelevryBoyOrder.model;

import java.util.List;

public class Order {
private int orderId;
private List <String> order;
private String orderlocation;
private String orderName;
public int getOrderId() {
	return orderId;
}
public void setOrderId(int orderId) {
	this.orderId = orderId;
}
public List<String> getOrder() {
	return order;
}
public void setOrder(List<String> order) {
	this.order = order;
}
public String getOrderlocation() {
	return orderlocation;
}
public void setOrderlocation(String orderlocation) {
	this.orderlocation = orderlocation;
}
public String getOrderName() {
	return orderName;
}
public void setOrderName(String orderName) {
	this.orderName = orderName;
}
public Order(int orderId, List<String> order, String orderlocation, String orderName) {
	super();
	this.orderId = orderId;
	this.order = order;
	this.orderlocation = orderlocation;
	this.orderName = orderName;
}
public Order() {
	super();
	// TODO Auto-generated constructor stub
}
@Override
public String toString() {
	return "Order [orderId=" + orderId + ", order=" + order + ", orderlocation=" + orderlocation + ", orderName="
			+ orderName + "]";
}




}

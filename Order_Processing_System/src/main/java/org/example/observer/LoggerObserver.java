package org.example.observer;

import org.example.model.Order;

public class LoggerObserver  implements  OrderObserver{
    @Override
    public void onOrderStatusChanged(Order order) {
        System.out.println("[Logger] Order " + order.getOrderId() + " status changed to " + order.getStatus());
    }


}

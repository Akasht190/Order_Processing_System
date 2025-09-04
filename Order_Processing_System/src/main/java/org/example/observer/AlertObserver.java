package org.example.observer;

import org.example.model.Order;

public class AlertObserver implements  OrderObserver{
    @Override
    public void onOrderStatusChanged(Order order) {
        System.out.println("[Alert] Sending alert for Order " + order.getOrderId() + ": Status changed to " + order.getStatus());
    }

}

package org.example.processor;
import  java.util.*;

import org.example.event.*;
import org.example.model.Order;
import org.example.model.OrderStatus;
import org.example.observer.OrderObserver;

public class EventProcessor {
    private Map<String, Order> orders = new HashMap<>();
    private List<OrderObserver> observers = new ArrayList<>();

    public void registerObserver(OrderObserver observer) {
        observers.add(observer);
    }

    private void notifyObservers(Order order) {
        for (OrderObserver observer : observers) {
            observer.onOrderStatusChanged(order);
        }
    }
    public void process(Event event) {
        switch (event.getEventType()) {
            case OrderCreated -> {
                OrderCreatedEvent oce = (OrderCreatedEvent) event;
                Order order = new Order(oce.orderId, oce.customerId, oce.items, oce.totalAmount);
                order.addEvent(event);
                orders.put(oce.orderId, order);
                System.out.println("Created order: " + oce.orderId);
                notifyObservers(order);
            }
            case PaymentReceived -> {
                PaymentReceivedEvent pre = (PaymentReceivedEvent) event;
                Order order = orders.get(pre.orderId);
                if (order != null) {
                    order.addEvent(event);
                    if (pre.amountPaid >= order.getTotalAmount()) {
                        order.setStatus(OrderStatus.PAID);
                    } else {
                        order.setStatus(OrderStatus.PARTIALLY_PAID);
                    }
                    notifyObservers(order);
                }
            }
            case ShippingScheduled -> {
                ShippingScheduledEvent sse = (ShippingScheduledEvent) event;
                Order order = orders.get(sse.orderId);
                if (order != null) {
                    order.addEvent(event);
                    order.setStatus(OrderStatus.SHIPPED);
                    notifyObservers(order);
                }
            }
            case OrderCancelled -> {
                OrderCancelledEvent oce = (OrderCancelledEvent) event;
                Order order = orders.get(oce.orderId);
                if (order != null) {
                    order.addEvent(event);
                    order.setStatus(OrderStatus.CANCELLED);
                    notifyObservers(order);
                }
            }
            default -> {
                System.out.println("[Warning] Unknown event type: " + event.getEventType());
            }
        }
    }


}

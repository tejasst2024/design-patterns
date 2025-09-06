package com.tejas.design_patterns.observer.product;

import com.tejas.design_patterns.observer.notification.INotificationObserver;

import java.util.ArrayList;
import java.util.List;

public class IphoneProduct implements IProductObservable {
    List<INotificationObserver> iphoneObservers = new ArrayList<>();

    @Override
    public void addObserver(INotificationObserver observer) {
        iphoneObservers.add(observer);
    }

    @Override
    public void updateStock(Integer stock) {
        iphoneObservers.forEach(INotificationObserver::notifyObserver);
    }
}

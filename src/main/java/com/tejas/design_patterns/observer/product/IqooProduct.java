package com.tejas.design_patterns.observer.product;

import com.tejas.design_patterns.observer.notification.INotificationObserver;

import java.util.ArrayList;
import java.util.List;

public class IqooProduct implements IProductObservable {

    List<INotificationObserver> iqooObservers = new ArrayList<>();

    @Override
    public void addObserver(INotificationObserver observer) {
        iqooObservers.add(observer);
    }

    @Override
    public void updateStock(Integer stock) {
        iqooObservers.forEach(INotificationObserver::notifyObserver);
    }
}

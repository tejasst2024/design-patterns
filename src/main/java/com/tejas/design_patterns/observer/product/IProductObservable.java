package com.tejas.design_patterns.observer.product;

import com.tejas.design_patterns.observer.notification.INotificationObserver;

public interface IProductObservable {

    void addObserver(INotificationObserver observer);

    void updateStock(Integer stock);
}

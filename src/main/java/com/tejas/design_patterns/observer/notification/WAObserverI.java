package com.tejas.design_patterns.observer.notification;

public class WAObserverI extends ObserverDetails implements INotificationObserver {

    public WAObserverI(String userId) {
        super(userId);
    }

    @Override
    public void notifyObserver() {
        System.out.println("Notification sent to user :" + getUserId() + " in WA");
    }
}

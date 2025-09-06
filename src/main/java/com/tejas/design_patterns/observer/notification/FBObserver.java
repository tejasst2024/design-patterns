package com.tejas.design_patterns.observer.notification;

public class FBObserver extends ObserverDetails implements INotificationObserver {

    public FBObserver(String userId) {
        super(userId);
    }

    @Override
    public void notifyObserver() {
        System.out.println("Notification sent to user :" + getUserId()  + " in Facebook");
    }
}

package com.tejas.design_patterns.observer.notification;

public class TelegramObserverI extends ObserverDetails implements INotificationObserver {

    public TelegramObserverI(String userId) {
        super(userId);
    }

    @Override
    public void notifyObserver() {
        System.out.println("Notification sent to user :" + getUserId() + " in Telegram");
    }
}

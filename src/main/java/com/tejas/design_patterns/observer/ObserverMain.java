package com.tejas.design_patterns.observer;

import com.tejas.design_patterns.observer.notification.FBObserver;
import com.tejas.design_patterns.observer.notification.INotificationObserver;
import com.tejas.design_patterns.observer.notification.TelegramObserverI;
import com.tejas.design_patterns.observer.notification.WAObserverI;
import com.tejas.design_patterns.observer.product.IphoneProduct;
import com.tejas.design_patterns.observer.product.IqooProduct;
import com.tejas.design_patterns.observer.product.IProductObservable;

import java.util.ArrayList;
import java.util.List;

public class ObserverMain {

    /***
     * When a client has to be notified when ever there is a changes on state of system. We use an Observer pattern.
     * This defines a one-to-many relationships, where when 1 in updated many has to be notified.
     * Two things:
     *  1. Observable : System State - IProductObservable
     *  2. Observers : Clients - INotificationObserver
     * Real time examples :
     *  1. Out of stock products, when available has to be notified to subscribers -
     *      Observable - Product Quantity Update
     *      Observer - Users
     */

    public static void main(String[] args) {
        IProductObservable iqooAction = new IqooProduct();
        IProductObservable iphoneAction = new IphoneProduct();
        List<INotificationObserver> iphoneObservers = new ArrayList<>() {{
            add(new FBObserver("FBUser1"));
            add(new WAObserverI("WAUser1"));
            add(new TelegramObserverI("TGUser2"));
        }};
        List<INotificationObserver> iqooObservers = new ArrayList<>() {{
            add(new FBObserver("FBUser2"));
            add(new FBObserver("FBUser3"));
            add(new TelegramObserverI("TGUser1"));
        }};
        iphoneObservers.forEach(iphoneAction::addObserver);
        iqooObservers.forEach(iqooAction::addObserver);
        iphoneAction.updateStock(10);
        iqooAction.updateStock(3);
    }
}

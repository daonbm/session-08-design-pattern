package com.re.design_pattern.behavioral.observer.tracking_account;

public interface Subject {

    void attach(Observer observer);

    void detach(Observer observer);

    void notifyAllObserver();
}

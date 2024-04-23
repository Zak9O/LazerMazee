package Multiplayer.Client;

import org.springframework.messaging.simp.stomp.StompSession;

public class SubscriptionChecker {

    private boolean isSubscribed = false;
    private final StompSession session;

    public SubscriptionChecker(StompSession session) {
        this.session = session;
    }

    public boolean isSubscribed() {
        return isSubscribed;
    }

    public void setSubscribed(boolean subscribed) {
        isSubscribed = subscribed;
    }

    public void awaitConfirmedSubscription() {
        while (!isSubscribed) {
            if (session != null) session.send("/app/checkSubscription", "");
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }
}

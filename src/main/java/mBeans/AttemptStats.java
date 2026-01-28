package mBeans;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Named;
import javax.management.*;
import java.io.Serializable;
import java.util.concurrent.atomic.AtomicInteger;

@Named("attemptStats")
@ApplicationScoped
public class AttemptStats implements AttemptStatsMBean, NotificationBroadcaster, Serializable {

    private final AtomicInteger totalAttempts = new AtomicInteger();
    private final AtomicInteger totalMisses = new AtomicInteger();
    private final AtomicInteger consecutiveMisses = new AtomicInteger();

    private final NotificationBroadcasterSupport broadcaster = new NotificationBroadcasterSupport();
    private long sequenceNumber = 0;

    @PostConstruct
    public void init() {
        MBeanRegistry.registerBean(this, "attemptStats");
    }

    @PreDestroy
    public void destroy() {
        MBeanRegistry.unregisterBean(this);
    }

    public void updateAttempt(boolean hit) {
        totalAttempts.incrementAndGet();
        if (!hit) {
            totalMisses.incrementAndGet();
            consecutiveMisses.incrementAndGet();
        } else {
            consecutiveMisses.set(0);
        }
        checkForConsecutiveMisses();
    }

    @Override
    public int getTotalAttempts() {
        return totalAttempts.get();
    }

    @Override
    public int getTotalMisses() {
        return totalMisses.get();
    }

    @Override
    public void checkForConsecutiveMisses() {
        if (consecutiveMisses.get() >= 3) {
            Notification notification = new Notification(
                    "consecutive.misses",
                    this,
                    sequenceNumber++,
                    System.currentTimeMillis(),
                    "3 consecutive misses detected."
            );
            broadcaster.sendNotification(notification);
            consecutiveMisses.set(0);
        }
    }

    @Override
    public void addNotificationListener(NotificationListener listener, NotificationFilter filter, Object handback) {
        broadcaster.addNotificationListener(listener, filter, handback);
    }

    @Override
    public void removeNotificationListener(NotificationListener listener) throws ListenerNotFoundException {
        broadcaster.removeNotificationListener(listener);
    }

    @Override
    public MBeanNotificationInfo[] getNotificationInfo() {
        String[] types = new String[]{"consecutive.misses"};
        String name = Notification.class.getName();
        String description = "Notification sent when 3 consecutive misses are recorded";
        return new MBeanNotificationInfo[]{
                new MBeanNotificationInfo(types, name, description)
        };
    }
}






package mBeans;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Named;

import java.io.Serializable;
import java.util.concurrent.atomic.AtomicInteger;

@Named("clickInterval")
@ApplicationScoped
public class ClickInterval implements ClickIntervalMBean, Serializable {

    private final AtomicInteger clickCount = new AtomicInteger();
    private long lastClickTime = -1;
    private long totalInterval = 0;

    @PostConstruct
    public void init() {
        MBeanRegistry.registerBean(this, "clickInterval");
    }

    @PreDestroy
    public void destroy() {
        MBeanRegistry.unregisterBean(this);
    }

    public synchronized void registerClick() {
        long currentTime = System.currentTimeMillis();
        if (lastClickTime != -1) {
            totalInterval += (currentTime - lastClickTime);
        }
        lastClickTime = currentTime;
        clickCount.incrementAndGet();
    }

    @Override
    public int getClickCount() {
        return clickCount.get();
    }

    @Override
    public double getAverageIntervalMillis() {
        int count = clickCount.get();
        if (count <= 1) {
            return 0.0;
        }
        return (double) totalInterval / (count - 1);
    }
}



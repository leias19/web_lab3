package mBeans;

import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;

@WebListener
public class AppStartupListener implements ServletContextListener {

    private AttemptStats attemptStats;
    private ClickInterval clickInterval;

    @Override
    public void contextInitialized(ServletContextEvent sce) {
        attemptStats = new AttemptStats();
        clickInterval = new ClickInterval();

        MBeanRegistry.registerBean(attemptStats, "attemptStats");
        MBeanRegistry.registerBean(clickInterval, "clickInterval");

        System.out.println("[INIT] MBeans registered manually.");
    }

    @Override
    public void contextDestroyed(ServletContextEvent sce) {
        MBeanRegistry.unregisterBean(attemptStats);
        MBeanRegistry.unregisterBean(clickInterval);
        System.out.println("[DESTROY] MBeans unregistered.");
    }
}

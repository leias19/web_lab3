package mBeans;

public interface AttemptStatsMBean {
    int getTotalAttempts();
    int getTotalMisses();
    void checkForConsecutiveMisses();
}


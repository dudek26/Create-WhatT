package eu.dudko.create_whatt.foundation.scheduler;

public abstract class RepeatingTask implements Runnable {

    public RepeatingTask() {
    }

    public abstract int getInterval();

}

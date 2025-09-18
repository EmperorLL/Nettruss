package io.github.nettrussworks.nettruss.core.eventbus.log;

@SuppressWarnings("ClassCanBeRecord")
public class LogAuthDataEvent {
    public final boolean isSuccess;

    public LogAuthDataEvent(boolean isSuccess) {
        this.isSuccess = isSuccess;
    }
}

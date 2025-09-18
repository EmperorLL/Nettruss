package io.github.nettrussworks.nettruss.core.eventbus.themes;

@SuppressWarnings("ClassCanBeRecord")
public class ThemesAuthDataEvent {
    public final boolean isAuth;

    public ThemesAuthDataEvent(boolean isAuth) {
        this.isAuth = isAuth;
    }
}

package com.lunahost.app;

import android.app.Application;
import androidx.appcompat.app.AppCompatDelegate;

public class LunahostApp extends Application {
    @Override
    public void onCreate() {
        super.onCreate();
        // The app is white-themed by design. Forcing light mode here means
        // a phone in system dark mode can't swap any of our views to a dark
        // (black) variant out from under us — which was the other half of
        // the black-flash bug.
        AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO);
    }
}

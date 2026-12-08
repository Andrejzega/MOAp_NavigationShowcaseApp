package com.example.navigationshowcaseapp;

import android.app.Application;

import androidx.appcompat.app.AppCompatDelegate;

public class Aplikacija extends Application {

    @Override
    public void onCreate() {
        super.onCreate();
        if (Nastavitve.temnaTema(this)) {
            AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES);
        } else {
            AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO);
        }
    }
}

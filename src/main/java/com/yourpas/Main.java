package com.yourpas;

import com.yourpas.ui.SplashScreen;

public class Main {

    // 🚨 Controls splash execution
    public static boolean splashShown = false;

    public static void main(String[] args) {
        if (!splashShown) {
            splashShown = true;
            new SplashScreen();
        }
    }
}

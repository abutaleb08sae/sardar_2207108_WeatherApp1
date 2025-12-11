package com.example.weather;

import javax.swing.*;

public class AppLauncher {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new com.example.weather.WeatherAppGui().setVisible(true);
            }
        });
    }
}

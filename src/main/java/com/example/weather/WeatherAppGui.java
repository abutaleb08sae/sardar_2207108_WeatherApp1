package com.example.weather;

import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;

public class WeatherAppGui extends JFrame {

    public WeatherAppGui() {
        super("Weather App");

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(450, 650);
        setLocationRelativeTo(null);
        setLayout(null);
        setResizable(false);

        addGuiComponents();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new WeatherAppGui().setVisible(true));
    }

    private void addGuiComponents() {

        JTextField searchTextField = new JTextField();
        searchTextField.setBounds(15, 15, 351, 45);
        searchTextField.setFont(new Font("Dialog", Font.PLAIN, 24));
        add(searchTextField);

        JButton searchButton =
                new JButton(loadImage("src/main/java/search.png"));
        searchButton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        searchButton.setBounds(375, 15, 45, 45);
        add(searchButton);


        JLabel weatherConditionImage =
                new JLabel(loadImage("src/main/java/cloudy.png"));
        weatherConditionImage.setBounds(0, 120, 450, 220);
        weatherConditionImage.setHorizontalAlignment(SwingConstants.CENTER);
        add(weatherConditionImage);


        JLabel temperatureText = new JLabel("10 C");
        temperatureText.setBounds(0, 340, 450, 60);
        temperatureText.setFont(new Font("Dialog", Font.BOLD, 48));
        temperatureText.setHorizontalAlignment(SwingConstants.CENTER);
        add(temperatureText);

        JLabel weatherConditionDesc = new JLabel("Cloudy");
        weatherConditionDesc.setBounds(0, 395, 450, 40);
        weatherConditionDesc.setFont(new Font("Dialog", Font.PLAIN, 32));
        weatherConditionDesc.setHorizontalAlignment(SwingConstants.CENTER);
        add(weatherConditionDesc);


        JLabel humidityImage =
                new JLabel(loadImage("src/main/java/humidity.png"));
        humidityImage.setBounds(15, 480, 74, 66);
        add(humidityImage);

        JLabel humidityText =
                new JLabel("<html><b>Humidity</b> 100%</html>");
        humidityText.setBounds(90, 485, 100, 55);
        humidityText.setFont(new Font("Dialog", Font.PLAIN, 16));
        add(humidityText);


        JLabel windspeedImage =
                new JLabel(loadImage("src/main/java/windspeed.png"));
        windspeedImage.setBounds(230, 480, 74, 66);
        add(windspeedImage);


        JLabel windspeedText =
                new JLabel("<html><b>Windspeed</b> 15km/h</html>");
        windspeedText.setBounds(310, 485, 120, 55);
        windspeedText.setFont(new Font("Dialog", Font.PLAIN, 16));
        add(windspeedText);
    }

    private ImageIcon loadImage(String resourcePath) {
        try {
            BufferedImage image = ImageIO.read(new File(resourcePath));
            return new ImageIcon(image);
        } catch (IOException e) {
            System.out.println("Image not found: " + resourcePath);
        }
        return null;
    }
}

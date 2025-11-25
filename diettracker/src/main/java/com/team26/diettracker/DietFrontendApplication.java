package com.team26.diettracker;

import java.awt.Desktop;
import java.io.File;

public class DietFrontendApplication {
    private static void openHomePage() {
        String url = "C:\\Users\\kelvi\\Downloads\\School Subjects\\Year 2\\Team Project Challenge\\Gitlab Repository Access\\25-26_CE201-col_team26\\diettracker\\src\\main\\resources\\static\\Homepage.html";
        if (Desktop.isDesktopSupported()) {
            try {
                Desktop.getDesktop().browse(new File(url).toURI());
            } catch (Exception e) {
                System.err.println(e.getMessage());
            }
        }
    }
    
    public static void main(String[] args) {
        openHomePage();
    }
}

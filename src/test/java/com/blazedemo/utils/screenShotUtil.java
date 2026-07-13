package com.blazedemo.utils;

import java.io.File;
import java.io.IOException;
import java.nio.file.StandardCopyOption;
import java.text.SimpleDateFormat;
import java.util.Date;


import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import com.google.common.io.Files;

public class screenShotUtil{

	

	public static String captureScreenshot(WebDriver driver, String testName) throws IOException {

        File source = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

        String destination = "Screenshots/" + testName + ".png";

        Files.copy(source, new File(destination));

        return destination;
    }
}
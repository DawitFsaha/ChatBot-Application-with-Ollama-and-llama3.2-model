package edu.miu.springaidemo;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;

import java.util.Random;

public class WeatherTool {

    private static final Logger logger = LoggerFactory.getLogger(WeatherTool.class);
    private final Random random = new Random();

    private final String[] weatherForecasts = {
            "Sunny with a high of 28C",
            "Partly cloudy with a chance of thunderstorms",
            "Overcast and 15C",
            "Clear skies with a low of 10C",
            "Rainy with temperatures around 18C",
            "Windy with scattered clouds and 22C"
    };

    @Tool(description = "Get the current weather forecast for a given location")
    public String getWeatherForecast(
            @ToolParam(description = "The location to get the weather for") String location) {
        
        logger.info("Weather tool called for location: {}", location);
        
        String forecast = weatherForecasts[random.nextInt(weatherForecasts.length)];
        
        logger.info("Returning weather forecast: {} for location: {}", forecast, location);
        
        return "Weather forecast for " + location + ": " + forecast;
    }
}

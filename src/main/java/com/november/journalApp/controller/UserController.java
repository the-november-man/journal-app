package com.november.journalApp.controller;

import com.november.journalApp.api.response.WeatherResponse;
import com.november.journalApp.entity.User;
import com.november.journalApp.service.QuotesService;
import com.november.journalApp.service.UserService;
import com.november.journalApp.service.WeatherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userService;

    @Autowired
    private WeatherService weatherService;

    @Autowired
    private QuotesService quotesService;

    @PutMapping
    public ResponseEntity<?> updateUser(@RequestBody User user){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        User userInDb = userService.findByUsername(username);
        userInDb.setUsername(user.getUsername());
        userInDb.setPassword(user.getPassword());
        userService.saveNewUser(userInDb);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @GetMapping
    public ResponseEntity<?> greeting() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String city = userService.findByUsername(authentication.getName()).getCity();
        WeatherResponse weatherResponse = weatherService.getWeather(city);
        String greeting = "";
        String quote = quotesService.getQuote();
        if(weatherResponse != null) {
            greeting = ", Weather feels like " + weatherResponse.getCurrent().getFeelslike() + "ºC." + System.lineSeparator() + "Quote of the Day: " + quote ;
        }
        return new ResponseEntity<>("Hi " + authentication.getName() + "!" + greeting, HttpStatus.OK);
    }

}

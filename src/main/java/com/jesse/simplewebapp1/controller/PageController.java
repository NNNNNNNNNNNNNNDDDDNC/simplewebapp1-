package com.jesse.simplewebapp1.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class PageController {
    
    @RequestMapping("/lyrics")
    public String displayLyrics(){
        return "index.html";
    }
}

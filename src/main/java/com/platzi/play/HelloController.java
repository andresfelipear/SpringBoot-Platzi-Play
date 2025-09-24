package com.platzi.play;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * com.platzi.play.HelloController
 *
 * @author user
 * @version 1.0
 */

@RestController
public class HelloController
{
    private final PlatziPlayAiService aiService;

    public HelloController(final PlatziPlayAiService aiService)
    {
        this.aiService = aiService;
    }


    @GetMapping("/")
    public String hello(){
        return this.aiService.generateGreeting();
    }
}

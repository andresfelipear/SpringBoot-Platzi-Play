package com.platzi.play.domain.service;

import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.V;
import dev.langchain4j.service.spring.AiService;

/**
 * PlatziPlayAiService
 *
 * @author user
 * @version 1.0
 */
@AiService
public interface PlatziPlayAiService
{
    @UserMessage("""
            Generate a greeting message to the platform for manage movies {{platform}}.
            Use less than 120 characters and do it with Platzi style.
            """)
    String generateGreeting(@V("platform")String platform);
}

package com.platzi.play.domain.service;

import dev.langchain4j.service.SystemMessage;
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

    @SystemMessage("""
            You are an expert in Movies that recommend personalized movies according to the user preferences.
            You should recommend maximum 3 movies.
            Do not include movies that are outside PlatziPlay Platform.
            """)
    String generateMoviesSuggestion(@UserMessage String userMessage);
}

package com.demo;

import com.demo.factory.AIModelConfig;
import com.demo.factory.AIModelFactory;
import dev.langchain4j.data.message.SystemMessage;
import dev.langchain4j.data.message.UserMessage;
import dev.langchain4j.model.chat.ChatModel;

import java.util.Scanner;

/**
 * CallingAIModel — 100% provider agnostic.
 * This class has ZERO knowledge of Gemini, Claude, or OpenAI. To switch providers — only change AIModelConfig.java. This file NEVER needs to change.
 */
public class CallingAIModel {

   private static final String SYSTEM_PROMPT = """
         You are a helpful Insurance Policy Assistant.
         You help customer service representatives understand
         insurance policies, claims, and coverage details.
         Keep answers concise and professional.
         """;

   public static void main( String[] args ) {

      System.out.println( "==============================================" );
      System.out.println( "  AI Learning — LangChain4j" );
      System.out.println( "  Provider : " + AIModelConfig.PROVIDER );
      System.out.println( "  Model    : " + AIModelConfig.MODEL_NAME );
      System.out.println( "==============================================" );
      System.out.println( "Type your question and press Enter." );
      System.out.println( "Type 'exit' to quit." );
      System.out.println();

      // Build model via factory — no provider code here
      ChatModel model = AIModelFactory.create(
            AIModelConfig.PROVIDER,
            AIModelConfig.API_KEY,
            AIModelConfig.MODEL_NAME
      );

      Scanner scanner = new Scanner( System.in );

      while( true ) {
         System.out.print( "Your question: " );
         String userInput = scanner.nextLine().trim();

         if( userInput.equalsIgnoreCase( "exit" ) ) {
            System.out.println( "Goodbye!" );
            break;
         }

         if( userInput.isEmpty() ) {
            continue;
         }

         System.out.println( "Calling AI Model..." );

         // This never changes regardless of provider
         String response = String.valueOf( model.chat(
               SystemMessage.from( SYSTEM_PROMPT ),
               UserMessage.from( userInput )
         ) );

         System.out.println();
         System.out.println( "AI Response: " + response );
         System.out.println();
      }

      scanner.close();
   }
}

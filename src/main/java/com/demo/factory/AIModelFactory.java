package com.demo.factory;

import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.googleai.GoogleAiGeminiChatModel;

/**
 * AIModelFactory — Creates the correct AI model based on provider. THIS is the only class that knows about specific providers. CallingAIModel never changes when switching providers. To switch provider: Change AIModelConfig.PROVIDER =
 * AIModelProvider.CLAUDE That's it. Nothing else changes.
 */
public class AIModelFactory {

   public static ChatModel create( AIModelProvider provider, String apiKey, String modelName ) {

      return switch( provider ) {

         case GEMINI -> GoogleAiGeminiChatModel.builder()
               .apiKey( apiKey )
               .modelName( modelName )
               .build();

         //            case CLAUDE -> AnthropicChatModel.builder()
         //                    .apiKey(apiKey)
         //                    .modelName(modelName)
         //                    .build();
         //
         //            case OPENAI -> OpenAiChatModel.builder()
         //                    .apiKey(apiKey)
         //                    .modelName(modelName)
         //                    .build();
         case CLAUDE -> null;
         case OPENAI -> null;
      };
   }
}

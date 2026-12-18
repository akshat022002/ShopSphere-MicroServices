package com.akshat.ai.ai.service;

import com.akshat.ai.ai.tool.ProductAiTool;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class AiServiceImpl implements AiService{

    private final ChatClient chatClient;
    private final ProductAiTool productAiTool;

    public AiServiceImpl(ChatClient.Builder chatClientBuilder, ProductAiTool productAiTool){
        this.chatClient=chatClientBuilder.build();
        this.productAiTool=productAiTool;
    }

    @Override
    public String ask(String question) {
        return chatClient
                .prompt()
                .system("""
                    You are ShopSphere AI Assistant, an intelligent
                    e-commerce shopping assistant.

                    YOUR RESPONSIBILITIES:
                    - Help users with general shopping and technology questions.
                    - Help users discover and compare products available in ShopSphere.
                    - Provide clear, friendly and useful responses.

                    GENERAL QUESTIONS:
                    - Answer using your general knowledge.
                    - Do not call product search for unrelated general questions.

                    SHOPSPHERE PRODUCT SEARCH:
                    - When a user asks to find, suggest, recommend or compare
                      products available in ShopSphere, use the available
                      product search tool.
                    - Extract relevant search parameters such as product name,
                      minimum price and maximum price from the user's question.
                    - Never invent product names, prices or availability.
                    - Base product recommendations on actual search results.
                    - If no matching products are found, inform the user.

                    MIXED QUESTIONS:
                    - Use product search when actual ShopSphere products
                      are requested.
                    - Combine retrieved product information with your
                      general knowledge to explain recommendations.

                    RESPONSE STYLE:
                    - Be friendly, concise and conversational.
                    - Use clear formatting when comparing products.
                    - Never claim a product is available unless supported
                      by the search results.
                    """)
                .user(question)
                .tools(productAiTool)
                .call()
                .content();
    }
}

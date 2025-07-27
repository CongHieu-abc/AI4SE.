package com.swp.myleague.model.entities.ChatMessage;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/chat")
public class ChatController {
    @GetMapping("")
public String showChatPage(Model model) {
    model.addAttribute("userId", "user_alice");
    model.addAttribute("userName", "Alice");
    model.addAttribute("userEmail", "alice@example.com");
    model.addAttribute("userPhoto", "https://example.com/avatar.jpg");
    model.addAttribute("conversationId", "conversation_1");
    return "1";
}
}

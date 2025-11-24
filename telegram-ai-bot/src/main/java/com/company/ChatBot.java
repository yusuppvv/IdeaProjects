package com.company;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.bots.TelegramLongPollingBot;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;

@Component
public class ChatBot extends TelegramLongPollingBot {

    @Value("${telegram.bot.username}")
    private String botUsername;

    @Value("${telegram.bot.token}")
    private String botToken;

    @Override
    public String getBotUsername() {
        return botUsername;
    }

    @Override
    public String getBotToken() {
        return botToken;
    }

    @Override
    public void onUpdateReceived(Update update) {
        if (update.hasMessage() && update.getMessage().hasText()) {
            String incoming = update.getMessage().getText();
            long chatId = update.getMessage().getChatId();

            String reply = generateReply(incoming, update.getMessage().getFrom().getFirstName());

            SendMessage msg = SendMessage.builder()
                    .chatId(String.valueOf(chatId))
                    .text(reply)
                    .build();
            try {
                execute(msg);
            } catch (TelegramApiException e) {
                e.printStackTrace();
            }
        }
    }

    /**
     * Oddiy qoida-asosli "AI" mantiqi.
     * Kerak bo'lsa bu yerga Machine Learning modelini chaqirish mumkin.
     */
    private String generateReply(String incoming, String userFirstName) {
        String text = incoming.trim().toLowerCase();

        // Salomlashuvlar
        if (text.matches(".*\\b(salom|assalomu aleykum|hayrli kun|hello|hi)\\b.*")) {
            return "Salom " + (userFirstName != null ? userFirstName : "") + "! Qanday yordam bera olaman?";
        }

        // Oddiy savollar
        if (text.contains("isming") || text.contains("kim")) {
            return "Men Java + Spring bilan yozilgan oddiy chatbotman. Meni developer topgun deb atagan :)";
        }

        if (text.contains("vaqt") || text.contains("soat")) {
            return "Uzr, men hozir soatni bilmayman, lekin siz yashayotgan qurilmadan soatni tekshiring.";
        }

        // Matnni tahlil: agar foydalanuvchi savol so'rasa -> javob berish urinish
        if (text.endsWith("?") || text.startsWith("qanday") || text.startsWith("nima")) {
            // juda oddiy "faq" usuli
            if (text.contains("java") || text.contains("suniy") || text.contains("ai")) {
                return "Java’da sun’iy intellekt qurish mumkin — DeepLearning4J, Weka yoki tashqi APIlardan foydalanish mumkin.";
            } else {
                return "Zoʻr savol! Ammo men hozircha oddiy javoblar beraman. Bu savolni keyingi versiyada batafsil javoblayman.";
            }
        }

        // Raqamli buyruqlar misoli: /start
        if (text.startsWith("/start")) {
            return "Xush kelibsiz! Men oddiy AI-chatbotman. Menga salom deb yozing yoki savol bering.";
        }

        // Agar matnda "help" yoki "yordam" bo'lsa
        if (text.contains("yordam") || text.contains("help")) {
            return "Siz quyidagilarni so'rashingiz mumkin:\n- Salom\n- Menga Java haqida savol berish\n- /start";
        }

        // Default: echo + taklif
        return "Siz yozdingiz: \"" + incoming + "\"\n\nAgar yordam kerak bo'lsa, 'yordam' deb yozing.";
    }
}

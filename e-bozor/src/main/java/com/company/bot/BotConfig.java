package com.company.bot;

import com.company.component.Components;
import com.company.users.UserRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.telegram.telegrambots.meta.TelegramBotsApi;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;
import org.telegram.telegrambots.updatesreceivers.DefaultBotSession;

@Configuration
public class BotConfig {

    private final UserRepository telegramUserRepository;

    public BotConfig(UserRepository telegramUserRepository) {
        this.telegramUserRepository = telegramUserRepository;
    }

   @Bean
   public MyBot myBot() {
        String botToken = Components.TELEGRAM_BOT_TOKEN; // Добавьте реальный токен
        return new MyBot(telegramUserRepository, botToken);
    }

    @Bean
    public String run() {
        try {
            TelegramBotsApi api = new TelegramBotsApi(DefaultBotSession.class);
            api.registerBot(myBot());
            return "SUCCES";
        } catch (TelegramApiException e) {
            throw new RuntimeException(e);
        }
    }
}

package com.company.bot;

import com.company.component.Components;
import com.company.component.smpt.SmptService;
import com.company.component.smpt.Sms;
import com.company.users.Status;
import com.company.users.UserRepository;
import com.company.users.UsersEntity;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.bots.TelegramLongPollingBot;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Update;

import java.util.Optional;

@Component
@AllArgsConstructor
public class MyBot extends TelegramLongPollingBot {
    private final UserRepository userRepository;
    private final SmptService smptService;

    public MyBot(UserRepository telegramUserRepository) {
    }


    @Override
    public void onUpdateReceived(Update update) {
        if (update.hasMessage() && update.getMessage().hasText()) {
            String message = update.getMessage().getText();
            if (message.equals("/start")) {
                startScript(update);
            }
            else if (message.equals("/register")) {
                sendMessage(update.getMessage().getChatId(), Components.TELEGRAM_BOT_REGISTER);
            }
            else if (message.contains("@gmail.com")){
                registerScript(update.getMessage().getChatId(), message);
            }
            else if (message.contains("@icloud.com")) {
                registerScript(update.getMessage().getChatId(), message);
            }
            else if (message.contains("@mail.ru")) {
                registerScript(update.getMessage().getChatId(), message);
            }
            else if (message.contains("@yandex.ru")) {
                registerScript(update.getMessage().getChatId(), message);
            }
            else if (message.contains("/confirm ")) {
                String  code = String.valueOf(Integer.parseInt(message.replace("/confirm ", "").trim()));
                if (!code.matches("\\d{6}")) {
                    sendMessage(update.getMessage().getChatId(), "Please enter a valid 6-digit verification code.");
                    return;
                }
                Optional<UsersEntity> optional = userRepository.findByChatIdAndVerifCodeAndVisibilityTrue(update.getMessage().getChatId(), code);
                if (optional.isPresent()) {

                }
            }
        }
    }

    private void registerScript(Long chatId, String txt) {
        Optional<UsersEntity> byEmailAndVisibilityTrue = userRepository.findByEmailAndVisibilityTrue(txt);
        if (byEmailAndVisibilityTrue.isPresent()) {
            sendMessage(chatId, Components.TELEGRAM_BOT_ALREADY_EXIST);
        }
        else {
            int i = (int) (Math.random() * 900000) + 100000;
            smptService.sendSms(new Sms(txt, "Your verification code is: " + i, "Verification code "));
            sendMessage(chatId, "Your verification code has been sent to " + txt + ". Please enter the code to complete registration.\n/confirm xxxx");
            UsersEntity usersEntity = UsersEntity
                    .builder()
                    .email(txt)
                    .status(Status.REGISTER)
                    .verifCode(i)
                    .chatId(chatId)
                    .build();
            userRepository.save(usersEntity);
        }
    }

    private void startScript(Update update) {
        sendMessage(update.getMessage().getChatId(), Components.TELEGRAM_BOT_WELCOME_MESSAGE);
        sendMessage(update.getMessage().getChatId(), Components.TELEGRAM_BOT_INSTRUCTION);
    }

    private void sendMessage(Long chatId, String s) {
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);
        sendMessage.setText(s);
        try {
            execute(sendMessage);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public String getBotUsername() {
        return Components.TELEGRAM_BOT_USERNAME;
    }
    @Override
    public String getBotToken() {
        return Components.TELEGRAM_BOT_TOKEN;
    }
}

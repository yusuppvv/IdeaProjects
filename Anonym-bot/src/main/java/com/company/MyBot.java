package com.company;

import org.telegram.telegrambots.bots.TelegramLongPollingBot;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.ReplyKeyboardMarkup;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.KeyboardButton;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.KeyboardRow;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;

import java.util.ArrayList;
import java.util.List;


public class MyBot extends TelegramLongPollingBot {
    private final String CHANNEL_ID = "-1002987788781";
    private final String BOT_TOKEN = "7576490300:AAFCydYpK4_-deq6oKeJ-PE8sxVj_bl_aIo";
    private final String BOT_USERNAME = "daily_emotions_pdp_bot";
    Status STATUS = Status.START;

    @Override
    public void onUpdateReceived(Update update) {
        if (update.hasMessage()) {
            if (update.getMessage().hasText()) {
                String text = update.getMessage().getText();
                if (text.equals("/start")) {
                    try {
                        sendMessage(update, "Welcome to our bot!");
                        STATUS = Status.REGISTER;
                        userRegister(update, STATUS);
                    } catch (TelegramApiException e) {
                        throw new RuntimeException(e);
                    }
                }
            }
            if (update.getMessage().hasContact() && STATUS == Status.REGISTERED) {
                try {
                    sendMessage(update, "Congratulations you successfully registered");
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }
        }
    }

    private void userRegister(Update update, Status status) throws TelegramApiException {
        sendMessage(update, "Bizning botimizdan foydalanishingiz uchun registratsiyadan o'tishingiz lozim.");
        sendMessageWithKeyboard(update, "Iltimos telefon raqamingizni jo'nating:", contactNumberButton());
        STATUS = Status.REGISTERED;
    }

    private void sendMessageWithKeyboard(Update update, String text, ReplyKeyboardMarkup replyKeyboardMarkup) throws TelegramApiException {
        SendMessage sendMessage = new SendMessage();
        sendMessage.setText(text);
        sendMessage.setChatId(update.getMessage().getChatId());
        sendMessage.setReplyMarkup(replyKeyboardMarkup);
        execute(sendMessage);
    }

    private ReplyKeyboardMarkup contactNumberButton() {
        KeyboardButton keyboardButton = new KeyboardButton();
        keyboardButton.setRequestContact(true);
        keyboardButton.setText("☎️ Telefon raqamni jo'natish");
        KeyboardRow row = new KeyboardRow();
        row.add(keyboardButton);
        List<KeyboardRow> rows = new ArrayList<>();
        rows.add(row);
        ReplyKeyboardMarkup replyKeyboardMarkup = new ReplyKeyboardMarkup();
        replyKeyboardMarkup.setKeyboard(rows);
        replyKeyboardMarkup.setOneTimeKeyboard(true);
        replyKeyboardMarkup.setResizeKeyboard(true);
        return replyKeyboardMarkup;
    }

    private void sendMessage(Update update, String text) throws TelegramApiException {
        SendMessage sendMessage = new SendMessage(update.getMessage().getChatId().toString(), text);
        try {
            execute(sendMessage);
        }
        catch (TelegramApiException e) {
            sendMessage(update, "Something went wrong please try again.");
            throw new TelegramApiException("Something went wrong please try again.");
        }
    }

    @Override
    public String getBotUsername() {
        return BOT_USERNAME;
    }

    @Override
    public String getBotToken() {
        return BOT_TOKEN;
    }
    public enum Status {
        START, REGISTER, REGISTERED
    }
}

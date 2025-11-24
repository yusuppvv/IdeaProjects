    package com.company;

    import lombok.SneakyThrows;
    import org.telegram.telegrambots.bots.TelegramLongPollingBot;
    import org.telegram.telegrambots.meta.TelegramBotsApi;
    import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
    import org.telegram.telegrambots.meta.api.objects.Update;
    import org.telegram.telegrambots.meta.exceptions.TelegramApiException;
    import org.telegram.telegrambots.updatesreceivers.DefaultBotSession;

    public class MyBot extends TelegramLongPollingBot {
        public static void main(String[] args) {
            try {
                TelegramBotsApi botsApi = new TelegramBotsApi(DefaultBotSession.class);
                botsApi.registerBot(new MyBot());
                System.out.println("Бот успешно запущен!");
            } catch (TelegramApiException e) {
                e.printStackTrace();
            }
        }

        @Override
        public void onUpdateReceived(Update update) {
            if (update.hasMessage() && update.getMessage().hasText()) {
                String userText = update.getMessage().getText();

                if (userText.equals("/start")) {
                    sendMessage(update, "Salom savolingizni bering:");
                    return;
                }

                GeminiExample geminiExample = new GeminiExample();
                String response = null;
                try {
                    response = geminiExample.askGemini(userText);
                } catch (Exception e) {
                    response = "❌ Xatolik yuz berdi: " + e.getMessage();
                    e.printStackTrace();
                }

                if (response == null || response.isBlank()) {
                    response = "⚠️ Javob olish mumkin bo‘lmadi. Model mavjudligini tekshiring.";
                }

                sendMessage(update, response);
            }
        }


        @SneakyThrows
        private void sendMessage(Update update, String text) {
            SendMessage sendMessage = new SendMessage();
            sendMessage.setChatId(update.getMessage().getChatId());
            sendMessage.setText(text);
            execute(sendMessage);
        }

        @Override
        public String getBotUsername() {
            return "https://t.me/gemini_yusupovs_bot";
        }
        @Override
        public String getBotToken() {
            return "8183547644:AAECp95MpDck6JDwgBuntrbVwqbHIfZl3Dg";
        }
    }

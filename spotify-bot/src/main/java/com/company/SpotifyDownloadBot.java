package com.company;

@Component
public class SpotifyDownloadBot extends TelegramLongPollingBot {

    @Override
    public String getBotUsername() {
        return "@azizbek_yusuppvv_bot";
    }

    @Override
    public String getBotToken() {
        return "7731085874:AAHp9hsyp6L_k4cBibpsLQVWbsTzrCf6n-M";
    }

    @Override
    public void onUpdateReceived(Update update) {
        if (update.hasMessage() && update.getMessage().hasText()) {
            String message = update.getMessage().getText();

            if (message.contains("spotify.com")) {
                // 1. Spotify linkdan track ID olish
                String trackId = extractTrackId(message);

                // 2. Spotify API orqali qo‘shiq nomini olish
                String songName = getSpotifyTrackName(trackId);

                // 3. YouTube’dan yuklab olish
                File mp3File = downloadFromYoutube(songName);

                // 4. Foydalanuvchiga yuborish
                try {
                    execute(SendAudio.builder()
                        .chatId(update.getMessage().getChatId().toString())
                        .audio(new InputFile(mp3File))
                        .build()
                    );
                } catch (Exception e) {
                    e.printStackTrace();
                }
            } else {
                sendText(update.getMessage().getChatId(), "Spotify link yuboring 🎵");
            }
        }
    }

    private String extractTrackId(String url) {
        return url.substring(url.lastIndexOf("/") + 1).split("\\?")[0];
    }

    private String getSpotifyTrackName(String trackId) {
        // Spotify API orqali qo‘shiq nomi va ijrochini olish
        // OAuth token kerak bo‘ladi
        return "Artist - SongTitle";
    }

    private File downloadFromYoutube(String songName) {
        try {
            String command = String.format("yt-dlp -x --audio-format mp3 \"ytsearch:%s\" -o \"song.%%(ext)s\"", songName);
            Process process = new ProcessBuilder(command.split(" ")).start();
            process.waitFor();
            return new File("song.mp3");
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    private void sendText(Long chatId, String text) {
        try {
            execute(SendMessage.builder()
                .chatId(chatId.toString())
                .text(text)
                .build()
            );
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

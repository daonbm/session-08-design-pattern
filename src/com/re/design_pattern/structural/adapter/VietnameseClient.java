package com.re.design_pattern.structural.adapter;

public class VietnameseClient {

    public static void main(String[] args) {
        VietnameseClient vnClient = new VietnameseClient();
        vnClient.send("Xin chào"); // dịch sang tiếng Thái
    }

    private void send(String toLanguage) {
        ThailanAdaptee thailanAdaptee = new ThailanAdaptee(); // Adaptee
        EnglishAdaptee englishAdaptee = new EnglishAdaptee();
        JapaneseAdaptee japaneseAdaptee = new JapaneseAdaptee();

        // VietnameseTarget sẽ nhận yêu cầu từ VietnameClient
        // vnTarget sẽ gửi yêu cầu của vnClient tới TranslaterAdapter (Adapter)
        // Adapter nhận yêu cầu từ vnTarger, tương tác trực tiếp với Adaptee
//        VietnameseTarget vnTarget = new TranslatorAdapter(thailanAdaptee);
//        VietnameseTarget vnTarget = new TranslatorAdapter(englishAdaptee);
        VietnameseTarget vnTarget = new TranslatorAdapter(japaneseAdaptee);

        vnTarget.send(toLanguage); // -> "สวัสดี"
    }
}

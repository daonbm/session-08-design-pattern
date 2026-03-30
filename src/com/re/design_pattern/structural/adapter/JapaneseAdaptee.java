package com.re.design_pattern.structural.adapter;

public class JapaneseAdaptee {

    public void receive(String words) {
        System.out.println("\nRetrieving words from Adapter...");
        System.out.println(words);
    }

    public String translate(String vietnameseWords) {
        System.out.printf("%s translated!", vietnameseWords);
        // return "こんにちは";// Xin chào
        return "Kon'nichiwa"; // Xin chào
    }
}

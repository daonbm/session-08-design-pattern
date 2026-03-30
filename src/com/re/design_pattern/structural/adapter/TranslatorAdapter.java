package com.re.design_pattern.structural.adapter;

public class TranslatorAdapter implements VietnameseTarget {
    private JapaneseAdaptee japaneseAdaptee;
    private EnglishAdaptee englishAdaptee;
    private ThailanAdaptee thaiLanAdaptee;

    public String name;

    public TranslatorAdapter(JapaneseAdaptee japaneseAdaptee) {
        this.japaneseAdaptee = japaneseAdaptee;
    }

    public TranslatorAdapter(EnglishAdaptee englishAdaptee) {
        this.englishAdaptee = englishAdaptee;
    }

    public TranslatorAdapter(ThailanAdaptee thaiLanAdaptee) {
        this.thaiLanAdaptee = thaiLanAdaptee;
    }

    @Override
    public void send(String words) {
        String translatedWords = "";

        if (englishAdaptee != null) {
            translatedWords = englishAdaptee.translate(words);
            englishAdaptee.receive(translatedWords);
        } else if (japaneseAdaptee != null) {
            translatedWords = japaneseAdaptee.translate(words);
            japaneseAdaptee.receive(translatedWords);
        } else if (thaiLanAdaptee != null) {
            translatedWords = thaiLanAdaptee.translate(words);
            thaiLanAdaptee.receive(translatedWords);
        }
    }
}

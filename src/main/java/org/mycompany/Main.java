package org.mycompany;

import com.google.cloud.translate.Translate;
import com.google.cloud.translate.TranslateOptions;
import com.sun.java.accessibility.util.Translator;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;

public class Main {
    public static void main(String[] args) {
        Translate translate = TranslateOptions.getDefaultInstance().getService();
        MyTranslationService myTranslationService = new MyTranslationService(translate);
        System.out.println("Translate: " + myTranslationService.translateWithGoogle("Hello world.", "ru"));
    }

//    public static void main(String[] args) throws IOException {
//        String text = "Hello world!";
//        //Translated text: Hallo Welt!
//        System.out.println("Translated text: " + translate("en", "de", text));
//    }
//
//    private static String translate(String langFrom, String langTo, String text) throws IOException {
//        // INSERT YOU URL HERE
//        String urlStr = "https://your.google.script.url" +
//                "?q=" + URLEncoder.encode(text, "UTF-8") +
//                "&target=" + langTo +
//                "&source=" + langFrom;
//        URL url = new URL(urlStr);
//        StringBuilder response = new StringBuilder();
//        HttpURLConnection con = (HttpURLConnection) url.openConnection();
//        con.setRequestProperty("User-Agent", "Mozilla/5.0");
//        BufferedReader in = new BufferedReader(new InputStreamReader(con.getInputStream()));
//        String inputLine;
//        while ((inputLine = in.readLine()) != null) {
//            response.append(inputLine);
//        }
//        in.close();
//        return response.toString();
//    }

}

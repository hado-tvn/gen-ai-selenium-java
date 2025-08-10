package ai;


import dev.langchain4j.model.chat.listener.ChatModelListener;
import dev.langchain4j.model.googleai.GoogleAiGeminiChatModel;
import helper.Browser;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class AI {

    private static String PROMPT = """
            You are a web automation expert. Your task is to generate a selenium locator for a given element based on the provided HTML.
            get the selenium locator for {element} with the following html
            ```
            {html}
            ```
            return with css selector, dont explain, just return the locator
            """;
    private static String getLocatorByAI(String element, String html) {
        GoogleAiGeminiChatModel geminiChatModel = GoogleAiGeminiChatModel.builder()
                .apiKey("<your-germini-api-key>")
                .modelName("gemini-2.0-flash")
                .listeners(List.of(new Listener()))
                .build();

        String chatResponse  = geminiChatModel.chat(PROMPT.replace("{element}", element).replace("{html}", html));
        Pattern pattern = Pattern.compile("(?s)```.*?\\n(.*?)\\n```");
        Matcher matcher = pattern.matcher(chatResponse);
        String locator = "";
        if (matcher.find()) {
            locator= matcher.group(1);
        }
        return locator;
    }

    public static WebElement getElementByAI(String prompt){
        String locator = getLocatorByAI(prompt, Browser.getPageSource());
        return Browser.getElement(By.cssSelector(locator));
    }

    public static void fill(String prompt,String inputValue){
        getElementByAI(prompt).sendKeys(inputValue);
    }

    public static void click(String prompt){
        getElementByAI(prompt).click();
    }

}

package tests.examples;

import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;

public class TextBoxTests extends TestBase {

    @Test
    void successfulFillFormTest(){
        open("/text-box");
        $("[id=userName]").setValue("Renata Fatykhova");
        $("[id=userEmail]").setValue("ren.fat@gmail.com");
        $("[id=currentAddress]").setValue("first address");
        $("[id=permanentAddress]").setValue("second address");
        $("[id=submit]").click();

        $("[id=output] [id=name]").shouldHave(text("Renata Fatykhova"));
        $("[id=output] [id=email]").shouldHave(text("ren.fat@gmail.com"));
        $("[id=output] [id=currentAddress]").shouldHave(text("first address"));
        $("[id=output] [id=permanentAddress]").shouldHave(text("second address"));

    }
}

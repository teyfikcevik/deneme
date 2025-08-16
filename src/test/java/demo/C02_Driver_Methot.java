package demo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class C02_Driver_Methot {

    public static void main(String[] args) {

        //driver method oluştur
        WebDriver driver = new ChromeDriver();

        //siteye git
        driver.get("https://ayvakti.net/");

        //sitenin Title
        String title = driver.getTitle();
        System.out.println("title = " + title);

        //sitenin Url
        String Url = driver.getCurrentUrl();
        System.out.println("Url = " + Url);

        //Naviget metot
        driver.navigate().to("https://www.amazon.com.tr/");

        //geri gel
        driver.navigate().back();

        //ileri gider
        driver.navigate().forward();
        String a = driver.getTitle();
        System.out.println("a = " + a);

    }
}

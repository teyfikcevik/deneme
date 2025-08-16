package demo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class C01_Web_Driver {

    public static void main(String[] args) {

        //ilk önce driver tanıtılır
        WebDriver driver = new ChromeDriver();
        driver.get("https://ayvakti.net/");

        String title = driver.getTitle();
        System.out.println("title = " + title);

        String url = driver.getCurrentUrl();
        System.out.println("url = " + url);

    }
}

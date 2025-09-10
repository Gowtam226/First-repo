import org.openqa.selenium.Alert;
import org.openqa.selenium.chrome.ChromeDriver;

public class SecondAlert {

	public static void main(String[] args) {
		
		ChromeDriver d = new ChromeDriver();
		
		d.manage().window().maximize();
		
		Alert a = d.switchTo().alert();
		
		a.accept();
		
		a.dismiss();
		
		
	}
}

package TestNG;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class dataProvider {
@Test(dataProvider = "details", groups = "regression")
public void login(String un, String pw)
{
	System.out.println(un+"--"+pw);
}
@Test(dataProvider = "url",priority = -1)
public void url(String Website, String url,String type)
{
	System.out.println(Website+"--"+url+"--"+type);
}
	@DataProvider
	public Object[][] details()
	{
		Object[][] obj = new Object [2][2];
		obj [0][0]="Dhoni";
		obj[0][1]="Dhoni7";
		obj[1][0]="Virat";
		obj[1][1]="Virat18";
		return obj;
		
	}
	@DataProvider
	public Object[][] url()
	{
		Object[][] obj= new Object[3][3];
		obj [0][0]="Youtube";
		obj[0][1]="https://www.youtube.com";
		obj [0][2]="Audio&Video";
		obj[1][0]="Amazon";
		obj[1][1]="https://www.amazon.com";
		obj[1][2]="Shopping site";
		obj[2][0]="Instagram";
		obj[2][1]="https://www.instagram.com";
		obj[2][2]="Social Network";
		return obj;
	}
}

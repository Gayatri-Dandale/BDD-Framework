package iHelper;

import java.time.Duration;

public interface IWebDriver {

	void get(String url);
	String getCurrentUrl();
	String getTitle();
	
	void to(String url);
	void forward();
	void back();
	void refresh();
	
	void implicitlyWait(Duration d);
	void pageLoadTimerOut(Duration d);
	
	void maximize();
	void minimize();
	void fullScreen();
	
	void deleteAllCookies();
	void quit();
	void close();
	
}

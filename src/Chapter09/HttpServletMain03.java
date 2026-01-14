package Chapter09;

public class HttpServletMain03 {

	public static void main(String[] args) {
		http(new LoginService());
		http(new FileDownloadService());

	}
	
	//method
	public static void http(HttpServlet a) {
		a.service();
	}

}

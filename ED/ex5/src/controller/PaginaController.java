package controller;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.regex.Pattern;
import java.util.regex.Matcher;
import java.util.ArrayList;

public class PaginaController {
	private static final Pattern urlPattern = Pattern.compile(
	"(?:^|[\\W])((ht|f)tp(s?):\\/\\//www\\.)"+ "(([\\w\\-]+\\.){1,}?([\\w\\-.~]+\\/?)*"+"[\\p(Alnum).,%=?&#\\-+()\\[\\]\\*$~@!:/{};']*)",Pattern.CASE_INSENSITIVE | Pattern.MULTILINE | Pattern.DOTALL);
		private String dominio;
		private ArrayList <String> visitei;
		
		public PaginaController(String dominio) {
			super();
			this.dominio = dominio;
			this.visitei = new ArrayList<String>();
		}
		
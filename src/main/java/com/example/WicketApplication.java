package com.example;

import org.apache.wicket.csp.CSPDirective;
import org.apache.wicket.csp.CSPDirectiveSrcValue;
import org.apache.wicket.markup.html.WebPage;
import org.apache.wicket.protocol.http.WebApplication;

public class WicketApplication extends WebApplication {
	@Override
	public Class<? extends WebPage> getHomePage() {
		return HomePage.class;
	}

	@Override
	public void init() {
		super.init();

		// needed for the styling used by the quickstart
		getCspSettings().blocking()
				.add(CSPDirective.STYLE_SRC, CSPDirectiveSrcValue.SELF)
				.add(CSPDirective.STYLE_SRC, "https://fonts.googleapis.com/css")
				.add(CSPDirective.FONT_SRC, "https://fonts.gstatic.com");

		mountPage("/home", HomePage.class);
		mountPage("/personal-data", PersonalDataPage.class);
		mountPage("/success", SuccessPage.class);
	}

	@Override
	public org.apache.wicket.RuntimeConfigurationType getConfigurationType() {
		String config = System.getProperty("wicket.configuration");
		if (config == null) {
			config = System.getenv("WICKET_CONFIGURATION");
		}
		if ("deployment".equalsIgnoreCase(config)) {
			return org.apache.wicket.RuntimeConfigurationType.DEPLOYMENT;
		}
		return org.apache.wicket.RuntimeConfigurationType.DEVELOPMENT;
	}
}

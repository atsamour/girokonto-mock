package com.example;

import org.apache.wicket.markup.html.link.Link;

public class SuccessPage extends BasePage {
    private static final long serialVersionUID = 1L;

    public SuccessPage() {
        super();
        add(new Link<Void>("homeLink") {
            private static final long serialVersionUID = 1L;

            @Override
            public void onClick() {
                setResponsePage(HomePage.class);
            }
        });
    }
}

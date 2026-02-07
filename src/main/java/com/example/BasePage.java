package com.example;

import org.apache.wicket.markup.head.CssHeaderItem;
import org.apache.wicket.markup.head.IHeaderResponse;
import org.apache.wicket.markup.html.WebPage;
import org.apache.wicket.request.resource.PackageResourceReference;

public class BasePage extends WebPage {
    private static final long serialVersionUID = 1L;

    public BasePage() {
        // Add header and footer components here if they were dynamic
        // For now, they are static in HTML for simplicity,
        // but typically you'd add Panels here.
    }

    @Override
    public void renderHead(IHeaderResponse response) {
        super.renderHead(response);
        response.render(CssHeaderItem.forUrl("style.css"));
    }
}

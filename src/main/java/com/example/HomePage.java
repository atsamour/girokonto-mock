package com.example;

import org.apache.wicket.markup.html.form.StatelessForm;

import org.apache.wicket.util.string.StringValue;

public class HomePage extends BasePage {
    private static final long serialVersionUID = 1L;

    public HomePage() {
        super();

        // Form - Use StatelessForm
        StatelessForm<Void> form = new StatelessForm<Void>("form") {
            private static final long serialVersionUID = 1L;

            @Override
            protected void onSubmit() {
                // Get request parameter manually since we are using raw HTML inputs for
                // statelessness
                StringValue typeParam = getRequest().getRequestParameters().getParameterValue("customerType");
                String type = typeParam.toString("NEW"); // Default to NEW if missing

                if ("NEW".equals(type)) {
                    setResponsePage(PersonalDataPage.class);
                } else {
                    // Logic for existing customer
                    // For now stay on page or different flow
                }
            }
        };
        add(form);
    }
}

package com.example;

import org.apache.wicket.markup.html.form.TextField;
import org.apache.wicket.model.Model;

public class PersonalDataPage extends BasePage {
        private static final long serialVersionUID = 1L;

        // Static nested class for the behavior
        private static class ErrorClassAppender extends org.apache.wicket.behavior.Behavior {
                private static final long serialVersionUID = 1L;

                @Override
                public void onComponentTag(org.apache.wicket.Component component,
                                org.apache.wicket.markup.ComponentTag tag) {
                        super.onComponentTag(component, tag);
                        if (component.hasErrorMessage()) {
                                String existingClass = tag.getAttribute("class");
                                tag.put("class", existingClass == null ? "error-field"
                                                : existingClass + " error-field");
                        }
                }
        }

        public PersonalDataPage() {
                super();
                // Custom Behavior for Error Styling
                org.apache.wicket.behavior.Behavior errorClassAppender = new ErrorClassAppender();

                org.apache.wicket.markup.html.form.StatelessForm<?> form = new org.apache.wicket.markup.html.form.StatelessForm<>(
                                "form") {
                        @Override
                        protected void onSubmit() {
                                setResponsePage(SuccessPage.class);
                        }
                };
                add(form);

                // Feedback Panel
                form.add(new org.apache.wicket.markup.html.panel.FeedbackPanel("feedback"));

                // Title Checkboxes
                form.add(new org.apache.wicket.markup.html.form.CheckBox("titleDr",
                                Model.of(Boolean.FALSE)));
                form.add(new org.apache.wicket.markup.html.form.CheckBox("titleProf",
                                Model.of(Boolean.FALSE)));
                // Text Fields
                form.add(new TextField<>("firstName", Model.of("")).setRequired(true).setLabel(Model.of("Vorname"))
                                .add(errorClassAppender));
                form.add(new TextField<>("lastName", Model.of("")).setRequired(true).setLabel(Model.of("Nachname"))
                                .add(errorClassAppender));
                // Identity - Continued
                form.add(new TextField<>("birthName", Model.of("")).add(errorClassAppender));
                form.add(new TextField<>("mobileNumber", Model.of("")).setRequired(true)
                                .setLabel(Model.of("Mobilnummer")).add(errorClassAppender));

                // Email
                // form.add(new TextField<>("email",
                // Model.of("")).setRequired(true).setLabel(Model.of("E-Mail")).add(errorClassAppender));

                // Address
                /*
                 * java.util.List<String> countryOptions =
                 * java.util.Arrays.asList("Deutschland", "Österreich", "Schweiz",
                 * "Niederlande", "Frankreich", "Andere");
                 */
                /*
                 * form.add(new org.apache.wicket.markup.html.form.DropDownChoice<>("country",
                 * Model.of("Deutschland"),
                 * countryOptions).add(errorClassAppender));
                 */

                // Back Button - Use BookmarkablePageLink for stateless navigation
                form.add(new org.apache.wicket.markup.html.link.BookmarkablePageLink<>("backButton", HomePage.class));
        }

}

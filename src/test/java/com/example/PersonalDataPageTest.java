package com.example;

import org.apache.wicket.util.tester.WicketTester;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.assertTrue;

public class PersonalDataPageTest {
    private WicketTester tester;

    @Before
    public void setUp() {
        tester = new WicketTester(new WicketApplication());
    }

    @Test
    public void testPersonalDataPageIsStateless() {
        tester.startPage(PersonalDataPage.class);
        tester.assertRenderedPage(PersonalDataPage.class);
        // This assertion checks if the last rendered page is stateless
        assertTrue("PersonalDataPage is not stateless!", tester.getLastRenderedPage().isPageStateless());
    }
}

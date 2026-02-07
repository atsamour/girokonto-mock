package com.example;

import org.apache.wicket.util.tester.WicketTester;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.assertTrue;

public class HomePageTest {
    private WicketTester tester;

    @Before
    public void setUp() {
        tester = new WicketTester(new WicketApplication());
    }

    @Test
    public void testHomePageIsStateless() {
        tester.startPage(HomePage.class);
        tester.assertRenderedPage(HomePage.class);
        // This assertion checks if the last rendered page is stateless
        assertTrue("HomePage is not stateless!", tester.getLastRenderedPage().isPageStateless());
    }
}

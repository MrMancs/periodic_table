package com.example.periodic_table;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

public class PeriodicTableTest {
    PeriodicTableController controller;

    @Before
    public void testBefore() {
        controller = new PeriodicTableController();
        controller.isRunningTest = true;
    }

    @Test
    public void testController(){
        controller.initialize(null, null);
    }

    @After
    public void testAfter() {
        controller.isRunningTest = false;
    }
}

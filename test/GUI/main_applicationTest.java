/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package GUI;

import junit.framework.TestCase;

/**
 *
 * @author hp
 */
public class main_applicationTest extends TestCase {
    
    public main_applicationTest(String testName) {
        super(testName);
    }
    
    protected void setUp() throws Exception {
        super.setUp();
    }
    
    protected void tearDown() throws Exception {
        super.tearDown();
    }

    /**
     * Test of main method, of class main_application.
     */
    public void testMain() {
        System.out.println("main");
        String[] args = null;
        main_application.main(args);
      
    }
    
}

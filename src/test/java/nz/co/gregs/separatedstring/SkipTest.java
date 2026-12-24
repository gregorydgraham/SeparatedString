/*
 * Copyright 2026 Gregory Graham.
 *
 * Commercial licenses are available, please contact info@gregs.co.nz for details.
 * 
 * This work is licensed under the Creative Commons Attribution-NonCommercial-ShareAlike 4.0 International License. 
 * To view a copy of this license, visit http://creativecommons.org/licenses/by-nc-sa/4.0/ 
 * or send a letter to Creative Commons, PO Box 1866, Mountain View, CA 94042, USA.
 * 
 * You are free to:
 *     Share - copy and redistribute the material in any medium or format
 *     Adapt - remix, transform, and build upon the material
 * 
 *     The licensor cannot revoke these freedoms as long as you follow the license terms.               
 *     Under the following terms:
 *                 
 *         Attribution - 
 *             You must give appropriate credit, provide a link to the license, and indicate if changes were made. 
 *             You may do so in any reasonable manner, but not in any way that suggests the licensor endorses you or your use.
 *         NonCommercial - 
 *             You may not use the material for commercial purposes.
 *         ShareAlike - 
 *             If you remix, transform, or build upon the material, 
 *             you must distribute your contributions under the same license as the original.
 *         No additional restrictions - 
 *             You may not apply legal terms or technological measures that legally restrict others from doing anything the 
 *             license permits.
 * 
 * Check the Creative Commons website for any details, legalese, and updates.
 */
package nz.co.gregs.separatedstring;

import static nz.co.gregs.separatedstring.Skip.*;
import static org.hamcrest.Matchers.*;
import static org.hamcrest.MatcherAssert.*;
import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
//import static org.junit.Assert.*;

/**
 * Tests for the Skip enum.
 *
 * @author Gregory Graham
 */
public class SkipTest {
  
  /**
   * default constructor.
   */
  public SkipTest() {
  }
  
  @BeforeClass
  public static void setUpClass() {
  }
  
  @AfterClass
  public static void tearDownClass() {
  }
  
  @Before
  public void setUp() {
  }
  
  @After
  public void tearDown() {
  }

  /**
   * Test of values method, of class Skip.
   */
  @Test
  public void testValues() {
    Skip[] result = Skip.values();
    assertThat(result.length, is(4));
    assertThat(result, is(arrayContainingInAnyOrder(Ask,Keep,Ignore,Undecided)));
  }

  /**
   * Test of valueOf method, of class Skip.
   */
  @Test
  public void testValueOf() {
    for (Skip expected : Skip.values()) {
      String name = expected.name();
      Skip result = Skip.valueOf(name);
      assertThat(result, is(expected));
    }
  }

  /**
   * Test of isSkip method, of class Skip.
   */
  @Test
  public void testIsSkip() {
    assertThat(Ignore.isSkip(), is(true));
    assertThat(Ask.isSkip(), is(false));
    assertThat(Keep.isSkip(), is(false));
    assertThat(Undecided.isSkip(), is(false));
  }

  /**
   * Test of isKeep method, of class Skip.
   */
  @Test
  public void testIsKeep() {
    assertThat(Keep.isKeep(), is(true));
    assertThat(Ask.isKeep(), is(false));
    assertThat(Ignore.isKeep(), is(false));
    assertThat(Undecided.isKeep(), is(false));
  }
  
}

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

import static nz.co.gregs.separatedstring.EmptyOrFull.*;
import static org.hamcrest.Matchers.*;
import static org.hamcrest.MatcherAssert.*;
import org.junit.Test;

/**
 * Tests for EmptyOrFull functions
 *
 * @author Gregory Graham
 */
public class EmptyOrFullTest {
  
  /**
   * Default constructor.
   */
  public EmptyOrFullTest() {
  }

  /**
   * Test of values method, of class EmptyOrFull.
   */
  @Test
  public void testValues() {
    EmptyOrFull[] result = EmptyOrFull.values();
    assertThat(result.length, is(4));
    assertThat(result, is(arrayContainingInAnyOrder(Empty, Full, HasContent, Overfull)));
  }

  /**
   * Test of valueOf method, of class EmptyOrFull.
   */
  @Test
  public void testValueOf() {
    for (EmptyOrFull expected : EmptyOrFull.values()) {
      String name = expected.name();
      EmptyOrFull result = EmptyOrFull.valueOf(name);
      assertThat(result, is(expected));
    }
  }

  /**
   * Test of isEmpty method, of class EmptyOrFull.
   */
  @Test
  public void testIsEmpty() {
    assertThat(Empty.isEmpty(), is(true));
    assertThat(HasContent.isEmpty(), is(false));
    assertThat(Full.isEmpty(), is(false));
    assertThat(Overfull.isEmpty(), is(false));
  }

  /**
   * Test of isNotEmpty method, of class EmptyOrFull.
   */
  @Test
  public void testIsNotEmpty() {
    assertThat(Empty.isNotEmpty(), is(false));
    assertThat(HasContent.isNotEmpty(), is(true));
    assertThat(Full.isNotEmpty(), is(true));
    assertThat(Overfull.isNotEmpty(), is(true));
  }
  
}

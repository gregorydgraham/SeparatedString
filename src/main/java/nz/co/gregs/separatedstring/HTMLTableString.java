/*
 * Copyright 2025 Gregory Graham.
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

import java.util.List;
import java.util.function.Function;

/**
 * Creates a string formatter that produces simple HTML tables.
 *
 * <p>
 * A simple wrapper around SeparatedString to make simple HTML tables very simple</p>
 *
 * @author Gregory Graham
 */
public class HTMLTableString {

  /**
   * Creates a string formatter that produces simple HTML tables.
   *
   * <p>
   * A simple wrapper around SeparatedString to make simple HTML tables very simple</p>
   *
   */
  public HTMLTableString() {
  }

  private final SeparatedString htmlTableFormatter = new SeparatedString()
          .separatedBy("")
          .withLineStartSequence("<tr>")
          .withLineEndSequence("</tr>" + System.getProperty("line.separator"))
          .withThisBeforeEachTerm("<td>")
          .withThisAfterEachTerm("</td>")
          .withPrefix("<table>" + System.getProperty("line.separator"))
          .withSuffix("</table>" + System.getProperty("line.separator"));

  /**
   * Encodes the contents into an HTML Table.
   *
   * @return returns the HTMLTableSpring's contents encoded as a String
   */
  public String encode() {
    return htmlTableFormatter.encode();
  }

  /**
   * Sets the formatter to use for the object.
   *
   * <p>
   * Normally the toString() method is called on the object, when that does not produce the correct results use this
   * method to supply a better method.</p>
   *
   * @param <T> the type of the object to be formatted
   * @param clazz the class of the object to formatted
   * @param formatter the method that takes an object of type T and produces a correctly formatted String
   * @return this SeparatedObjects
   */
  public <T> SeparatedString setFormatFor(Class<T> clazz, Function<T, String> formatter) {
    return htmlTableFormatter.setFormatFor(clazz, formatter);
  }

  /**
   * Returns the String that will be used to represent nulls after encoding.
   *
   * @return the String for nulls
   */
  public String getNullRepresentation() {
    return htmlTableFormatter.getNullRepresentation();
  }

  /**
   * Sets the String that will be used to represent nulls after encoding.
   *
   * @param useInsteadOfNull the String to use during encoding instead of null
   * @return this HTMLTableString
   */
  public HTMLTableString withNullsAs(String useInsteadOfNull) {
    htmlTableFormatter.withNullsAs(useInsteadOfNull);
    return this;
  }

  /**
   * Returns true if there are currently values stored in this HTMLTableString.
   *
   * @return true if there are values
   */
  public boolean isNotEmpty() {
    return htmlTableFormatter.isNotEmpty();
  }

  /**
   * Returns true if there are currently NO values stored in this HTMLTableString.
   *
   * @return true if this HTMLTableString is empty
   */
  public boolean isEmpty() {
    return htmlTableFormatter.isEmpty();
  }

  /**
   * Removes all values provided from the values within this SeparatedString.
   * 
   * @param strings all the Strings to be removed from this HTMLTableString.
   * @return this HTMLTableString
   */
  public HTMLTableString removeAll(String... strings) {
    htmlTableFormatter.removeAll(strings);
    return this;
  }

  /**
   * Removes all values in the collection from the values within this SeparatedString.
   * 
   * @param baddies all the Objects to be removed from this HTMLTableString.
   * @return this HTMLTableString
   */
  public HTMLTableString removeAll(List<Object> baddies) {
    htmlTableFormatter.removeAll(baddies);
    return this;
  }

  /**
   * Adds all values, as a row, to the values within this SeparatedString.
   * 
   * @param strs all the Strings to be added as a row to this HTMLTableString.
   * @return this HTMLTableString
   */
  public HTMLTableString addLine(String... strs) {
    htmlTableFormatter.addLine(strs);
    return this;
  }

  /**
   * Adds all values, as a row, to the values within this SeparatedString.
   * 
   * @param strs all the Strings to be added as a row to this HTMLTableString.
   * @return this HTMLTableString
   */
  public HTMLTableString addLine(Object... strs) {
    htmlTableFormatter.addLine(strs);
    return this;
  }

  /**
   * Adds a blank line to the values within this SeparatedString.
   * 
   * @return this HTMLTableString
   */
  public HTMLTableString addLine() {
    htmlTableFormatter.addLine();
    return this;
  }

  /**
   * Sets whether or not this HTMLTableString will keep (or ignore) null values.
   * 
   * @param addNullsAsNull set to true if null is a valid value
   * @return this HTMLTableString
   */
  public HTMLTableString withNullsRetained(boolean addNullsAsNull) {
    htmlTableFormatter.withNullsRetained(addNullsAsNull);
    return this;
  }

  /**
   * Decode the string provided and return a list of values.
   * 
   * @param input the HTML table to parse
   * @return a list of lists of Strings representing the values of each TR and TD the HTMLTableString found.
   */
  public List<List<String>> parseToLines(String input) {
    return htmlTableFormatter.parseToLines(input);
  }

  /**
   * Returns whether or not this HTMLTableString will keep (or ignore) null values.
   * 
   * @return true if the HTMLTableString considers nulls legitimate values.
   */
  public boolean getRetainNulls() {
    return htmlTableFormatter.getRetainNulls();
  }

}

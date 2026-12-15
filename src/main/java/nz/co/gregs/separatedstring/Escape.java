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

/**
 * A class to encapsulate escape sequences.
 *
 * <p>
 * For instance, changing " to \" so it can be used in a String.</p>
 *
 * <p>
 * A more practical example is Escape.of(",", "/,") which might be used to replaced awkward commas in a CSV that doesn't
 * use quoting.</p>
 *
 * @author Gregory Graham
 */
public class Escape {

  private String escapeSquence = "";
  private Escape.Location location = Location.NONE;
  private String replacement = "";

  private Escape(String esc, String replace, Escape.Location locn) {
    this.escapeSquence = esc;
    this.replacement = replace;
    this.location = locn;
  }

  /**
   * Makes a new Escape that will be applied everywhere within the SeparatedString.
   *
   * @param esc the String to replace
   * @param replacement the String to substitute in instead.
   * @return a new Escape to apply thru-out the SeparatedString
   */
  public static Escape everywhere(String esc, String replacement) {
    Escape escape = new Escape(esc, replacement, Location.ALL);
    return escape;
  }

  /**
   * Makes a new Escape that will be applied outside wraps/quotes within the SeparatedString.
   *
   * @param esc the String to replace
   * @param replacement the String to substitute in instead.
   * @return a new Escape to apply outside the wrapped parts of the SeparatedString
   */
  public static Escape of(String esc, String replacement) {
    Escape escape = new Escape(esc, replacement, Location.OUTSIDEWRAPPING);
    return escape;
  }

  /**
   * Makes a new Escape that will be applied when values are wrapped/quoted within the SeparatedString.
   *
   * @param esc the String to replace
   * @param replacement the String to substitute in instead.
   * @return a new Escape to apply within quoted values of the SeparatedString
   */
  public static Escape insideWrapping(String esc, String replacement) {
    Escape escape = new Escape(esc, replacement, Location.INSIDEWRAPPING);
    return escape;
  }

  private boolean occursIn(String string) {
    if (string == null || string.isEmpty()) {
      return false;
    }
    return string.contains(string);
  }

  /**
   * Checks to find the escape sequence within the string.
   *
   * @param string the String that may need escape sequences replaced.
   * @param isInQuotes indicates whether, or not, the String is within a wrapped value of the SeparatedString.
   * @return true if the escape sequence needs to be replaced in the String.
   */
  public boolean occursIn(String string, Boolean isInQuotes) {
    if (!isRequired(isInQuotes)) {
      return false;
    }
    return occursIn(string);
  }

  private boolean isRequired(Boolean isInQuotes) {
    if (escapeSquence == null || escapeSquence.isEmpty()) {
      return false;
    }
    if (location.equals(Location.ALL)) {
      return true;
    }
    if (location.equals(Location.INSIDEWRAPPING) && isInQuotes) {
      return true;
    }
    // else make sure it outside quotes and applicable to non-quoted terms
    return location.equals(Location.OUTSIDEWRAPPING) && !isInQuotes;
  }

  /**
   * Replaces the escape sequence if necessary and returns the updated String.
   * 
   * <p>
   * Replacement may not occur if it is not necessary.</p>
   *
   * @param str the String to check
   * @param isInQuotes whether not the String is within a wrapped value
   * @return the updated String
   */
  public String replace(String str, boolean isInQuotes) {
    if (occursIn(str, isInQuotes)) {
      return str.replace(escapeSquence, replacement);
    } else {
      return str;
    }
  }

  private static enum Location {
    ALL, INSIDEWRAPPING, OUTSIDEWRAPPING, NONE;
  }

}

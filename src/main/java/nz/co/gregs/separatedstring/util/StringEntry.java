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
package nz.co.gregs.separatedstring.util;

import nz.co.gregs.separatedstring.KeyValue;

/**
 * StringEntry is a simple Key + Value store where both key and value are assumed to be strings.
 *
 * @author gregorygraham
 */
public class StringEntry {

  private static StringEntry END_OF_LINE_MARKER = new StringEntry();
  private static StringEntry START_OF_LINE_MARKER = new StringEntry();

  private boolean hasKey = false;
  private String key = null;
  private Object entry = null;

  private StringEntry() {
  }

  /**
   * Create a new entry with no key and the value supplied.
   *
   * @param value the value to include in this StringEntry
   */
  public StringEntry(Object value) {
    entry = value;
  }

  /**
   * Create a new entry with the key and value supplied.
   *
   * @param key the key associated with this value.
   * @param value the value assigned to the key.
   */
  public StringEntry(String key, Object value) {
    this(value);
    this.key = key;
    hasKey = true;
  }

  /**
   * Create a new entry with no key and the value supplied.
   *
   * @param value the value to include in this StringEntry
   * @return a new StringEntry
   */
  public static StringEntry of(String value) {
    return new StringEntry(value);
  }

  /**
   * Create a new entry with no key and the value supplied.
   *
   * @param value the value to include in this StringEntry
   * @return a new StringEntry
   */
  public static StringEntry of(Object value) {
    return new StringEntry(value);
  }

  /**
   * Create a new entry with no key and the value supplied.
   *
   * @param keyValue the value to include in this StringEntry
   * @return a new StringEntry
   */
  public static StringEntry of(KeyValue keyValue) {
    return new StringEntry(keyValue.getKey(), keyValue.getValue());
  }

  /**
   * Create a new entry with the key and value supplied.
   *
   * @param key the key for this value
   * @param value the value to of this key
   * @return a new StringEntry
   */
  public static StringEntry of(String key, Object value) {
    return new StringEntry(key, value);
  }

  /**
   * Create a new entry with no key and the value supplied.
   *
   * @param value the value to of this key
   * @return a new StringEntry
   */
  public static StringEntry of(StringEntry value) {
    if (value.hasKey()) {
      return new StringEntry(value.getKey(), value.getValue());
    } else {
      return new StringEntry(value.getValue());
    }
  }

  /**
   * Supplies the end-of-line marker
   *
   * @return the end of line marker version of StringEntry
   */
  public static StringEntry getEndOfLineMarker() {
    return END_OF_LINE_MARKER;
  }

  /**
   * Supplies the start-of-line marker
   *
   * @return the start of line marker version of StringEntry
   */
  public static StringEntry getStartOfLineMarker() {
    return START_OF_LINE_MARKER;
  }

  /**
   * Returns true if this StringEntry has a key.
   *
   * @return the hasKey
   */
  public boolean hasKey() {
    return hasKey;
  }

  /**
   * Returns the key of this StringEntry, may be null.
   *
   * @return the key
   */
  public String getKey() {
    return key;
  }

  /**
   * Return the value for this StringEntry.
   *
   * <p>
   * Note that SeparatedString processes Objects as well as Strings so this method returns Object. use
   * getValue().toString() to get the String if necessary.</p>
   *
   * @return the entry value
   */
  public Object getValue() {
    return entry;
  }

  /**
   * Checks to see if the StringEntry is the end-of-line marker.
   * 
   * @param isit the StringEntry to check
   * @return true if the StringEntry represents the end of a line.
   */
  public static boolean isEndOfLineMarker(StringEntry isit) {
    if (isit == null) {
      return false;
    }
    return StringEntry.END_OF_LINE_MARKER.equals(isit);
  }

  /**
   * Checks to see if the StringEntry is the start-of-line marker.
   * 
   * @param isit the StringEntry to check
   * @return true if the StringEntry represents the start of a line.
   */
  public static boolean isStartOfLineMarker(StringEntry isit) {
    if (isit == null) {
      return false;
    }
    return StringEntry.START_OF_LINE_MARKER.equals(isit);
  }

}

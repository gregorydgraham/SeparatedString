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
 * KeyValue is a simple Key/Value store where both key and value for use with SeparateStrings.
 *
 * @author Gregory Graham
 */
public class KeyValue {

  private String key = null;
  private Object value = "";

  private KeyValue(String key, Object value) {
    this.key = key;
    this.value = value;
  }

  /**
   * Create a simple key/value pair.
   *
   * @param key the key for this value
   * @param value the value for this key
   * @return a new key/value pair
   */
  public static KeyValue of(String key, Object value) {
    return new KeyValue(key, value);
  }

  /**
   * Create a simple key/value pair.
   *
   * <p>
   * This method creates a key-less KeyValue that allows un-keyed values to be used with key/value pairs.</p>
   *
   * @param value the value for this key
   * @return a new key/value pair with only a value
   */
  public static KeyValue of(Object value) {
    return new KeyValue(null, value);
  }

  /**
   * Return the key of this key/value.
   *
   * @return the key
   */
  public String getKey() {
    return key;
  }

  /**
   * Returns the value of this key/value.
   *
   * @return the value
   */
  public Object getValue() {
    return value;
  }

}

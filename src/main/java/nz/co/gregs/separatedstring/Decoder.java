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
import java.util.Map;

/**
 * The class used to interpret a string encode with {@link SeparatedString#encode() }
 *
 * @author gregorygraham
 */
public class Decoder {

  private final SeparatedString separatedString;

  /**
   * Create a Decoder from an existing SeparatedString.
   *
   * @param sep an existing SeparatedString.
   */
  protected Decoder(SeparatedString sep) {
    separatedString = sep;
  }

  /**
   * Default creator.
   *
   * <p>
   * Creates a builder with the default options.</p>
   *
   * @return a new Builder
   */
  public Builder builder() {
    return new Builder(SeparatedString.copy(separatedString));
  }

  /**
   * Create a SeparatedString Encoder using the information from this Decoder.
   *
   * <p>
   * Note that the information is copied, not shared: alterations to the Encoder or Decoder will not change the other
   * object.</p>
   *
   * @return a new Encoder.
   */
  public Encoder encoder() {
    return new Encoder(SeparatedString.copy(separatedString));
  }

  /**
   * Using this decoder, separate the supplied string into its constituent parts.
   *
   * @param str an encoded String
   * @return the values encoded in the value
   */
  public List<String> decode(String str) {
    return separatedString.decode(str);
  }

  /**
   * Using this decoder, separate the supplied string into its constituent parts.
   *
   * @param input the encoded String to be decoded
   * @return the values encoded in the value as a List
   */
  public List<String> decodeToList(String input) {
    return separatedString.parseToList(input);
  }

  /**
   * Using this decoder, separate the supplied string into its constituent parts grouped by lines.
   *
   * @param input the encoded String to decode
   * @return the values encoded in the value as a List of lines of values
   */
  public List<List<String>> decodeToLines(String input) {
    return separatedString.parseToLines(input);
  }

  /**
   * Using this decoder, separate the supplied string into its constituent parts.
   *
   * @param input the encoded String to decode
   * @return the values encoded in the value as an Array
   */
  public String[] decodeToArray(String input) {
    return separatedString.parseToArray(input);
  }

  /**
   * Using this decoder, separate the supplied string into its constituent parts.
   *
   * @param input the encoded String to decode
   * @return the values encoded in the value as a Map
   */
  public Map<String, String> decodeToMap(String input) {
    return separatedString.parseToMap(input);
  }

  /**
   * Returns the SeparatedString encapsulated within this object.
   *
   * @return SeparatedString the SeparatedString underlying this Decoder
   */
  protected SeparatedString getSeparatedString() {
    return separatedString;
  }
}

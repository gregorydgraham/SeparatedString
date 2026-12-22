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

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

/**
 * Used to encode lists of Strings and other Objects using the underlying SeparatedString.
 *
 * <p>
 * Important methods include {@link #encode() }, {@link #encode(java.lang.String...) }, and {@link #addAll(java.lang.String...)
 * }</p>
 *
 * <p>
 * please note: while Encoder (and SeparatedString generally) supports line based additions, it is recommend that
 * add(...) and addLine(...) be used separately as there is no robust support for commingled additions.</p>
 *
 * @author Gregory Graham
 */
public class Encoder {

  private final SeparatedString separatedString;

  /**
   * Create an Encoder from an existing SpeparatedString.
   *
   * @param sep an existing SeparatedString to use with this encoder.
   */
  protected Encoder(SeparatedString sep) {
    separatedString = sep;
  }

  /**
   * Create a SeparatedString Builder using the information from this Encoder.
   *
   * <p>
   * Note that the information is copied, not shared: alterations to the Encoder or Builder will not change the other
   * object.</p>
   *
   * @return a new Builder.
   */
  public Builder builder() {
    return new Builder(SeparatedString.copy(separatedString));
  }

  /**
   * Create a SeparatedString Decoder using the information from this Encoder.
   *
   * <p>
   * Note that the information is copied, not shared: alterations to the Encoder or Decoder will not change the other
   * object.</p>
   *
   * @return a new Decoder.
   */
  public Decoder decoder() {
    return new Decoder(SeparatedString.copy(separatedString));
  }

  /**
   * Perform the encoding using the current state of this Encoder.
   *
   * @return an encoded String with the values and format of this Encoder.
   */
  public String encode() {
    return separatedString.encode();
  }

  /**
   * Perform the encoding using the current state of this Encoder or return the parameter if the encoding is empty.
   *
   * @param valueIfEmpty the value to use if there is no encoding.
   * @return an encoded String with the values and format of this Encoder, or the value provided.
   */
  public String encodeOr(String valueIfEmpty) {
    return separatedString.isEmpty() ? valueIfEmpty : separatedString.encode();
  }

  /**
   * Perform the encoding using the current state of this Encoder.
   *
   * @return an encoded String with the values and format of this Encoder.
   */
  @Override
  public String toString() {
    return separatedString.encode();
  }

  /**
   * Return a string describing the contents of this Encoder.
   *
   * @return an encoded String describing the contents of this Encoder
   */
  public String describe() {
    return separatedString.describe();
  }

  /**
   * Perform the encoding using the Strings provided.
   *
   * <p>
   * Only the Strings provided will be encoded, values {@link #add(java.lang.String) added} to the Encoder are
   * ignored.</p>
   *
   * @param strs the Strings to encode.
   * @return an encoded String with the provided values and format of this Encoder.
   */
  public String encode(String... strs) {
    return separatedString.encode(strs);
  }

  /**
   * Perform the encoding using the Objects provided.
   *
   * <p>
   * Only the Objects provided will be encoded, values {@link #add(java.lang.String) added} to the Encoder are
   * ignored.</p>
   *
   * @param strs the Objects to encode.
   * @return an encoded String with the provided values and format of this Encoder.
   */
  public String encode(List<Object> strs) {
    return separatedString.encode(strs);
  }

  /**
   * Adds all items in the collection to this Encoder for future {@link #encode() encoding}.
   *
   * @param index the index of where to insert the collection, 0 based.
   * @param c the collection to be entirely inserted
   * @return this Encoder
   */
  public Encoder addAll(int index, Collection<?> c) {
    separatedString.addAll(index, c);
    return this;
  }

  /**
   * Adds all items in the list to this Encoder for future {@link #encode() encoding}.
   *
   * @param c the collection to be entirely inserted
   * @return this Encoder
   */
  public Encoder addAll(List<Object> c) {
    separatedString.addAll(c);
    return this;
  }

  /**
   * Adds all items in the collection to this Encoder for future {@link #encode() encoding}.
   *
   * @param set the collection to be entirely inserted
   * @return this Encoder
   */
  public Encoder addAll(Collection<?> set) {
    separatedString.addAll(set);
    return this;
  }

  /**
   * Adds the key/value pair to the values to be encoded.
   *
   * @deprecated use {@link #addKeyValue(java.lang.String, java.lang.Object)  } instead
   * @param key the label for the value.
   * @param value the value for the key.
   * @return this encoder
   * @deprecated use {@link #addKeyValue(String, String)} instead
   */
  @Deprecated
  public Encoder add(String key, String value) {
    separatedString.addKeyValue(key, value);
    return this;
  }

  /**
   * Adds the key/value pair to the values to be encoded.
   * 
   * @param key the key for this value
   * @param value the value for this key
   * @return this encoder
   */
  public Encoder addKeyValue(String key, Object value) {
    separatedString.addKeyValue(key, value);
    return this;
  }

  /**
   * Adds the key/value pair to the values to be encoded.
   *
   * @deprecated use {@link #addKeyValue(java.lang.String, java.lang.Object)  } instead
   * @param key the label for the value.
   * @param value the value for the key.
   * @return this encoder
   */
  @Deprecated
  public Encoder add(String key, Object value) {
    separatedString.add(key, value);
    return this;
  }

  /**
   * Adds all items in the Map, as key/value pairs, to this Encoder for future {@link #encode() encoding}.
   *
   * @param map the Map to be entirely inserted
   * @return this Encoder
   */
  public Encoder addAllObjectMap(Map<String, Object> map) {
    separatedString.addAllObjectMap(map);
    return this;
  }

  /**
   * Adds all items in the Map, as key/value pairs, to this Encoder for future {@link #encode() encoding}.
   *
   * @param map the Map to be entirely inserted
   * @return this Encoder
   */
  public Encoder addAll(Map<String, String> map) {
    separatedString.addAll(map);
    return this;
  }

  /**
   * Adds Strings to this Encoder as a line.
   *
   * <p>
   * If you're creating a multi-line CSV file (or similar), this will method will correct terminate and start the
   * lines.</p>
   *
   * <p>
   * It is not recommend to mix addLine(...) and add(...) in the same code even though {@link #startLine() } and 
   * {@link #endLine() } are available.</p>
   *
   * @param strs Strings to add as a line
   * @return this encoder
   */
  public Encoder addLine(String... strs) {
    separatedString.addLine(strs);
    return this;
  }

  /**
   * Adds key value pairs to this Encoder as a line.
   *
   * <p>
   * If you're creating a multi-line CSV file (or similar), this will method will correctly terminate and start the
   * lines.</p>
   *
   * <p>
   * It is not recommend to mix addLine(...) and add(...) in the same code even though {@link #startLine() } and 
   * {@link #endLine() } are available.</p>
   *
   * @param pairs key/value pairs to add as a line
   * @return this encoder
   */
  public Encoder addLine(KeyValue... pairs) {
    separatedString.addLine(pairs);
    return this;
  }

  /**
   * Adds key value pairs to this Encoder.
   *
   * @param pairs key/value pairs to add as a line
   * @return this encoder
   */
  public Encoder addAll(KeyValue... pairs) {
    separatedString.addAll(pairs);
    return this;
  }

  /**
   * Adds a blank line to this Encoder as a line.
   *
   * <p>
   * If you're creating a multi-line CSV file (or similar), this will method will correct terminate and start the
   * lines.</p>
   *
   * <p>
   * It is not recommend to mix addLine(...) and add(...) in the same code even though {@link #startLine() } and 
   * {@link #endLine() } are available.</p>
   *
   * @return this encoder
   */
  public Encoder addLine() {
    separatedString.addLine();
    return this;
  }

  /**
   * Adds all the Strings to this Encoder for future {@link #encode() encoding}.
   *
   * @param strs the Strings to be inserted.
   * @return this Encoder
   */
  public Encoder addAll(String... strs) {
    separatedString.addAll(strs);
    return this;
  }

  /**
   * Adds all the Objects, after formatting with the stringProcessor, to this Encoder for future
   * {@link #encode() encoding}.
   *
   * @param <TYPE> the common Class shared by all the objects
   * @param stringProcessor a formatter function that changes TYPE into String
   * @param objects the objects to be formatted and added
   * @return this Encoder
   */
  public <TYPE> Encoder addAll(Function<TYPE, String> stringProcessor, TYPE... objects) {
    separatedString.addAll(stringProcessor, objects);
    return this;
  }

  /**
   * Adds all the Objects, after formatting with the stringProcessor, to this Encoder for future
   * {@link #encode() encoding}.
   *
   * @param <TYPE> the common Class shared by all the objects
   * @param stringProcessor a formatter function that changes TYPE into String
   * @param objects the objects to be formatted and added
   * @return this Encoder
   */
  public <TYPE> Encoder addAll(Function<TYPE, String> stringProcessor, List<TYPE> objects) {
    separatedString.addAll(stringProcessor, objects);
    return this;
  }

  /**
   * Adds this String to this Encoder for future {@link #encode() encoding}.
   *
   * @param index the index of where to insert the collection, 0 based.
   * @param element the String to be inserted
   * @return this Encoder
   */
  public Encoder add(int index, String element) {
    separatedString.add(index, element);
    return this;
  }

  /**
   * Adds this Object to this Encoder for future {@link #encode() encoding}.
   *
   * @param index the index of where to insert the collection, 0 based.
   * @param element the Object to be inserted
   * @return this Encoder
   */
  public Encoder add(int index, Object element) {
    separatedString.add(index, element);
    return this;
  }

  /**
   * Adds this String to this Encoder for future {@link #encode() encoding}.
   *
   * @param string the String to be inserted
   * @return this Encoder
   */
  public Encoder add(String string) {
    separatedString.add(string);
    return this;
  }

  /**
   * Adds this Object to this Encoder for future {@link #encode() encoding}.
   *
   * @param element the String to be inserted
   * @return this Encoder
   */
  public Encoder add(KeyValue element) {
    separatedString.add(element);
    return this;
  }

  /**
   * Adds this Object to this Encoder for future {@link #encode() encoding}.
   *
   * @param element the String to be inserted
   * @return this Encoder
   */
  public Encoder add(Object element) {
    separatedString.add(element);
    return this;
  }

  /**
   * Inserts the specified elements into the list of known values.
   *
   * <p>
   * <code>containing(Object...)</code> is a synonym for {@link #addAll(java.lang.String...) } that allows any object
   * class to be added. It would be preferable to have an <code>addAll(Object...)</code> but that would mask the {@link #addAll(java.lang.String...)
   * } method and make the API more difficult to understand. Arguably this method is also difficult to understand but
   * I've judged it more important to have obvious access to String addition than the more obtuse options for random
   * objects.</p>
   *
   *
   * @param strings elements to be inserted
   * @return this Encoder 
   */
  public Encoder containing(Object... strings) {
    separatedString.containing(strings);
    return this;
  }

  /**
   * Check whether this Encoder contains values.
   *
   * @return true if there are values in the encoder.
   */
  public boolean isNotEmpty() {
    return separatedString.isNotEmpty();
  }

  /**
   * Check whether this Encoder does NOT contain values.
   *
   * @return true if there are NO values in the encoder.
   */
  public boolean isEmpty() {
    return separatedString.isEmpty();
  }

  /**
   * Clear the Encoder of the values provided.
   *
   * @param c items to remove
   * @return this Encoder.
   */
  public SeparatedString removeAll(String... c) {
    return separatedString.removeAll(c);
  }

  /**
   * Clear the Encoder of the values provided.
   *
   * @param baddies items to remove
   * @return this Encoder.
   */
  public SeparatedString removeAll(List<Object> baddies) {
    return separatedString.removeAll(baddies);
  }

  /**
   * Clear the Encoder of the values provided.
   *
   * @param c items to remove
   * @return this Encoder.
   */
  public SeparatedString removeAll(Map<String, Object> c) {
    return separatedString.removeAll(c);
  }

  /**
   * Removes the value at the index from the values within this SeparatedString.
   *
   * <p>
   * Will do nothing if the index is out of bounds</p>
   *
   * @param index the index of the value to remove
   * @return this SeparatedString
   */
  public SeparatedString remove(int index) {
    return separatedString.remove(index);
  }

  /**
   * Return the SeparatedString wrapped by this Encoder.
   *
   * @return the SeparatedString.
   */
  protected SeparatedString getSeparatedString() {
    return separatedString;
  }

  /**
   * Add an end-of-line sequence to the Encoder.
   *
   * <p>
   * It's probably better to add all your values using an {@link #addLine(java.lang.String...) } instead as keeping
   * track of the additions, end-of-lines, and start-of-lines is what SeparatedString is trying to avoid.</p>
   *
   * @return this Encoder
   */
  public Encoder endLine() {
    separatedString.endLine();
    return this;
  }

  /**
   * Add a start-of-line sequence to the Encoder.
   *
   * <p>
   * It's probably better to add all your values using an {@link #addLine(java.lang.String...) } instead as keeping
   * track of the additions, end-of-lines, and start-of-lines is what SeparatedString is trying to avoid.</p>
   *
   * @return this Encoder
   */
  public Encoder startLine() {
    separatedString.startLine();
    return this;
  }

}

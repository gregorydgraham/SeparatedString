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

import java.time.Instant;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;
import org.junit.Test;

/**
 * Test decoder methods.
 *
 * @author Gregory Graham
 */
public class DecoderTest {

  /**
   * Default constructor.
   */
  public DecoderTest() {
  }

  /**
   * Check that all the default values are set correctly.
   */
  @Test
  public void testDecoder() {
    Builder builder = Builder.go();

    assertThat(builder, notNullValue(Builder.class));

    SeparatedString separatedString = builder.getSeparatedString();

    assertThat(separatedString.getEmptyValue(), is(""));
    assertThat(separatedString.getEscapeChar(), is(""));
    assertThat(separatedString.getKeyValueSeparator(), is(""));
    assertThat(separatedString.getLineEnd(), is(""));
    assertThat(separatedString.getLineStart(), is(""));
    assertThat(separatedString.getNullRepresentation(), is("null"));
    assertThat(separatedString.getPrefix(), is(""));
    assertThat(separatedString.getSeparator(), is(" "));
    assertThat(separatedString.getSuffix(), is(""));
    assertThat(separatedString.getWrapAfter(), is(""));
    assertThat(separatedString.getWrapBefore(), is(""));
    assertThat(separatedString.isClosedLoop(), is(false));
    assertThat(separatedString.isEmpty(), is(true));
    assertThat(separatedString.isNotLoop(), is(true));
    assertThat(separatedString.isOpenLoop(), is(false));
    assertThat(separatedString.isRetainingNulls(), is(false));
    assertThat(separatedString.isTrimBlanks(), is(false));
    assertThat(separatedString.isUniqueValuesOnly(), is(false));

    Decoder decoder = builder.decoder();
    assertThat(decoder, notNullValue(Decoder.class));

    separatedString = decoder.getSeparatedString();

    assertThat(separatedString.getEmptyValue(), is(""));
    assertThat(separatedString.getEscapeChar(), is(""));
    assertThat(separatedString.getKeyValueSeparator(), is(""));
    assertThat(separatedString.getLineEnd(), is(""));
    assertThat(separatedString.getLineStart(), is(""));
    assertThat(separatedString.getNullRepresentation(), is("null"));
    assertThat(separatedString.getPrefix(), is(""));
    assertThat(separatedString.getSeparator(), is(" "));
    assertThat(separatedString.getSuffix(), is(""));
    assertThat(separatedString.getWrapAfter(), is(""));
    assertThat(separatedString.getWrapBefore(), is(""));
    assertThat(separatedString.isClosedLoop(), is(false));
    assertThat(separatedString.isEmpty(), is(true));
    assertThat(separatedString.isNotLoop(), is(true));
    assertThat(separatedString.isOpenLoop(), is(false));
    assertThat(separatedString.isRetainingNulls(), is(false));
    assertThat(separatedString.isTrimBlanks(), is(false));
    assertThat(separatedString.isUniqueValuesOnly(), is(false));
  }

  /**
   * Test that we can switch back and forth between Decoder and Builder.
   */
  @Test
  public void testBuilder() {
    Builder bild = Builder.go();

    Decoder decoder = bild.decoder();
    assertThat(decoder, notNullValue(Decoder.class));

    SeparatedString separatedString = decoder.getSeparatedString();

    assertThat(separatedString.getEmptyValue(), is(""));
    assertThat(separatedString.getEscapeChar(), is(""));
    assertThat(separatedString.getKeyValueSeparator(), is(""));
    assertThat(separatedString.getLineEnd(), is(""));
    assertThat(separatedString.getLineStart(), is(""));
    assertThat(separatedString.getNullRepresentation(), is("null"));
    assertThat(separatedString.getPrefix(), is(""));
    assertThat(separatedString.getSeparator(), is(" "));
    assertThat(separatedString.getSuffix(), is(""));
    assertThat(separatedString.getWrapAfter(), is(""));
    assertThat(separatedString.getWrapBefore(), is(""));
    assertThat(separatedString.isClosedLoop(), is(false));
    assertThat(separatedString.isEmpty(), is(true));
    assertThat(separatedString.isNotLoop(), is(true));
    assertThat(separatedString.isOpenLoop(), is(false));
    assertThat(separatedString.isRetainingNulls(), is(false));
    assertThat(separatedString.isTrimBlanks(), is(false));
    assertThat(separatedString.isUniqueValuesOnly(), is(false));

    Builder builder = decoder.builder();

    separatedString = builder.getSeparatedString();

    assertThat(separatedString.getEmptyValue(), is(""));
    assertThat(separatedString.getEscapeChar(), is(""));
    assertThat(separatedString.getKeyValueSeparator(), is(""));
    assertThat(separatedString.getLineEnd(), is(""));
    assertThat(separatedString.getLineStart(), is(""));
    assertThat(separatedString.getNullRepresentation(), is("null"));
    assertThat(separatedString.getPrefix(), is(""));
    assertThat(separatedString.getSeparator(), is(" "));
    assertThat(separatedString.getSuffix(), is(""));
    assertThat(separatedString.getWrapAfter(), is(""));
    assertThat(separatedString.getWrapBefore(), is(""));
    assertThat(separatedString.isClosedLoop(), is(false));
    assertThat(separatedString.isEmpty(), is(true));
    assertThat(separatedString.isNotLoop(), is(true));
    assertThat(separatedString.isOpenLoop(), is(false));
    assertThat(separatedString.isRetainingNulls(), is(false));
    assertThat(separatedString.isTrimBlanks(), is(false));
    assertThat(separatedString.isUniqueValuesOnly(), is(false));
  }

  /**
   * Test that we can switch back and forth between Encoder.
   */
  @Test
  public void testEncoder() {
    Builder bild = Builder.go();

    Decoder decoder = bild.decoder();
    assertThat(decoder, notNullValue(Decoder.class));

    SeparatedString separatedString = decoder.getSeparatedString();

    assertThat(separatedString.getEmptyValue(), is(""));
    assertThat(separatedString.getEscapeChar(), is(""));
    assertThat(separatedString.getKeyValueSeparator(), is(""));
    assertThat(separatedString.getLineEnd(), is(""));
    assertThat(separatedString.getLineStart(), is(""));
    assertThat(separatedString.getNullRepresentation(), is("null"));
    assertThat(separatedString.getPrefix(), is(""));
    assertThat(separatedString.getSeparator(), is(" "));
    assertThat(separatedString.getSuffix(), is(""));
    assertThat(separatedString.getWrapAfter(), is(""));
    assertThat(separatedString.getWrapBefore(), is(""));
    assertThat(separatedString.isClosedLoop(), is(false));
    assertThat(separatedString.isEmpty(), is(true));
    assertThat(separatedString.isNotLoop(), is(true));
    assertThat(separatedString.isOpenLoop(), is(false));
    assertThat(separatedString.isRetainingNulls(), is(false));
    assertThat(separatedString.isTrimBlanks(), is(false));
    assertThat(separatedString.isUniqueValuesOnly(), is(false));

    Encoder encoder = decoder.encoder();

    separatedString = encoder.getSeparatedString();

    assertThat(separatedString.getEmptyValue(), is(""));
    assertThat(separatedString.getEscapeChar(), is(""));
    assertThat(separatedString.getKeyValueSeparator(), is(""));
    assertThat(separatedString.getLineEnd(), is(""));
    assertThat(separatedString.getLineStart(), is(""));
    assertThat(separatedString.getNullRepresentation(), is("null"));
    assertThat(separatedString.getPrefix(), is(""));
    assertThat(separatedString.getSeparator(), is(" "));
    assertThat(separatedString.getSuffix(), is(""));
    assertThat(separatedString.getWrapAfter(), is(""));
    assertThat(separatedString.getWrapBefore(), is(""));
    assertThat(separatedString.isClosedLoop(), is(false));
    assertThat(separatedString.isEmpty(), is(true));
    assertThat(separatedString.isNotLoop(), is(true));
    assertThat(separatedString.isOpenLoop(), is(false));
    assertThat(separatedString.isRetainingNulls(), is(false));
    assertThat(separatedString.isTrimBlanks(), is(false));
    assertThat(separatedString.isUniqueValuesOnly(), is(false));
  }

  /**
   * Test that we can insert values into arbitrary positions in the output.
   */
  @Test
  public void testAddAllIntList() {
    Encoder encoder = Builder.start().separatedBy(",").withBlanksTrimmed().encoder();
    SeparatedString separatedString = encoder.getSeparatedString();
    assertThat(separatedString.isTrimBlanks(), is(true));
    encoder.addAll(0, List.of("blart", "blort   ", "    blurt  "));
    assertThat(encoder.encode(), is("blart,blort,blurt"));
    encoder.addAll(1, List.of("blert   ", "blirt", "  middle  of list"));
    assertThat(encoder.encode(), is("blart,blert,blirt,middle  of list,blort,blurt"));

    final Decoder decoder = encoder.decoder();

    assertThat(decoder.decode(encoder.encode()), is(List.of("blart", "blert", "blirt", "middle  of list", "blort", "blurt")));
  }

  /**
   * Check that it can decode directly to a list.
   *
   */
  @Test
  public void testDecodeToList() {
    Encoder encoder = Builder.start().separatedBy(",").withBlanksTrimmed().encoder();
    SeparatedString separatedString = encoder.getSeparatedString();
    assertThat(separatedString.isTrimBlanks(), is(true));
    assertThat(encoder.encode("blart", "blort   ", "    blurt  "), is("blart,blort,blurt"));
    assertThat(encoder.encode("blert   ", "blirt", "  end  of list"), is("blert,blirt,end  of list"));

    final Decoder decoder = encoder.decoder();

    assertThat(decoder.decodeToList(encoder.encode("blart", "blort   ", "    blurt  ")), is(List.of("blart", "blort", "blurt")));
    assertThat(decoder.decodeToList(encoder.encode("blert   ", "blirt", "  end  of list")), is(List.of("blert", "blirt", "end  of list")));
  }

  /**
   * Check that it can decode each line separately.
   *
   */
  @Test
  public void testDecodeToLines() {
    final Builder builder = Builder.start().separatedBy(",").withBlanksTrimmed().withLineEndSequence("<\n").withLineStartSequence("!");
    Encoder encoder = builder.encoder();
    SeparatedString separatedString = encoder.getSeparatedString();
    assertThat(separatedString.isTrimBlanks(), is(true));
    String[] firstLine = {"blart", "blort   ", "    blurt  "};
    String[] secondLine = {"blert   ", "blirt", "  end  of list"};
    assertThat(encoder.encode(firstLine), is("blart,blort,blurt"));
    assertThat(encoder.encode(secondLine), is("blert,blirt,end  of list"));

    final Decoder decoder = encoder.decoder();
    // check the simplest case
    assertThat(decoder.decodeToLines(encoder.encode()), is(List.of()));

    encoder.addLine(firstLine[0], firstLine[1], firstLine[2]);
    encoder.addAll(secondLine[0], secondLine[1], secondLine[2]);

    final String encode = encoder.encode();
    List<List<String>> decoded = decoder.decodeToLines(encode);
    assertThat(decoded, is(List.of(List.of("blart", "blort", "blurt"), List.of("blert", "blirt", "end  of list"))));
  }

  /**
   * Check that it can decode directly to an array.
   */
  @Test
  public void testDecodeToArrayString() {
    Encoder encoder = Builder.start().withOnlyUniqueValues().withKeyValueSeparator("=").encoder();
    encoder.add(Map.entry("a", "1"));
    encoder.add(Map.entry("b", "2"));
    SeparatedString separatedString = encoder.getSeparatedString();
    assertThat(separatedString.isUniqueValuesOnly(), is(true));
    assertThat(encoder.encode(), is("a=1 b=2"));

    encoder = Builder.start().withOnlyUniqueValues().withKeyValueSeparator("=").encoder();
    encoder.add(Map.entry("a", "1"));
    encoder.add(Map.entry("b", "2"));
    encoder.add(Map.entry("a", "1"));
    encoder.add(Map.entry("b", "2"));
    separatedString = encoder.getSeparatedString();
    assertThat(separatedString.isUniqueValuesOnly(), is(true));
    assertThat(encoder.encode(), is("a=1 b=2"));

    Decoder decoder = encoder.decoder();
    // check the simplest case
    assertThat(decoder.decodeToArray(""), is(new String[0]));

    final String encoded = encoder.encode();
    final String[] expectedArray = List.of("a=1", "b=2").toArray(String[]::new);
    final String[] actualArray = decoder.decodeToArray(encoded);

    assertThat(actualArray, is(expectedArray));
  }

  /**
   * Check that it can decode directly to an array.
   */
  @Test
  public void testDecodeToMap() {
    var encoder = Builder.start().withKeyValueSeparator("~").encoder();
    var separatedString = encoder.getSeparatedString();
    assertThat(separatedString.getKeyValueSeparator(), is("~"));
    var map = new HashMap<String, Object>();
    map.put("a", 1);
    map.put("b", 2.3);
    map.put("c", Instant.EPOCH);
    map.put("d", ":>");
    map.put("e", "");
    encoder.addAllObjectMap(map);
    final String encode = encoder.encode();
    assertThat(encode, is("a~1 b~2.3 c~1970-01-01T00:00:00Z d~:> e~"));

    Decoder decoder = encoder.decoder();
    // test the simplest case
    assertThat(decoder.decodeToMap("").isEmpty(), is(true));

    var decodeToMap = decoder.decodeToMap(encode);

    assertThat(decodeToMap.size(), is(map.size()));
    for (Map.Entry<String, Object> entry : map.entrySet()) {
      String key = entry.getKey();
      assertThat(decodeToMap.containsKey(key), is(true));
      Object value = entry.getValue();
      assertThat(decodeToMap.get(key), is(value.toString()));
    }

    decoder = Builder.start().withKeyValueSeparator("").decoder();
    // test the simplest case
    assertThat(decoder.decodeToMap("").isEmpty(), is(true));

    decodeToMap = decoder.decodeToMap(encode);

    assertThat(decodeToMap.size(), is(map.size()));
    for (Map.Entry<String, Object> entry : map.entrySet()) {
      System.out.println("ORIGINAL: "+entry.toString());
      String key = entry.getKey();
      Object value = entry.getValue();
      assertThat(decodeToMap.containsKey(key+"~"+value.toString()), is(true));
    }

  }
}

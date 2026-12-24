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

import java.awt.Color;
import java.time.Instant;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;
import org.junit.Test;

/**
 * Test encoder methods.
 *
 * @author Gregory Graham
 */
public class EncoderTest {

  /**
   * Default constructor
   *
   */
  public EncoderTest() {
  }

  /**
   * Check default values.
   */
  @Test
  public void testEncoder() {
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

    Encoder encoder = builder.encoder();
    assertThat(encoder, notNullValue(Encoder.class));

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
   * Test creating a Encoder from an existing SeparatedString.
   */
  @Test
  public void testCreateEncoder() {
    final Encoder encoder = Builder.go().encoder();
    Encoder otherEncoder = new Encoder(encoder.getSeparatedString());
    assertThat(otherEncoder, notNullValue(Encoder.class));
  }

  /**
   * Check that a decoder can be created.
   *
   */
  @Test
  public void testCreateDecoder() {
    Builder builder = Builder.start();
    Encoder encoder = builder.encoder();
    Decoder decoder = encoder.decoder();

    assertThat(decoder, notNullValue(Decoder.class));
  }

  /**
   * Check that a builder can be created.
   *
   */
  @Test
  public void testCreateBuilder() {
    Encoder encoder = Builder.start().encoder();
    Builder otherBuilder = encoder.builder();

    assertThat(otherBuilder, notNullValue(Builder.class));
  }

  /**
   * Test inserting values at an index.
   *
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
  }

  /**
   * Check that trim blanks will remove leading and trailing spaces.
   *
   */
  @Test
  public void testEncodeStringArray() {
    Encoder encoder = Builder.start().separatedBy(",").withBlanksTrimmed().encoder();
    SeparatedString separatedString = encoder.getSeparatedString();
    assertThat(separatedString.isTrimBlanks(), is(true));
    assertThat(encoder.encode("blart", "blort   ", "    blurt  "), is("blart,blort,blurt"));
    assertThat(encoder.encode("blert   ", "blirt", "  end  of list"), is("blert,blirt,end  of list"));
  }

  /**
   * Check that a list can be encoded.
   *
   */
  @Test
  public void testEncodeList() {
    Encoder encoder = Builder.start().separatedBy(",").withBlanksTrimmed().encoder();
    SeparatedString separatedString = encoder.getSeparatedString();
    assertThat(separatedString.isTrimBlanks(), is(true));
    assertThat(encoder.encode(List.of("blart", "blort   ", "    blurt  ")), is("blart,blort,blurt"));
    assertThat(encoder.encode(List.of("blert   ", "blirt", "  end  of list")), is("blert,blirt,end  of list"));
  }

  /**
   * Check that key/value strings can be added individually.
   *
   */
  @Test
  public void testAddStringString() {
    Encoder encoder = Builder.start().withOnlyUniqueValues().withKeyValueSeparator("=").encoder();
    encoder.add("a", "1");
    encoder.add("b", "2");
    SeparatedString separatedString = encoder.getSeparatedString();
    assertThat(separatedString.isUniqueValuesOnly(), is(true));
    assertThat(encoder.encode(), is("a=1 b=2"));

    encoder = Builder.start().withOnlyUniqueValues().withKeyValueSeparator("=").encoder();
    encoder.add("a", "1");
    encoder.add("b", "2");
    encoder.add("a", "1");
    encoder.add("b", "2");
    separatedString = encoder.getSeparatedString();
    assertThat(separatedString.isUniqueValuesOnly(), is(true));
    assertThat(encoder.encode(), is("a=1 b=2"));

  }

  /**
   * Check that key/value strings can be added individually.
   *
   */
  @Test
  public void testAddStringObject() {
    Encoder encoder = Builder.start().withOnlyUniqueValues().withKeyValueSeparator("=").encoder();
    encoder.add("a", 1);
    encoder.add("b", 2);
    SeparatedString separatedString = encoder.getSeparatedString();
    assertThat(separatedString.isUniqueValuesOnly(), is(true));
    assertThat(encoder.encode(), is("a=1 b=2"));

    encoder = Builder.start().withOnlyUniqueValues().withKeyValueSeparator("=").encoder();
    encoder.add("a", 1);
    encoder.add("b", 2);
    encoder.add("a", 1);
    encoder.add("b", 2);
    separatedString = encoder.getSeparatedString();
    assertThat(separatedString.isUniqueValuesOnly(), is(true));
    assertThat(encoder.encode(), is("a=1 b=2"));

  }

  /**
   * Check that encoding can have a default.
   *
   */
  @Test
  public void testEncodeOr() {
    Encoder encoder = Builder.start().withKeyValueSeparator("=").encoder();
    assertThat(encoder.encodeOr("this is empty"), is("this is empty"));
    encoder.addKeyValue("a", "1");
    encoder.addKeyValue("b", "2");
    assertThat(encoder.encodeOr("this is empty"), is("a=1 b=2"));
  }

  /**
   * Check that toString() encodes.
   *
   */
  @Test
  public void testToString() {
    Encoder encoder = Builder.start().withKeyValueSeparator("=").encoder();
    assertThat(encoder.toString(), is(""));
    encoder.addKeyValue("a", "1");
    encoder.addKeyValue("b", "2");
    assertThat(encoder.toString(), is("a=1 b=2"));
  }

  /**
   * Check that encode() encodes.
   *
   */
  @Test
  public void testEncode() {
    Encoder encoder = Builder.start().withKeyValueSeparator("=").encoder();
    assertThat(encoder.encode(), is(""));
    encoder.addKeyValue("a", "1");
    encoder.addKeyValue("b", "2");
    assertThat(encoder.encode(), is("a=1 b=2"));
  }

  /**
   * Check that encode() encodes.
   *
   */
  @Test
  public void testEncodeWithBlanksTrimmed() {
    // check that trimming is NOT normal
    Encoder encoder = Builder.start().encoder();
    assertThat(encoder.encode(), is(""));
    encoder.addAll("a   ", "   1");
    encoder.add("");
    encoder.add("");
    encoder.addAll("   b", "2   ");
    encoder.addAll("  ", " ");
    encoder.addAll("c", "3");
    assertThat(encoder.encode(), is("a       1      b 2         c 3"));

    // check that trimming happens when requested
    encoder = Builder.start().withBlanksTrimmed().encoder();
    assertThat(encoder.encode(), is(""));
    encoder.addAll("a   ", "   1");
    encoder.addAll("   b", "2   ");
    encoder.addAll("c", "3");
    assertThat(encoder.encode(), is("a 1 b 2 c 3"));

    // check that trimming doesn't remove values
    encoder = Builder.start().withBlanksTrimmed().encoder();
    assertThat(encoder.encode(), is(""));
    encoder.addAll("a   ", "   1");
    encoder.add("");
    encoder.add("");
    encoder.addAll("   b", "2   ");
    encoder.addAll("  ", " ");
    encoder.addAll("c", "3");
    assertThat(encoder.encode(), is("a 1   b 2   c 3"));
  }

  /**
   * Check that encode() encodes.
   *
   */
  @Test
  public void testLineSeparatedEncodeWithBlanksTrimmed() {
    Encoder encoder = Builder
            .lineSeparated()
            .withBlanksTrimmed()
            .encoder();
    assertThat(encoder.encode(), is(""));
    encoder.addAll("a ", " 1");
    encoder.add("");
    encoder.add("");
    encoder.addAll("b ", " 2");
    encoder.addAll("  ", " ");
    encoder.addAll("c", "3");
    assertThat(encoder.encode(), is(
            "a" + System.lineSeparator()
            + "1" + System.lineSeparator()
            + "" + System.lineSeparator()
            + "" + System.lineSeparator()
            + "b" + System.lineSeparator()
            + "2" + System.lineSeparator()
            + "" + System.lineSeparator()
            + "" + System.lineSeparator()
            + "c" + System.lineSeparator()
            + "3"));

    encoder = Builder
            .lineSeparated()
            .withBlanksTrimmed()
            .withSkippingBlanks()
            .encoder();
    assertThat(encoder.encode(), is(""));
    encoder.addAll("a ", " 1");
    encoder.add("");
    encoder.add("");
    encoder.addAll("b ", " 2");
    encoder.addAll("  ", " ");
    encoder.addAll("c", "3");
    assertThat(encoder.encode(), is(
            "a" + System.lineSeparator()
            + "1" + System.lineSeparator()
            + "b" + System.lineSeparator()
            + "2" + System.lineSeparator()
            + "c" + System.lineSeparator()
            + "3"));
  }

  /**
   * Check that encode() encodes.
   *
   */
  @Test
  public void testLineSeparatedEncodeWithBlanksSkipped() {
    Encoder encoder = Builder
            .lineSeparated()
            .withBlanksTrimmed()
            .withSkippingBlanks()
            .encoder();
    assertThat(encoder.encode(), is(""));
    assertThat(encoder.getSeparatedString().getSkippingBlanks(), is(Skip.Ignore));
    encoder.addAll("a ", " 1");
    encoder.add("");
    encoder.add("");
    encoder.addAll("b ", " 2");
    encoder.addAll("  ", " ");
    encoder.addAll("c", "3");
    assertThat(encoder.encode(), is(
            "a" + System.lineSeparator()
            + "1" + System.lineSeparator()
            + "b" + System.lineSeparator()
            + "2" + System.lineSeparator()
            + "c" + System.lineSeparator()
            + "3"));
  }

  /**
   * Check that encode() encodes.
   *
   */
  @Test
  public void testEncodeWithKeyValueObjects() {
    Encoder encoder = Builder
            .forSeparator(", ")
            .withKeyValueSeparator("=:=")
            .withPrefix("{")
            .withSuffix("}")
            .withEmptyStringAs("{}")
            //            .setFormatFor(KeyValue.class, (kv)->kv.getKey()+":="+kv.getValue())
            .encoder();

    encoder.add(KeyValue.of("a", "1"));
    encoder.add(KeyValue.of("b", "2"));
    encoder.addKeyValue("c", "3");
    assertThat(encoder.encode(), is("{a=:=1, b=:=2, c=:=3}"));
  }

  /**
   * Check that all of a list can be added.
   *
   */
  @Test
  public void testAddAll() {
    Encoder encoder = Builder.start().separatedBy("~").encoder();
    SeparatedString separatedString = encoder.getSeparatedString();
    assertThat(separatedString.getSeparator(), is("~"));
    encoder.addAll(List.of("blart", "blort   ", "    blurt  "));
    assertThat(encoder.encode(), is("blart~blort   ~    blurt  "));
    encoder.addAll(List.of("blert   ", "blirt", "  end  of list"));
    assertThat(encoder.encode(), is("blart~blort   ~    blurt  ~blert   ~blirt~  end  of list"));
  }

  /**
   * Check that all of a set can be added.
   *
   */
  @Test
  public void testAddAllSet() {
    final String stringSeparator = "~";
    Encoder encoder = Builder.start().separatedBy(stringSeparator).encoder();
    SeparatedString separatedString = encoder.getSeparatedString();
    assertThat(separatedString.getSeparator(), is(stringSeparator));

    final Set<String> set1 = Set.of("blart", "blort   ", "    blurt  ");
    encoder.addAll(set1);

    /* Testing is more complicated than with lists or arrays
       because Set re-orders the elements as it likes and we
       need to keep the ordering from the set to get the 
       correct encoding.
     */
    StringBuilder str = new StringBuilder();
    String separator = "";
    for (String next : set1) {
      str.append(separator).append(next);
      separator = stringSeparator;
    }
    assertThat(encoder.encode(), is(str.toString()));

    final Set<String> set2 = Set.of("blert   ", "blirt", "  end  of list");
    encoder.addAll(set2);
    for (String next : set2) {
      str.append(separator).append(next);
      separator = stringSeparator;
    }
    assertThat(encoder.encode(), is(str.toString()));
  }

  /**
   * Check that all of a set can be added.
   *
   */
  @Test
  public void testAddKeyValue() {
    Encoder encoder = Builder.start().withEscapeChar("~").withKeyValueSeparator(":>").encoder();
    SeparatedString separatedString = encoder.getSeparatedString();
    assertThat(separatedString.getEscapeChar(), is("~"));
    encoder.addKeyValue("a", 1);
    encoder.addKeyValue("b", 2.3);
    encoder.addKeyValue("c", Instant.EPOCH);
    encoder.addKeyValue("d", ":>");
    assertThat(encoder.encode(), is("a:>1 b:>2.3 c:>1970-01-01T00:00:00Z d:>~:>"));
  }

  /**
   * Check that all of a set can be added.
   *
   */
  @Test
  public void testAddKeyValueWithKeyValues() {
    Encoder encoder = Builder.start().withEscapeChar("~").withKeyValueSeparator(":>").encoder();
    SeparatedString separatedString = encoder.getSeparatedString();
    assertThat(separatedString.getEscapeChar(), is("~"));
    encoder.addAll(KeyValue.of("a", 1), KeyValue.of("b", 2.3), KeyValue.of("c", Instant.EPOCH), KeyValue.of("d", ":>"));
    assertThat(encoder.encode(), is("a:>1 b:>2.3 c:>1970-01-01T00:00:00Z d:>~:>"));
  }

  /**
   * Check that a map of key/value pairs can be successfully added and processed when the values are arbitrary objects.
   */
  @Test
  public void testAddAllObjectMapMap() {
    Encoder encoder = Builder.start().withKeyValueSeparator("~").encoder();
    SeparatedString separatedString = encoder.getSeparatedString();
    assertThat(separatedString.getKeyValueSeparator(), is("~"));
    Map<String, Object> map = new HashMap<>();
    map.put("a", 1);
    map.put("b", 2.3);
    map.put("c", Instant.EPOCH);
    map.put("d", ":>");
    encoder.addAllObjectMap(map);
    assertThat(encoder.encode(), is("a~1 b~2.3 c~1970-01-01T00:00:00Z d~:>"));
  }

  /**
   * Check that a map of String key/value pairs can be successfully added and processed.
   */
  @Test
  public void testAddAllMap() {
    Encoder encoder = Builder.start().withKeyValueSeparator("~").encoder();
    SeparatedString separatedString = encoder.getSeparatedString();
    assertThat(separatedString.getKeyValueSeparator(), is("~"));
    Map<String, String> map = new HashMap<>();
    map.put("a", "1");
    map.put("b", "2.3");
    map.put("c", Instant.EPOCH.toString());
    map.put("d", ":>");
    encoder.addAll(map);
    assertThat(encoder.encode(), is("a~1 b~2.3 c~1970-01-01T00:00:00Z d~:>"));
  }

  /**
   * Check that lines can be added to the encoder.
   */
  @Test
  public void testAddLineStringArray() {
    String line = System.getProperty("line.separator");
    Encoder encoder = Builder.start().withKeyValueSeparator("=").encoder();
    encoder
            .addLine("a", "b", "c", "d", "e")
            .addLine("a", "b", "c", "d", "e")
            .addLine("1", "2", "3")
            .addLine(KeyValue.of("A", "a"), KeyValue.of("B", "b"), KeyValue.of("1"));
    assertThat(encoder.encode(), is(
            "a b c d e" + line
            + "a b c d e" + line
            + "1 2 3" + line
            + "A=a B=b 1" + line
    ));
  }

  /**
   * Check that blank lines can be added to the encoder.
   */
  @Test
  public void testAddLine() {
    String line = System.getProperty("line.separator");
    Encoder encoder = Builder.start().encoder();
    encoder
            .addLine("a", "b", "c", "d", "e")
            .addLine("a", "b", "c", "d", "e")
            .addLine()
            .addLine("1", "2", "3");
    assertThat(encoder.encode(), is("a b c d e" + line + "a b c d e" + line + line + "1 2 3" + line));
  }

  /**
   * Check that blank lines can be removed by the encoder.
   */
  @Test
  public void testBlankLinesCanBeSkipped() {
    String line = System.getProperty("line.separator");
    Encoder encoder = Builder.start().encoder();
    encoder
            .addLine("a", "b", "c", "d", "e")
            .addLine("a", "b", "c", "d", "e")
            .addLine()
            .addLine("1", "2", "3");
    assertThat(encoder.encode(), is("a b c d e" + line + "a b c d e" + line + line + "1 2 3" + line));

    encoder = Builder.start().withEmptyLinesSkipped().encoder();
    encoder
            .addLine("a", "b", "c", "d", "e")
            .addLine("a", "b", "c", "d", "e")
            .addLine()
            .addLine("1", "2", "3");
    assertThat(encoder.encode(), is("a b c d e" + line + "a b c d e" + line + "1 2 3" + line));
  }

  /**
   * Check that blank lines can be added to the encoder.
   */
  @Test
  public void testBlankLinesCanBeKept() {
    String line = System.getProperty("line.separator");
    Encoder encoder = Builder.start().encoder();
    encoder
            .addLine("a", "b", "c", "d", "e")
            .addLine("a", "b", "c", "d", "e")
            .addLine()
            .addLine("1", "2", "3");
    assertThat(encoder.encode(), is("a b c d e" + line + "a b c d e" + line + line + "1 2 3" + line));

    encoder = Builder.start().withEmptyLinesKept().encoder();
    encoder
            .addLine("a", "b", "c", "d", "e")
            .addLine("a", "b", "c", "d", "e")
            .addLine()
            .addLine("1", "2", "3");
    assertThat(encoder.encode(), is("a b c d e" + line + "a b c d e" + line + line + "1 2 3" + line));
  }

  /**
   * Check that a formatter and list of objects can be added using the addAll() method.
   */
  @Test
  public void testAddAllFunctionList() {
    DateTimeFormatter DATETIME_FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mmZ").withZone(ZoneOffset.UTC);
    final Function<Instant, String> formatter = d -> DATETIME_FORMAT.format(d);
    Encoder encoder = Builder.start().separatedBy(",").withBlanksTrimmed().encoder();
    SeparatedString separatedString = encoder.getSeparatedString();
    assertThat(separatedString.isTrimBlanks(), is(true));
    List<Instant> instants = List.of(Instant.EPOCH, Instant.EPOCH.plusSeconds(1000000));
    encoder.addAll(formatter, instants);
    assertThat(encoder.encode(), is("1970-01-01 00:00+0000,1970-01-12 13:46+0000"));
  }

  /**
   * Check that a formatter and array of objects can be added using the addAll() method.
   */
  @Test
  public void testAddAllFunctionArray() {
    DateTimeFormatter DATETIME_FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mmZ").withZone(ZoneOffset.UTC);
    final Function<Instant, String> formatter = d -> DATETIME_FORMAT.format(d);
    Encoder encoder = Builder.start().separatedBy(",").withBlanksTrimmed().encoder();
    SeparatedString separatedString = encoder.getSeparatedString();
    assertThat(separatedString.isTrimBlanks(), is(true));
    encoder.addAll(formatter, Instant.EPOCH, Instant.EPOCH.plusSeconds(1000000));
    assertThat(encoder.encode(), is("1970-01-01 00:00+0000,1970-01-12 13:46+0000"));
  }

  /**
   * Check that String values can be added at specific indexes.
   */
  @Test
  public void testAddIntString() {
    Encoder encoder = Builder.start().withNullsAs("~").encoder();
    SeparatedString separatedString = encoder.getSeparatedString();
    assertThat(separatedString.getNullRepresentation(), is("~"));
    encoder.add(0, "blert");
    encoder.add(0, "blart");
    encoder.add(2, "blort");
    encoder.add(2, "blirt");
    encoder.add(4, "blurt");
    encoder.add(5, null);
    assertThat(encoder.encode(), is("blart blert blirt blort blurt ~"));
  }

  /**
   * Check that Object values can be added at specific indexes.
   */
  @Test
  public void testAddIntObject() {
    Builder builder = Builder.start();
    SeparatedString separatedString = builder.getSeparatedString();
    assertThat(separatedString.isNotLoop(), is(true));
    assertThat(separatedString.isOpenLoop(), is(false));
    assertThat(separatedString.isClosedLoop(), is(false));

    builder = Builder.start();
    builder.withClosedLoop();
    builder.withNoLoop();
    separatedString = builder.getSeparatedString();
    assertThat(separatedString.isNotLoop(), is(true));
    assertThat(separatedString.isOpenLoop(), is(false));
    assertThat(separatedString.isClosedLoop(), is(false));

    Encoder encoder = builder.encoder();
    encoder.add(0, 1);
    encoder.add(0, Instant.EPOCH);
    encoder.add(2, Color.RED);
    assertThat(encoder.encode(), is("1970-01-01T00:00:00Z 1 java.awt.Color[r=255,g=0,b=0]"));
    encoder.add(2, Color.RED);
    assertThat(encoder.encode(), is("1970-01-01T00:00:00Z 1 java.awt.Color[r=255,g=0,b=0] java.awt.Color[r=255,g=0,b=0]"));
  }

  /**
   * Check that String values can be added in encounter order.
   */
  @Test
  public void testAddString() {
    Builder builder = Builder.start();
    builder.withOpenLoop();
    SeparatedString separatedString = builder.getSeparatedString();
    assertThat(separatedString.isNotLoop(), is(false));
    assertThat(separatedString.isOpenLoop(), is(true));
    assertThat(separatedString.isClosedLoop(), is(false));

    Encoder encoder = builder.encoder();
    encoder.add("Anna");
    encoder.add("Bob");
    encoder.add("Carmen");
    assertThat(encoder.encode(), is("Anna Bob Carmen"));
    encoder.add("Anna");
    assertThat(encoder.encode(), is("Anna Bob Carmen"));
    encoder.add("Dave");
    assertThat(encoder.encode(), is("Anna Bob Carmen Anna Dave"));
  }

  /**
   * Check that arbitrary type values can be added in encounter order.
   *
   * <p>
   * Also check that a closed loop is closed</p>
   */
  @Test
  public void testAddObject() {
    Builder builder = Builder.go();
    builder.withClosedLoop();
    SeparatedString separatedString = builder.getSeparatedString();
    assertThat(separatedString.isNotLoop(), is(false));
    assertThat(separatedString.isOpenLoop(), is(false));
    assertThat(separatedString.isClosedLoop(), is(true));

    Encoder encoder = builder.encoder();
    encoder.add(Color.RED);
    encoder.add(Color.GREEN);
    encoder.add(Color.BLUE);
    assertThat(encoder.encode(), is("java.awt.Color[r=255,g=0,b=0] java.awt.Color[r=0,g=255,b=0] java.awt.Color[r=0,g=0,b=255] java.awt.Color[r=255,g=0,b=0]"));
    encoder.add(Color.RED);
    assertThat(encoder.encode(), is("java.awt.Color[r=255,g=0,b=0] java.awt.Color[r=0,g=255,b=0] java.awt.Color[r=0,g=0,b=255] java.awt.Color[r=255,g=0,b=0]"));
    encoder.add(Color.BLACK);
    assertThat(encoder.encode(), is("java.awt.Color[r=255,g=0,b=0] java.awt.Color[r=0,g=255,b=0] java.awt.Color[r=0,g=0,b=255] java.awt.Color[r=255,g=0,b=0] java.awt.Color[r=0,g=0,b=0] java.awt.Color[r=255,g=0,b=0]"));
  }

  /**
   * Check that arbitrary type values can be added in encounter order using the containing method.
   *
   * <p>
   * Also check that a wrap before and after is performed.</p>
   */
  @Test
  public void testContainingObjectArray() {
    Builder builder = Builder.start();
    builder.withEachTermPrecededAndFollowedWith("~");
    SeparatedString separatedString = builder.getSeparatedString();
    assertThat(separatedString.getWrapBefore(), is("~"));
    assertThat(separatedString.getWrapAfter(), is("~"));

    Encoder encoder = builder.encoder();
    encoder.containing(Color.RED, Color.GREEN, Color.BLUE);
    assertThat(encoder.encode(), is("~java.awt.Color[r=255,g=0,b=0]~ ~java.awt.Color[r=0,g=255,b=0]~ ~java.awt.Color[r=0,g=0,b=255]~"));
    encoder.containing(Color.RED);
    assertThat(encoder.encode(), is("~java.awt.Color[r=255,g=0,b=0]~ ~java.awt.Color[r=0,g=255,b=0]~ ~java.awt.Color[r=0,g=0,b=255]~ ~java.awt.Color[r=255,g=0,b=0]~"));
    encoder.containing(Color.BLACK);
    assertThat(encoder.encode(), is("~java.awt.Color[r=255,g=0,b=0]~ ~java.awt.Color[r=0,g=255,b=0]~ ~java.awt.Color[r=0,g=0,b=255]~ ~java.awt.Color[r=255,g=0,b=0]~ ~java.awt.Color[r=0,g=0,b=0]~"));
  }

  /**
   * Check that isNotEmpty returns true when there are values in the encoder and vice versa.
   *
   * <p>
   * Also check that wrap before and after can be different values</p>
   */
  @Test
  public void testIsNotEmpty() {
    Builder builder = Builder.start();
    builder.withEachTermWrappedWith("~", "!");
    SeparatedString separatedString = builder.getSeparatedString();
    assertThat(separatedString.getWrapBefore(), is("~"));
    assertThat(separatedString.getWrapAfter(), is("!"));

    Encoder encoder = builder.encoder();
    assertThat(encoder.isNotEmpty(), is(false));
    encoder.containing(Color.RED, Color.GREEN, Color.BLUE);
    assertThat(encoder.isNotEmpty(), is(true));
    assertThat(encoder.encode(), is("~java.awt.Color[r=255,g=0,b=0]! ~java.awt.Color[r=0,g=255,b=0]! ~java.awt.Color[r=0,g=0,b=255]!"));

  }

  /**
   * Check that isEmpty is false when there are values in the encoder and vice versa.
   *
   * <p>
   * Also check that wrap before does not require wrap after.</p>
   */
  @Test
  public void testIsEmpty() {
    Builder builder = Builder.start();
    builder.withThisBeforeEachTerm("~");
    SeparatedString separatedString = builder.getSeparatedString();
    assertThat(separatedString.getWrapBefore(), is("~"));

    Encoder encoder = builder.encoder();
    assertThat(encoder.isEmpty(), is(true));
    encoder.containing(Color.RED, Color.GREEN, Color.BLUE);
    assertThat(encoder.isEmpty(), is(false));
    assertThat(encoder.encode(), is("~java.awt.Color[r=255,g=0,b=0] ~java.awt.Color[r=0,g=255,b=0] ~java.awt.Color[r=0,g=0,b=255]"));

  }

  /**
   * Check that removeAll() clears the encoder when using String values.
   *
   * <p>
   * Also check that wrap after does not wrap before</p>
   */
  @Test
  public void testRemoveAllStringArray() {
    Builder builder = Builder.start();
    builder.withThisAfterEachTerm("~");
    SeparatedString separatedString = builder.getSeparatedString();
    assertThat(separatedString.getWrapAfter(), is("~"));

    Encoder encoder = builder.encoder();
    encoder.containing(Color.RED, Color.GREEN, Color.BLUE);
    assertThat(encoder.encode(), is("java.awt.Color[r=255,g=0,b=0]~ java.awt.Color[r=0,g=255,b=0]~ java.awt.Color[r=0,g=0,b=255]~"));
    encoder.removeAll("java.awt.Color[r=255,g=0,b=0]", "java.awt.Color[r=0,g=255,b=0]", "java.awt.Color[r=0,g=0,b=255]");
    assertThat(encoder.encode(), is(""));
  }

  /**
   * Check that removeAll() can remove a list of values.
   *
   * <p>
   * Also check that the prefix is added in front of the full encoding</p>
   */
  @Test
  public void testRemoveAllList() {
    Builder builder = Builder.start();
    builder.withPrefix("~");
    SeparatedString separatedString = builder.getSeparatedString();
    assertThat(separatedString.getPrefix(), is("~"));

    Encoder encoder = builder.encoder();
    encoder.containing(Color.RED, Color.GREEN, Color.BLUE);
    assertThat(encoder.encode(), is("~java.awt.Color[r=255,g=0,b=0] java.awt.Color[r=0,g=255,b=0] java.awt.Color[r=0,g=0,b=255]"));
    encoder.removeAll(List.of(Color.RED, Color.GREEN, Color.BLUE));
    assertThat(encoder.encode(), is(""));

    encoder.containing(Color.RED, Color.GREEN, Color.BLUE);
    assertThat(encoder.encode(), is("~java.awt.Color[r=255,g=0,b=0] java.awt.Color[r=0,g=255,b=0] java.awt.Color[r=0,g=0,b=255]"));
    encoder.removeAll(List.of("java.awt.Color[r=255,g=0,b=0]", "java.awt.Color[r=0,g=255,b=0]", "java.awt.Color[r=0,g=0,b=255]"));
    assertThat(encoder.encode(), is(""));
  }

  /**
   * Check that removeAll() can remove a map of key/values.
   *
   * <p>
   * Also check that the suffix is the last part of the full encoding, and that the default key/value separator does not
   * add anything.</p>
   */
  @Test
  public void testRemoveAllMap() {
    Builder builder = Builder.start();
    builder.withSuffix("!");
    SeparatedString separatedString = builder.getSeparatedString();
    assertThat(separatedString.getSuffix(), is("!"));

    Encoder encoder = builder.encoder();
    Map<String, Object> map = new HashMap<>();
    map.put("red", Color.RED);
    map.put("green", Color.GREEN);
    map.put("blue", Color.BLUE);
    encoder.addAllObjectMap(map);
    assertThat(encoder.encode(), is("redjava.awt.Color[r=255,g=0,b=0] greenjava.awt.Color[r=0,g=255,b=0] bluejava.awt.Color[r=0,g=0,b=255]!"));
    encoder.removeAll(new HashMap<>(0));
    assertThat(encoder.encode(), is("redjava.awt.Color[r=255,g=0,b=0] greenjava.awt.Color[r=0,g=255,b=0] bluejava.awt.Color[r=0,g=0,b=255]!"));
    map.remove("green");
    encoder.removeAll(map);
    assertThat(encoder.encode(), is("greenjava.awt.Color[r=0,g=255,b=0]!"));
    map.put("green", Color.GREEN);
    encoder.removeAll(map);
    assertThat(encoder.encode(), is(""));
  }

  /**
   * Check that remove(int) can remove from a specific index.
   *
   * <p>
   * Also check that nulls can be retained</p>
   */
  @Test
  public void testRemoveInt() {
    Builder builder = Builder.start();
    builder.withNullsRetained(true);
    SeparatedString separatedString = builder.getSeparatedString();
    assertThat(separatedString.isRetainingNulls(), is(true));

    Encoder encoder = builder.encoder();
    encoder.addAll("red", "green", "blue", null);
    assertThat(encoder.encode(), is("red green blue null"));
    encoder.remove(0);
    assertThat(encoder.encode(), is("green blue null"));
    encoder.remove(1);
    assertThat(encoder.encode(), is("green null"));
    encoder.remove(1);
    assertThat(encoder.encode(), is("green"));
    encoder.remove(1);
    assertThat(encoder.encode(), is("green"));
    encoder.remove(0);
    assertThat(encoder.encode(), is(""));
  }

  /**
   * Check that empty string substitution works.
   */
  @Test
  public void testWithEmptyStringAs() {
    Builder builder = Builder.start();
    SeparatedString separatedString = builder.getSeparatedString();
    assertThat(separatedString.getEmptyValue(), is(""));

    Encoder encoder = builder.encoder().addAll("Before an empty string", "", "after an empty string");
    assertThat(encoder.encode(), is("Before an empty string  after an empty string"));

    builder = Builder.start();
    builder.withEmptyStringAs("~");
    separatedString = builder.getSeparatedString();
    assertThat(separatedString.getEmptyValue(), is("~"));

    encoder = builder.encoder().addAll("Before an empty string", "", "after an empty string");
    assertThat(encoder.encode(), is("Before an empty string ~ after an empty string"));
  }

  /**
   * check that we can add a line end sequence
   */
  @Test
  public void testWithLineEndSequence() {
    Builder builder = Builder.start();
    builder.withLineEndSequence("!~");
    SeparatedString separatedString = builder.getSeparatedString();
    assertThat(separatedString.getLineEnd(), is("!~"));

    Encoder encoder = builder.encoder().addAll("one", "two");
    assertThat(encoder.encode(), is("one two"));
    assertThat(encoder.addLine("three", "four").encode(), is("one twothree four!~"));
  }

  /**
   * check that we can add a line start sequence
   */
  @Test
  public void testWithLineStartSequence() {
    String line = System.getProperty("line.separator");
    Builder builder = Builder.start();
    builder.withLineStartSequence("~!");
    SeparatedString separatedString = builder.getSeparatedString();
    assertThat(separatedString.getLineStart(), is("~!"));

    Encoder encoder = builder.encoder().addAll("one", "two");
    assertThat(encoder.encode(), is("one two"));
    assertThat(encoder.addLine("three", "four").encode(), is("one two~!three four" + line));
  }

  /**
   * check that we can add a line start sequence
   */
  @Test
  public void testStartLine() {
    Builder builder = Builder.start();
    builder.withLineStartSequence("~!");
    SeparatedString separatedString = builder.getSeparatedString();
    assertThat(separatedString.getLineStart(), is("~!"));

    Encoder encoder = builder.encoder().addAll("one", "two");
    assertThat(encoder.encode(), is("one two"));
    assertThat(encoder.startLine().addAll("three", "four").encode(), is("one two~!three four"));
  }

  /**
   * check that CSV format works like expected
   */
  @Test
  public void testCSV() {
    String line = System.getProperty("line.separator");

    Builder csv = Builder.csv();
    SeparatedString separatedString = csv.getSeparatedString();
    assertThat(separatedString.getSeparator(), is(", "));
    assertThat(separatedString.getWrapBefore(), is("\""));
    assertThat(separatedString.getWrapAfter(), is("\""));
    assertThat(separatedString.getEscapeChar(), is("\\"));
    assertThat(separatedString.getKeyValueSeparator(), is("="));

    Encoder encoder = csv.encoder().addLine("one", "two");
    assertThat(encoder.encode(), is("\"one\", \"two\"" + line));
    assertThat(encoder.addLine("three", "four").encode(), is("\"one\", \"two\"" + line + "\"three\", \"four\"" + line));

    encoder = csv.encoder().addAll("one", "two");
    assertThat(encoder.encode(), is("\"one\", \"two\""));
    encoder.endLine();
    assertThat(encoder.encode(), is("\"one\", \"two\"" + line));
    assertThat(encoder.addLine("three", "four").encode(), is("\"one\", \"two\"" + line + "\"three\", \"four\"" + line));
  }

  /**
   * check that Tab Separated Values (TSV) format works like expected
   */
  @Test
  public void testTSV() {
    Builder tsv = Builder.tsv();
    SeparatedString separatedString = tsv.getSeparatedString();

    assertThat(separatedString.getSeparator(), is("\t"));
    assertThat(separatedString.getWrapBefore(), is("\""));
    assertThat(separatedString.getWrapAfter(), is("\""));
    assertThat(separatedString.getEscapeChar(), is("\\"));
    assertThat(separatedString.getKeyValueSeparator(), is("="));
  }

  /**
   * check that HTML Ordered List format works like expected
   */
  @Test
  public void testHtmlOrderedList() {
    String line = System.getProperty("line.separator");
    Builder tsv = Builder.htmlOrderedList();
    SeparatedString separatedString = tsv.getSeparatedString();

    assertThat(separatedString.getSeparator(), is(line));
    assertThat(separatedString.getWrapBefore(), is("<li>"));
    assertThat(separatedString.getWrapAfter(), is("</li>"));
    assertThat(separatedString.getPrefix(), is("<ol>" + line));
    assertThat(separatedString.getSuffix(), is(line + "</ol>" + line));
  }

  /**
   * check that HTML Unordered List format works like expected
   */
  @Test
  public void testHtmlUnorderedList() {
    String line = System.getProperty("line.separator");
    Builder tsv = Builder.htmlUnorderedList();
    SeparatedString separatedString = tsv.getSeparatedString();

    assertThat(separatedString.getSeparator(), is(line));
    assertThat(separatedString.getWrapBefore(), is("<li>"));
    assertThat(separatedString.getWrapAfter(), is("</li>"));
    assertThat(separatedString.getPrefix(), is("<ul>" + line));
    assertThat(separatedString.getSuffix(), is(line + "</ul>" + line));
  }

  /**
   * check that startWith() method works like expected
   */
  @Test
  public void testStartsWith() {
    String line = System.getProperty("line.separator");
    Builder builder = Builder.go().startsWith("~");
    SeparatedString separatedString = builder.getSeparatedString();
    assertThat(separatedString.getPrefix(), is("~"));

    Encoder encoder = builder.encoder().addAll("one", "two");
    assertThat(encoder.encode(), is("~one two"));
    assertThat(encoder.addLine("three", "four").encode(), is("~one twothree four" + line));
  }

  /**
   * check that describe() method works like expected
   */
  @Test
  public void testDescribe() {
    String line = System.getProperty("line.separator");
    Encoder encoder = Builder.htmlUnorderedList().encoder();
    String describe = encoder.describe();
    assertThat(describe, startsWith("DESCRIBE:DESCRIBE_BUILDER:=nz.co.gregs.separatedstring.Builder@"));
    assertThat(describe, containsString("strings:=[], formatters:={}, separator:=" + line + ", prefix:=<ul>" + line + ", suffix:=" + line + "</ul>" + line + ", wrapBefore:=<li>, wrapAfter:=</li>, escapeChar:=, useWhenEmpty:=, keyValueSeparator:=, loop:=NotLoop, trimBlanks:=false, retainNulls:=false, retainNullString:=null, uniqueValuesOnly:=false, lineEnd:=, lineStart:="));
    assertThat(describe, endsWith("!DESCRIBE"));

    encoder = Builder.htmlOrderedList().encoder();
    describe = encoder.describe();
    assertThat(describe, startsWith("DESCRIBE:DESCRIBE_BUILDER:=nz.co.gregs.separatedstring.Builder@"));
    assertThat(describe, containsString("strings:=[], formatters:={}, separator:=" + line + ", prefix:=<ol>" + line + ", suffix:=" + line + "</ol>" + line + ", wrapBefore:=<li>, wrapAfter:=</li>, escapeChar:=, useWhenEmpty:=, keyValueSeparator:=, loop:=NotLoop, trimBlanks:=false, retainNulls:=false, retainNullString:=null, uniqueValuesOnly:=false, lineEnd:=, lineStart:=,"));
    assertThat(describe, endsWith("!DESCRIBE"));

    encoder = Builder.csv().encoder();
    describe = encoder.describe();
    assertThat(describe, startsWith("DESCRIBE:DESCRIBE_BUILDER:=nz.co.gregs.separatedstring.Builder@"));
    assertThat(describe, containsString("strings:=[], formatters:={}, separator:=\\, , prefix:=, suffix:=, wrapBefore:=\", wrapAfter:=\", escapeChar:=\\\\, useWhenEmpty:=, keyValueSeparator:==, loop:=NotLoop, trimBlanks:=false, retainNulls:=false, retainNullString:=null, uniqueValuesOnly:=false, lineEnd:=, lineStart:=,"));
    assertThat(describe, endsWith("!DESCRIBE"));
  }

  /**
   * Test that the forSeparator(String) method works.
   */
  @Test
  public void testForSeparator() {
    String line = System.getProperty("line.separator");
    Builder builder = Builder.forSeparator("~");
    SeparatedString separatedString = builder.getSeparatedString();
    assertThat(separatedString.getSeparator(), is("~"));

    Encoder encoder = builder.encoder().addAll("one", "two");
    assertThat(encoder.encode(), is("one~two"));
    assertThat(encoder.addLine("three", "four").encode(), is("one~twothree~four" + line));

    encoder = builder.encoder().addLine("one", "two");
    assertThat(encoder.encode(), is("one~two" + line));
    assertThat(encoder.addLine("three", "four").encode(), is("one~two" + line + "three~four" + line));

    encoder = builder.encoder().addAll("one", "two");
    assertThat(encoder.encode(), is("one~two"));
    assertThat(encoder.addAll("three", "four").encode(), is("one~two~three~four"));
  }

  /**
   * Test that the bySpaces() separates values with a single space character.
   */
  @Test
  public void testBySpaces() {
    Builder builder = Builder.bySpaces();
    SeparatedString separatedString = builder.getSeparatedString();
    assertThat(separatedString.getSeparator(), is(" "));

    Encoder encoder = builder.encoder().addAll("Yes,", "this", "works.");
    assertThat(encoder.encode(), is("Yes, this works."));
  }

  /**
   * Test that the byCommas() separates values with a single comma character.
   */
  @Test
  public void testByCommas() {
    Builder builder = Builder.byCommas();
    SeparatedString separatedString = builder.getSeparatedString();
    assertThat(separatedString.getSeparator(), is(","));

    Encoder encoder = builder.encoder().addAll("Yes,", "this", "works.");
    assertThat(encoder.encode(), is("Yes,,this,works."));
  }

  /**
   * Test that the byCommaSpace() separates values with a single comma and a single space.
   */
  @Test
  public void testByCommaSpace() {
    Builder builder = Builder.byCommaSpace();
    SeparatedString separatedString = builder.getSeparatedString();
    assertThat(separatedString.getSeparator(), is(", "));

    Encoder encoder = builder.encoder().addAll("Yes,", "this", "works.");
    assertThat(encoder.encode(), is("Yes,, this, works."));
  }

  /**
   * Test that the testByCommasWithQuotedTermsAndBackslashEscape() separates values with a single comma, quotes terms,
   * and also uses a backslash as the escape character.
   */
  @Test
  public void testByCommasWithQuotedTermsAndBackslashEscape() {
    Builder builder = Builder.byCommasWithQuotedTermsAndBackslashEscape()
            .withEscapeChar("~");
    SeparatedString separatedString = builder.getSeparatedString();
    assertThat(separatedString.getSeparator(), is(","));
    assertThat(separatedString.getWrapBefore(), is("\""));
    assertThat(separatedString.getWrapAfter(), is("\""));
    assertThat(separatedString.getEscapeChar(), is("~"));

    Encoder encoder = builder.encoder().addAll("Yes,", "\"this\"", "works.");
    final String encoded = encoder.encode();
    assertThat(encoded, is("\"Yes,\",\"~\"this~\"\",\"works.\""));
    final List<String> decoded = builder.decoder().decode(encoded);
    assertThat(decoded, contains("Yes,", "\"this\"", "works."));
  }

  /**
   * Test that quoting and escape char work properly.
   *
   * <p>
   * This is quite tricky as the natural tendency is to use " but that gets confused with Java's desire to use \s. When
   * looking at it thru the debugger it looks like a mess of double quotes and backslashes</p>
   *
   * <p>
   * So here we use the "t" and "s" as they're very common and will need escaping within the values.</p>
   */
  @Test
  public void testThatQuotingAndEscapingWorks() {
    Builder builder = Builder
            .byCommaSpace()
            .withEachTermWrappedWith("t", "s")
            .withEscapeChar("~");
    SeparatedString separatedString = builder.getSeparatedString();
    assertThat(separatedString.getSeparator(), is(", "));
    assertThat(separatedString.getWrapBefore(), is("t"));
    assertThat(separatedString.getWrapAfter(), is("s"));
    assertThat(separatedString.getEscapeChar(), is("~"));

    Encoder encoder = builder.encoder().addAll("Yes,", "this", "works.");
    final String encoded = encoder.encode();
    assertThat(encoded, is("tYe~s,s, tthi~ss, twork~s.s"));
    final List<String> decoded = builder.decoder().decode(encoded);
    assertThat(decoded, contains("Yes,", "this", "works."));
  }

  /**
   * Test that quoting and escape char work properly when using commplicated quotes.
   *
   * <p>
   * This is quite tricky as the natural tendency is to use " but that gets confused with Java's desire to use \s. When
   * looking at it thru the debugger it looks like a mess of double quotes and backslashes</p>
   *
   * <p>
   * So here we use the "t" and "s" as they're very common and will need escaping within the values.</p>
   */
  @Test
  public void testThatQuotingAndEscapingWorksWithComplicatedValues() {
    Builder builder = Builder
            .byCommaSpace()
            .withEachTermWrappedWith("t\"", "\"s")
            .withEscapeChar("~!");
    SeparatedString separatedString = builder.getSeparatedString();
    assertThat(separatedString.getSeparator(), is(", "));
    assertThat(separatedString.getWrapBefore(), is("t\""));
    assertThat(separatedString.getWrapAfter(), is("\"s"));
    assertThat(separatedString.getEscapeChar(), is("~!"));

    Encoder encoder = builder.encoder().addAll("Yes,", "this", "works.");
    String encoded = encoder.encode();
    assertThat(encoded, is("t\"Yes,\"s, t\"this\"s, t\"works.\"s"));
    List<String> decoded = builder.decoder().decode(encoded);
    assertThat(decoded, contains("Yes,", "this", "works."));

    encoder = builder.encoder().addAll("Ye\"s,", "t\"hi\"s", "work\"s.");
    encoded = encoder.encode();
    assertThat(encoded, is("t\"Ye~!\"s,\"s, t\"t\"hi~!\"s\"s, t\"work~!\"s.\"s"));
    decoded = builder.decoder().decode(encoded);
    assertThat(decoded, contains("Ye\"s,", "t\"hi\"s", "work\"s."));
  }

  /**
   * Test that the testByCommasWithQuotedTermsAndDoubleBackslashEscape() separates values with a single comma, quotes
   * terms, and also uses a double backslash as the escape character.
   */
  @Test
  public void testByCommasWithQuotedTermsAndDoubleBackslashEscape() {
    Builder builder = Builder.byCommasWithQuotedTermsAndDoubleBackslashEscape();
    SeparatedString separatedString = builder.getSeparatedString();
    assertThat(separatedString.getSeparator(), is(","));
    assertThat(separatedString.getWrapBefore(), is("\""));
    assertThat(separatedString.getWrapAfter(), is("\""));
    assertThat(separatedString.getEscapeChar(), is("\\\\"));

    Encoder encoder = builder.encoder().addAll("Yes,", "\"this\"", "works.");
    final String encoded = encoder.encode();
    assertThat(encoded, is("\"Yes,\",\"\\\\\"this\\\\\"\",\"works.\""));
    final List<String> decoded = builder.decoder().decode(encoded);
    assertThat(decoded, contains("Yes,", "\"this\"", "works."));
  }

  /**
   * Test that Builder.byTabs() produces the correct encoding and can be decoded from the same Builder.
   */
  @Test
  public void testByTabs() {
    Builder builder = Builder.byTabs();
    SeparatedString separatedString = builder.getSeparatedString();
    assertThat(separatedString.getSeparator(), is("\t"));
    assertThat(separatedString.getWrapBefore(), is(""));
    assertThat(separatedString.getWrapAfter(), is(""));
    assertThat(separatedString.getEscapeChar(), is(""));

    Encoder encoder = builder.encoder().addAll("Yes,", "this", "works.");
    assertThat(encoder.encode(), is("Yes,\tthis\tworks."));
    assertThat(builder.decoder().decode(encoder.encode()), contains("Yes,", "this", "works."));

  }

  /**
   * Test that Builder.byLines() produces the correct encoding and can be decoded from the same Builder.
   */
  @Test
  public void testByLines() {
    String line = System.getProperty("line.separator");

    Builder builder = Builder.byLines();
    SeparatedString separatedString = builder.getSeparatedString();
    assertThat(separatedString.getSeparator(), is(line));
    assertThat(separatedString.getWrapBefore(), is(""));
    assertThat(separatedString.getWrapAfter(), is(""));
    assertThat(separatedString.getEscapeChar(), is(""));

    Encoder encoder = builder.encoder().addAll("Yes,", "this", "works.");
    assertThat(encoder.encode(), is("Yes," + line + "this" + line + "works."));
    assertThat(builder.decoder().decode(encoder.encode()), contains("Yes,", "this", "works."));
  }

  /**
   * Check that spaceSeparated() produces values separated by spaces and can be decoded easily.
   *
   * <p>
   * also check that spaces can be escaped if necessary.</p>
   */
  @Test
  public void testSpaceSeparated() {
    Builder builder = Builder.spaceSeparated();
    SeparatedString separatedString = builder.getSeparatedString();
    assertThat(separatedString.getSeparator(), is(" "));
    assertThat(separatedString.getWrapBefore(), is(""));
    assertThat(separatedString.getWrapAfter(), is(""));
    assertThat(separatedString.getEscapeChar(), is(""));

    Encoder encoder = builder.encoder().addAll("Yes,", "this", "works.");
    assertThat(encoder.encode(), is("Yes, this works."));
    assertThat(builder.decoder().decode(encoder.encode()), contains("Yes,", "this", "works."));

    builder.withEscapeChar("\\");
    encoder = builder.encoder().addAll("Yes,", "this will", "work.");
    assertThat(encoder.encode(), is("Yes, this\\ will work."));
    assertThat(builder.decoder().decode(encoder.encode()), contains("Yes,", "this will", "work."));
  }

  /**
   * Check that commaSeparated() produces values separated by commas and can be decoded easily.
   *
   * <p>
   * also check that comma escaping works.</p>
   */
  @Test
  public void testCommaSeparated() {
    Builder builder = Builder.commaSeparated();
    SeparatedString separatedString = builder.getSeparatedString();
    assertThat(separatedString.getSeparator(), is(","));
    assertThat(separatedString.getWrapBefore(), is(""));
    assertThat(separatedString.getWrapAfter(), is(""));
    assertThat(separatedString.getEscapeChar(), is(""));

    Encoder encoder = builder.encoder().addAll("Yes,", "this", "works.");
    assertThat(encoder.encode(), is("Yes,,this,works."));
    assertThat(builder.decoder().decode(encoder.encode()), contains("Yes", "", "this", "works."));// oops bad example :D

    builder.withEscapeChar("/");
    encoder = builder.encoder().addAll("Yes,", "this", "works.");
    assertThat(encoder.encode(), is("Yes/,,this,works."));
    assertThat(builder.decoder().decode(encoder.encode()), contains("Yes,", "this", "works."));

  }

  /**
   * Check that tabSeparated has the correct default and supports encoding and decoding simple values.
   */
  @Test
  public void testTabSeparated() {
    Builder builder = Builder.tabSeparated();
    SeparatedString separatedString = builder.getSeparatedString();
    assertThat(separatedString.getSeparator(), is("\t"));
    assertThat(separatedString.getWrapBefore(), is(""));
    assertThat(separatedString.getWrapAfter(), is(""));
    assertThat(separatedString.getEscapeChar(), is(""));

    Encoder encoder = builder.encoder().addAll("Yes,", "this", "works.");
    assertThat(encoder.encode(), is("Yes,\tthis\tworks."));
    assertThat(builder.decoder().decode(encoder.encode()), contains("Yes,", "this", "works."));
  }

  /**
   * Check that lineSeparated() uses the line.separator for the system and encodes and decodes simple values.
   */
  @Test
  public void testLineSeparated() {
    String line = System.getProperty("line.separator");
    Builder builder = Builder.lineSeparated();
    SeparatedString separatedString = builder.getSeparatedString();
    assertThat(separatedString.getSeparator(), is(line));
    assertThat(separatedString.getWrapBefore(), is(""));
    assertThat(separatedString.getWrapAfter(), is(""));
    assertThat(separatedString.getEscapeChar(), is(""));

    Encoder encoder = builder.encoder().addAll("Yes,", "this", "works.");
    assertThat(encoder.encode(), is("Yes," + line + "this" + line + "works."));
    assertThat(builder.decoder().decode(encoder.encode()), contains("Yes,", "this", "works."));
  }

}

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
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.util.function.Function;
import org.hamcrest.MatcherAssert;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;
import org.junit.Test;

/**
 * SeparatedString tests
 *
 * @author gregorygraham
 */
public class SeparatedStringTest {

  /**
   * Default constructor.
   */
  public SeparatedStringTest() {
  }

  /**
   * Test that the default builder has the correct defaults.
   *
   */
  @Test
  public void testBuilder() {
    Builder builder = SeparatedString.builder();

    MatcherAssert.assertThat(builder, notNullValue(Builder.class));

    SeparatedString separatedString = builder.getSeparatedString();

    MatcherAssert.assertThat(separatedString.getEmptyValue(), is(""));
    MatcherAssert.assertThat(separatedString.getEscapeChar(), is(""));
    MatcherAssert.assertThat(separatedString.getKeyValueSeparator(), is(""));
    MatcherAssert.assertThat(separatedString.getLineEnd(), is(""));
    MatcherAssert.assertThat(separatedString.getLineStart(), is(""));
    MatcherAssert.assertThat(separatedString.getNullRepresentation(), is("null"));
    MatcherAssert.assertThat(separatedString.getPrefix(), is(""));
    MatcherAssert.assertThat(separatedString.getSeparator(), is(" "));
    MatcherAssert.assertThat(separatedString.getSuffix(), is(""));
    MatcherAssert.assertThat(separatedString.getWrapAfter(), is(""));
    MatcherAssert.assertThat(separatedString.getWrapBefore(), is(""));
    MatcherAssert.assertThat(separatedString.isClosedLoop(), is(false));
    MatcherAssert.assertThat(separatedString.isEmpty(), is(true));
    MatcherAssert.assertThat(separatedString.isNotLoop(), is(true));
    MatcherAssert.assertThat(separatedString.isOpenLoop(), is(false));
    MatcherAssert.assertThat(separatedString.isRetainingNulls(), is(false));
    MatcherAssert.assertThat(separatedString.isTrimBlanks(), is(false));
    MatcherAssert.assertThat(separatedString.isUniqueValuesOnly(), is(false));
  }

  /**
   * Test that the default builder has the correct defaults.
   *
   */
  @Test
  public void testCopy() {
    Builder builder = SeparatedString.builder();

    MatcherAssert.assertThat(builder, notNullValue(Builder.class));
    final var formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mmZ").withZone(ZoneOffset.UTC);
    final Function<Instant, String> formatterFunction = (input) -> formatter.format(input);
    builder.setFormatFor(Instant.class, formatterFunction);

    SeparatedString separatedString = SeparatedString.copy(builder.getSeparatedString());

    MatcherAssert.assertThat(separatedString.getEmptyValue(), is(""));
    MatcherAssert.assertThat(separatedString.getEscapeChar(), is(""));
    MatcherAssert.assertThat(separatedString.getKeyValueSeparator(), is(""));
    MatcherAssert.assertThat(separatedString.getLineEnd(), is(""));
    MatcherAssert.assertThat(separatedString.getLineStart(), is(""));
    MatcherAssert.assertThat(separatedString.getNullRepresentation(), is("null"));
    MatcherAssert.assertThat(separatedString.getPrefix(), is(""));
    MatcherAssert.assertThat(separatedString.getSeparator(), is(" "));
    MatcherAssert.assertThat(separatedString.getSuffix(), is(""));
    MatcherAssert.assertThat(separatedString.getWrapAfter(), is(""));
    MatcherAssert.assertThat(separatedString.getWrapBefore(), is(""));
    MatcherAssert.assertThat(separatedString.isClosedLoop(), is(false));
    MatcherAssert.assertThat(separatedString.isEmpty(), is(true));
    MatcherAssert.assertThat(separatedString.isNotLoop(), is(true));
    MatcherAssert.assertThat(separatedString.isOpenLoop(), is(false));
    MatcherAssert.assertThat(separatedString.isRetainingNulls(), is(false));
    MatcherAssert.assertThat(separatedString.isTrimBlanks(), is(false));
    MatcherAssert.assertThat(separatedString.isUniqueValuesOnly(), is(false));
    MatcherAssert.assertThat(separatedString.getFormatterFor(Instant.class), is(formatterFunction));
    MatcherAssert.assertThat(separatedString.getFormatterFor(Instant.now()), is(formatterFunction));
  }

  /**
   * Test that an encoder can be made from a builder.
   */
  @Test
  public void testCreateEncoder() {
    Builder builder = SeparatedString.builder();
    Encoder encoder = builder.encoder();

    MatcherAssert.assertThat(encoder, notNullValue(Encoder.class));
  }

  /**
   * Test that an decoder can be made from a builder.
   */
  @Test
  public void testCreateDecoder() {
    Builder builder = SeparatedString.builder();
    Decoder decoder = builder.decoder();

    MatcherAssert.assertThat(decoder, notNullValue(Decoder.class));
  }

  /**
   * Test creating a builder from a SeparatedString
   */
  @Test
  public void testCreateBuilder() {
    Builder builder = SeparatedString.builder();
    Builder otherBuilder = new Builder(builder.getSeparatedString());

    MatcherAssert.assertThat(otherBuilder, notNullValue(Builder.class));
  }

  /**
   * Test that trimBlanks can be set correctly
   */
  @Test
  public void testTrimBlanks() {
    Builder builder = SeparatedString.builder();
    builder.withBlanksTrimmed();
    SeparatedString separatedString = builder.getSeparatedString();
    MatcherAssert.assertThat(separatedString.isTrimBlanks(), is(true));
  }

  /**
   * Test that onlyUniqueValues can be set correctly
   */
  @Test
  public void testWithOnlyUniqueValues() {
    Builder builder = SeparatedString.getBuilder();
    builder.withOnlyUniqueValues();
    SeparatedString separatedString = builder.getSeparatedString();
    MatcherAssert.assertThat(separatedString.isUniqueValuesOnly(), is(true));
  }

  /**
   * Test that separator can be set correctly
   */
  @Test
  public void testSeparator() {
    Builder builder = SeparatedString.builder();
    builder.separatedBy("~");
    SeparatedString separatedString = builder.getSeparatedString();
    MatcherAssert.assertThat(separatedString.getSeparator(), is("~"));
  }

  /**
   * Test that escapeChar can be set correctly
   */
  @Test
  public void testWithEscapeChar() {
    Builder builder = SeparatedString.builder();
    builder.withEscapeChar("~");
    SeparatedString separatedString = builder.getSeparatedString();
    MatcherAssert.assertThat(separatedString.getEscapeChar(), is("~"));
  }

  /**
   * Test that keyValueSeparator can be set correctly
   */
  @Test
  public void testKeyValueSeparator() {
    Builder builder = SeparatedString.builder();
    builder.withKeyValueSeparator("~");
    SeparatedString separatedString = builder.getSeparatedString();
    MatcherAssert.assertThat(separatedString.getKeyValueSeparator(), is("~"));
  }

  /**
   * Test that formatFor can be set correctly
   */
  @Test
  public void testSetFormatFor() {
    DateTimeFormatter DATETIME_FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd HH24:mm:ss").withZone(ZoneOffset.UTC);
    Builder builder = SeparatedString.builder();
    final Function<Instant, String> formatter = d -> DATETIME_FORMAT.format(d);
    builder.setFormatFor(Instant.class, formatter);
    SeparatedString separatedString = builder.getSeparatedString();
    MatcherAssert.assertThat(separatedString.getFormatterFor(Instant.now()), is(formatter));
  }

  /**
   * Test that nullsAs can be set correctly
   */
  @Test
  public void testWithNullAs() {
    Builder builder = SeparatedString.builder();
    builder.withNullsAs("~");
    SeparatedString separatedString = builder.getSeparatedString();
    MatcherAssert.assertThat(separatedString.getNullRepresentation(), is("~"));
  }

  /**
   * Test that noLoop can be set correctly
   */
  @Test
  public void testWithNoLoop() {
    Builder builder = SeparatedString.builder();
    SeparatedString separatedString = builder.getSeparatedString();
    MatcherAssert.assertThat(separatedString.isNotLoop(), is(true));
    MatcherAssert.assertThat(separatedString.isOpenLoop(), is(false));
    MatcherAssert.assertThat(separatedString.isClosedLoop(), is(false));

    builder = SeparatedString.builder();
    builder.withClosedLoop();
    builder.withNoLoop();
    separatedString = builder.getSeparatedString();
    MatcherAssert.assertThat(separatedString.isNotLoop(), is(true));
    MatcherAssert.assertThat(separatedString.isOpenLoop(), is(false));
    MatcherAssert.assertThat(separatedString.isClosedLoop(), is(false));
  }

  /**
   * Test that openLoop can be set correctly
   */
  @Test
  public void testWithOpenLoop() {
    Builder builder = SeparatedString.builder();
    builder.withOpenLoop();
    SeparatedString separatedString = builder.getSeparatedString();
    MatcherAssert.assertThat(separatedString.isNotLoop(), is(false));
    MatcherAssert.assertThat(separatedString.isOpenLoop(), is(true));
    MatcherAssert.assertThat(separatedString.isClosedLoop(), is(false));
  }

  /**
   * Test that closedLoop can be set correctly
   */
  @Test
  public void testWithClosedLoop() {
    Builder builder = SeparatedString.builder();
    builder.withClosedLoop();
    SeparatedString separatedString = builder.getSeparatedString();
    MatcherAssert.assertThat(separatedString.isNotLoop(), is(false));
    MatcherAssert.assertThat(separatedString.isOpenLoop(), is(false));
    MatcherAssert.assertThat(separatedString.isClosedLoop(), is(true));
  }

  /**
   * Test that termWrapping can be set easily.
   */
  @Test
  public void testWithEachTermPrecededAndFollowedWith() {
    Builder builder = SeparatedString.builder();
    builder.withEachTermPrecededAndFollowedWith("~");
    SeparatedString separatedString = builder.getSeparatedString();
    MatcherAssert.assertThat(separatedString.getWrapBefore(), is("~"));
    MatcherAssert.assertThat(separatedString.getWrapAfter(), is("~"));
  }

  /**
   * Test that symmetric wrapping can be identified easily.
   */
  @Test
  public void testHasSymetricWrapping() {
    Builder builder = SeparatedString.builder();
    builder.withEachTermPrecededAndFollowedWith("~");
    SeparatedString separatedString = builder.getSeparatedString();
    MatcherAssert.assertThat(separatedString.getWrapBefore(), is("~"));
    MatcherAssert.assertThat(separatedString.getWrapAfter(), is("~"));
    assertThat(separatedString.hasSymetricWrapping(), is(true));
    
    builder = SeparatedString.builder();
    builder.withEachTermWrappedWith("~", "~");
    separatedString = builder.getSeparatedString();
    MatcherAssert.assertThat(separatedString.getWrapBefore(), is("~"));
    MatcherAssert.assertThat(separatedString.getWrapAfter(), is("~"));
    assertThat(separatedString.hasSymetricWrapping(), is(true));
    
    builder = SeparatedString.builder();
    builder.withEachTermWrappedWith("~", "!~");
    separatedString = builder.getSeparatedString();
    MatcherAssert.assertThat(separatedString.getWrapBefore(), is("~"));
    MatcherAssert.assertThat(separatedString.getWrapAfter(), is("!~"));
    assertThat(separatedString.hasSymetricWrapping(), is(false));
    
    builder = SeparatedString.builder();
    builder.withEachTermWrappedWith(null, null);
    separatedString = builder.getSeparatedString();
    MatcherAssert.assertThat(separatedString.getWrapBefore(), nullValue());
    MatcherAssert.assertThat(separatedString.getWrapAfter(), nullValue());
    assertThat(separatedString.hasSymetricWrapping(), is(true));
    
    builder = SeparatedString.builder();
    builder.withEachTermWrappedWith("~", null);
    separatedString = builder.getSeparatedString();
    MatcherAssert.assertThat(separatedString.getWrapBefore(), is("~"));
    MatcherAssert.assertThat(separatedString.getWrapAfter(), nullValue());
    assertThat(separatedString.hasSymetricWrapping(), is(false));
    
    builder = SeparatedString.builder();
    builder.withEachTermWrappedWith(null, "~");
    separatedString = builder.getSeparatedString();
    MatcherAssert.assertThat(separatedString.getWrapBefore(), nullValue());
    MatcherAssert.assertThat(separatedString.getWrapAfter(), is("~"));
    assertThat(separatedString.hasSymetricWrapping(), is(false));
  }

  /**
   * Test that termWrapping can be set with 2 values.
   */
  @Test
  public void testWithEachTermWrappedWith() {
    Builder builder = SeparatedString.builder();
    builder.withEachTermWrappedWith("~", "!");
    SeparatedString separatedString = builder.getSeparatedString();
    MatcherAssert.assertThat(separatedString.getWrapBefore(), is("~"));
    MatcherAssert.assertThat(separatedString.getWrapAfter(), is("!"));
  }

  /**
   * Test that symmetric wrapping can be identified easily.
   */
  @Test
  public void testHasAsymetricWrapping() {
    Builder builder = SeparatedString.builder();
    final String tilde = "~";
    final String bang = "!";
    builder.withEachTermWrappedWith(tilde, bang);
    SeparatedString separatedString = builder.getSeparatedString();
    MatcherAssert.assertThat(separatedString.getWrapBefore(), is(tilde));
    MatcherAssert.assertThat(separatedString.getWrapAfter(), is(bang));
    assertThat(separatedString.hasAsymetricWrapping(), is(true));

    builder = SeparatedString.builder();
    builder.withEachTermWrappedWith(tilde, tilde);
    separatedString = builder.getSeparatedString();
    MatcherAssert.assertThat(separatedString.getWrapBefore(), is(tilde));
    MatcherAssert.assertThat(separatedString.getWrapAfter(), is(tilde));
    assertThat(separatedString.hasAsymetricWrapping(), is(false));
  }

  /**
   * Test that wrappingBefore can be set easily
   */
  @Test
  public void testWithThisBeforeEachTerm() {
    Builder builder = SeparatedString.builder();
    builder.withThisBeforeEachTerm("~");
    SeparatedString separatedString = builder.getSeparatedString();
    MatcherAssert.assertThat(separatedString.getWrapBefore(), is("~"));
  }

  /**
   * Test that wrappingAfter can be set easily
   */
  @Test
  public void testWithThisAfterEachTerm() {
    Builder builder = SeparatedString.builder();
    builder.withThisAfterEachTerm("~");
    SeparatedString separatedString = builder.getSeparatedString();
    MatcherAssert.assertThat(separatedString.getWrapAfter(), is("~"));
  }

  /**
   * Test that prefix can be set easily
   */
  @Test
  public void testWithPrefix() {
    Builder builder = SeparatedString.builder();
    builder.withPrefix("~");
    SeparatedString separatedString = builder.getSeparatedString();
    MatcherAssert.assertThat(separatedString.getPrefix(), is("~"));
  }

  /**
   * Test that suffix can be set easily
   */
  @Test
  public void testWithSuffix() {
    Builder builder = SeparatedString.builder();
    builder.withSuffix("!");
    SeparatedString separatedString = builder.getSeparatedString();
    MatcherAssert.assertThat(separatedString.getSuffix(), is("!"));
  }

  /**
   * Test that suffix can be set easily
   */
  @Test
  public void testEndsWith() {
    SeparatedString sepStr = SeparatedString.builder().getSeparatedString();
    sepStr.endsWith("!");
    MatcherAssert.assertThat(sepStr.getSuffix(), is("!"));
  }

  /**
   * Test that nullsRetained can be set easily
   */
  @Test
  public void testWithNullsRetained() {
    Builder builder = SeparatedString.builder();
    builder.withNullsRetained(true);
    SeparatedString separatedString = builder.getSeparatedString();
    MatcherAssert.assertThat(separatedString.isRetainingNulls(), is(true));
  }

  /**
   * Test that empty String replacement can be set easily
   */
  @Test
  public void testWithEmptyStringAs() {
    Builder builder = SeparatedString.builder();
    builder.withEmptyStringAs("~");
    SeparatedString separatedString = builder.getSeparatedString();
    MatcherAssert.assertThat(separatedString.getEmptyValue(), is("~"));
  }

  /**
   * Test that lineEnding can be set easily
   */
  @Test
  public void testWithLineEndSequence() {
    Builder builder = SeparatedString.builder();
    builder.withLineEndSequence("~");
    SeparatedString separatedString = builder.getSeparatedString();
    MatcherAssert.assertThat(separatedString.getLineEnd(), is("~"));
  }

  /**
   * Test that lineStart can be set easily
   */
  @Test
  public void testWithLineStartSequence() {
    Builder builder = SeparatedString.builder();
    builder.withLineStartSequence("~");
    SeparatedString separatedString = builder.getSeparatedString();
    MatcherAssert.assertThat(separatedString.getLineStart(), is("~"));
  }

  /**
   * Test that prefix can be set easily using startsWith(String)
   */
  @Test
  public void testStartsWith() {
    Builder builder = SeparatedString.builder().startsWith("~");
    SeparatedString separatedString = builder.getSeparatedString();
    MatcherAssert.assertThat(separatedString.getPrefix(), is("~"));
  }

  /**
   * check that describe() method works like expected
   */
  @Test
  public void testDescribe() {
    String line = System.getProperty("line.separator");
    SeparatedString sepString = Builder.htmlUnorderedList().getSeparatedString();
    String describe = sepString.describe();
    assertThat(describe, startsWith(
            "DESCRIBE:DESCRIBE_BUILDER:=nz.co.gregs.separatedstring.Builder@"));
    assertThat(describe, containsString(
            ", strings:=[], formatters:={}, separator:=" + line
            + ", prefix:=<ul>" + line
            + ", suffix:=" + line
            + "</ul>" + line
            + ", wrapBefore:=<li>, wrapAfter:=</li>, escapeChar:=, useWhenEmpty:=, keyValueSeparator:=, loop:=NotLoop, trimBlanks:=false, retainNulls:=false, retainNullString:=null, uniqueValuesOnly:=false, lineEnd:=, lineStart:=,"));
    assertThat(describe, is(endsWith("!DESCRIBE")));

    sepString = Builder.htmlOrderedList().getSeparatedString();
    describe = sepString.describe();
    assertThat(describe, startsWith("DESCRIBE:DESCRIBE_BUILDER:=nz.co.gregs.separatedstring.Builder@"));
    assertThat(describe, containsString(
            ", strings:=[], formatters:={}, separator:=" + line
            + ", prefix:=<ol>" + line
            + ", suffix:=" + line
            + "</ol>" + line
            + ", wrapBefore:=<li>, wrapAfter:=</li>, escapeChar:=, useWhenEmpty:=, keyValueSeparator:=, loop:=NotLoop, trimBlanks:=false, retainNulls:=false, retainNullString:=null, uniqueValuesOnly:=false, lineEnd:=, lineStart:=,"));
    assertThat(describe, is(endsWith("!DESCRIBE")));

    sepString = Builder.csv().getSeparatedString();
    describe = sepString.describe();
    assertThat(describe, startsWith("DESCRIBE:DESCRIBE_BUILDER:=nz.co.gregs.separatedstring.Builder@"));
    assertThat(describe, containsString(
            "strings:=[], formatters:={}, separator:=\\, , prefix:=, suffix:=, wrapBefore:=\", wrapAfter:=\", escapeChar:=\\\\, useWhenEmpty:=, keyValueSeparator:==, loop:=NotLoop, trimBlanks:=false, retainNulls:=false, retainNullString:=null, uniqueValuesOnly:=false, lineEnd:=, lineStart:=,"));
    assertThat(describe, is(endsWith("!DESCRIBE")));
  }

  /**
   * check that describe(Object) method works like expected
   */
  @Test
  public void testDescribeObject() {
    String line = System.getProperty("line.separator");
    SeparatedString sepString = Builder.htmlUnorderedList().getSeparatedString();
    String describe = SeparatedString.describe(sepString);
    assertThat(describe, startsWith(
            "DESCRIBE:DESCRIBE_BUILDER:=nz.co.gregs.separatedstring.Builder@"));
    assertThat(describe, containsString(
            ", strings:=[], formatters:={}, separator:=" + line
            + ", prefix:=<ul>" + line
            + ", suffix:=" + line
            + "</ul>" + line
            + ", wrapBefore:=<li>, wrapAfter:=</li>, escapeChar:=, useWhenEmpty:=, keyValueSeparator:=, loop:=NotLoop, trimBlanks:=false, retainNulls:=false, retainNullString:=null, uniqueValuesOnly:=false, lineEnd:=, lineStart:=,"));
    assertThat(describe, is(endsWith("!DESCRIBE")));

    sepString = Builder.htmlOrderedList().getSeparatedString();
    describe = SeparatedString.describe(sepString);
    assertThat(describe, startsWith("DESCRIBE:DESCRIBE_BUILDER:=nz.co.gregs.separatedstring.Builder@"));
    assertThat(describe, containsString(
            ", strings:=[], formatters:={}, separator:=" + line
            + ", prefix:=<ol>" + line
            + ", suffix:=" + line
            + "</ol>" + line
            + ", wrapBefore:=<li>, wrapAfter:=</li>, escapeChar:=, useWhenEmpty:=, keyValueSeparator:=, loop:=NotLoop, trimBlanks:=false, retainNulls:=false, retainNullString:=null, uniqueValuesOnly:=false, lineEnd:=, lineStart:=,"));
    assertThat(describe, is(endsWith("!DESCRIBE")));

    sepString = Builder.csv().getSeparatedString();
    describe = SeparatedString.describe(sepString);
    assertThat(describe, startsWith("DESCRIBE:DESCRIBE_BUILDER:=nz.co.gregs.separatedstring.Builder@"));
    assertThat(describe, containsString(
            "strings:=[], formatters:={}, separator:=\\, , prefix:=, suffix:=, wrapBefore:=\", wrapAfter:=\", escapeChar:=\\\\, useWhenEmpty:=, keyValueSeparator:==, loop:=NotLoop, trimBlanks:=false, retainNulls:=false, retainNullString:=null, uniqueValuesOnly:=false, lineEnd:=, lineStart:=,"));
    assertThat(describe, is(endsWith("!DESCRIBE")));

    describe = SeparatedString.describe(line);
    assertThat(describe, startsWith("DESCRIBE:CASE_INSENSITIVE_ORDER:=java.lang.String$CaseInsensitiveComparator"));
    assertThat(describe, containsString(", UNICODE_CASEFOLD_ORDER:=java.lang.String$FoldCaseComparator"));
    assertThat(describe, endsWith("!DESCRIBE"));
  }


  /**
   * Check that key/value strings can be added individually.
   *
   */
  @Test
  public void testAddStringString() {
    SeparatedString separatedString = Builder.start().withOnlyUniqueValues().withKeyValueSeparator("=").getSeparatedString();
    separatedString.add("a", "1");
    separatedString.add("b", "2");
    assertThat(separatedString.isUniqueValuesOnly(), is(true));
    assertThat(separatedString.encode(), is("a=1 b=2"));

    separatedString = Builder.start().withOnlyUniqueValues().withKeyValueSeparator("=").getSeparatedString();
    separatedString.add("a", "1");
    separatedString.add("b", "2");
    separatedString.add("a", "1");
    separatedString.add("b", "2");
    assertThat(separatedString.isUniqueValuesOnly(), is(true));
    assertThat(separatedString.encode(), is("a=1 b=2"));

  }
  
  /**
   * Check that key/value strings can be added individually.
   *
   */
  @Test
  public void testAddWithNullValues() {
    SeparatedString separatedString = Builder.start().withNullsAs("NULL").getSeparatedString();
    separatedString.add((String)null);
    separatedString.add((KeyValue)null);
    separatedString.add((Object)null);
    separatedString.add("1");
    separatedString.add("2");
    assertThat(separatedString.encode(), is("NULL NULL NULL 1 2"));
  }
  
  /**
   * Check that key/value strings can be added individually.
   *
   */
  @Test
  public void testAddStringObject() {
    SeparatedString separatedString = Builder
            .start()
            .withOnlyUniqueValues()
            .withKeyValueSeparator("=")
            .getSeparatedString();
    separatedString.add("a", 1);
    separatedString.add("b", 2);
    assertThat(separatedString.isUniqueValuesOnly(), is(true));
    assertThat(separatedString.encode(), is("a=1 b=2"));

    separatedString = Builder
            .start()
            .withOnlyUniqueValues()
            .withKeyValueSeparator("=")
            .getSeparatedString();
    separatedString.add("a", 1);
    separatedString.add("b", 2);
    separatedString.add("a", 1);
    separatedString.add("b", 2);
    separatedString.add("c", 3);
    assertThat(separatedString.isUniqueValuesOnly(), is(true));
    assertThat(separatedString.encode(), is("a=1 b=2 c=3"));

  }


  /**
   * Check that key/value strings can be added as KeyValues.
   *
   */
  @Test
  public void testAddKeyValue() {
    SeparatedString separatedString = Builder.start().withOnlyUniqueValues().withKeyValueSeparator("=").getSeparatedString();
    separatedString.add(KeyValue.of("a", "1"));
    separatedString.add(KeyValue.of("b", "2"));
    assertThat(separatedString.isUniqueValuesOnly(), is(true));
    assertThat(separatedString.encode(), is("a=1 b=2"));

    separatedString = Builder.start()
            .withOnlyUniqueValues()
            .withKeyValueSeparator("=")
            .withNullsAs("NULL")
            .getSeparatedString();
    separatedString.add(KeyValue.of("a", "1"));
    separatedString.add(KeyValue.of("b", "2"));
    separatedString.add(KeyValue.of("a", "1"));
    separatedString.add(KeyValue.of("b", "2"));
    separatedString.addKeyValue(null, "3");
    assertThat(separatedString.isUniqueValuesOnly(), is(true));
    assertThat(separatedString.encode(), is("a=1 b=2 3"));

  }
}

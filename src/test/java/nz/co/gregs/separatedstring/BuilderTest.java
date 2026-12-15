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
import static org.hamcrest.Matchers.*;
import org.junit.Test;

/**
 * Ensure that the builder sets the right parameters.
 *
 * @author gregorygraham
 */
public class BuilderTest {

  /**
   * default constructor.
   */
  public BuilderTest() {
  }

  /**
   * Test the default values of Builder.
   */
  @Test
  public void testBuilder() {
    Builder builder = Builder.start();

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
   * Check that an Encoder can be created.
   */
  @Test
  public void testCreateEncoder() {
    Builder builder = Builder.start();
    Encoder encoder = builder.encoder();

    MatcherAssert.assertThat(encoder, notNullValue(Encoder.class));
  }

  /**
   * Check that a Decoder can be created.
   *
   */
  @Test
  public void testCreateDecoder() {
    Builder builder = Builder.start();
    Decoder decoder = builder.decoder();

    MatcherAssert.assertThat(decoder, notNullValue(Decoder.class));
  }

  /**
   * Check that a Builder an be created from a SeparatedString
   *
   */
  @Test
  public void testCreateBuilder() {
    Builder builder = Builder.start();
    Builder otherBuilder = new Builder(builder.getSeparatedString());

    MatcherAssert.assertThat(otherBuilder, notNullValue(Builder.class));
  }

  /**
   * Check that the withTrimmedBlanks method works
   */
  @Test
  public void testTrimBlanks() {
    Builder builder = Builder.start();
    builder.withBlanksTrimmed();
    SeparatedString separatedString = builder.getSeparatedString();
    MatcherAssert.assertThat(separatedString.isTrimBlanks(), is(true));
  }

  /**
   * Check that the {@link Builder#withOnlyUniqueValues() } method works
   */
  @Test
  public void testWithOnlyUniqueValues() {
    Builder builder = Builder.start();
    builder.withOnlyUniqueValues();
    SeparatedString separatedString = builder.getSeparatedString();
    MatcherAssert.assertThat(separatedString.isUniqueValuesOnly(), is(true));
  }

  /**
   * Check that the {@link Builder#separatedBy(java.lang.String) } method works
   */
  @Test
  public void testSeparator() {
    Builder builder = Builder.start();
    builder.separatedBy("~");
    SeparatedString separatedString = builder.getSeparatedString();
    MatcherAssert.assertThat(separatedString.getSeparator(), is("~"));
  }

  /**
   * Check that the {@link Builder#withEscapeChar(java.lang.String) } method works
   */
  @Test
  public void testWithEscapeChar() {
    Builder builder = Builder.start();
    builder.withEscapeChar("~");
    SeparatedString separatedString = builder.getSeparatedString();
    MatcherAssert.assertThat(separatedString.getEscapeChar(), is("~"));
  }

  /**
   * Check that the {@link Builder#withKeyValueSeparator(java.lang.String) } method works
   */
  @Test
  public void testKeyValueSeparator() {
    Builder builder = Builder.start();
    builder.withKeyValueSeparator("~");
    SeparatedString separatedString = builder.getSeparatedString();
    MatcherAssert.assertThat(separatedString.getKeyValueSeparator(), is("~"));
  }

  /**
   * Check that the {@link Builder#setFormatFor(java.lang.Class, java.util.function.Function) } method works
   */
  @Test
  public void testSetFormatFor() {
    DateTimeFormatter DATETIME_FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd HH24:mm:ss").withZone(ZoneOffset.UTC);
    Builder builder = Builder.start();
    final Function<Instant, String> formatter = d -> DATETIME_FORMAT.format(d);
    builder.setFormatFor(Instant.class, formatter);
    SeparatedString separatedString = builder.getSeparatedString();
    MatcherAssert.assertThat(separatedString.getFormatterFor(Instant.now()), is(formatter));
  }

  /**
   * Check that the {@link Builder#withNullsAs(java.lang.String) } method works
   */
  @Test
  public void testWithNullAs() {
    Builder builder = Builder.start();
    builder.withNullsAs("~");
    SeparatedString separatedString = builder.getSeparatedString();
    MatcherAssert.assertThat(separatedString.getNullRepresentation(), is("~"));
  }

  /**
   * Check that the {@link Builder#withNoLoop() } method works
   */
  @Test
  public void testWithNoLoop() {
    Builder builder = Builder.start();
    SeparatedString separatedString = builder.getSeparatedString();
    MatcherAssert.assertThat(separatedString.isNotLoop(), is(true));
    MatcherAssert.assertThat(separatedString.isOpenLoop(), is(false));
    MatcherAssert.assertThat(separatedString.isClosedLoop(), is(false));

    builder = Builder.start();
    builder.withClosedLoop();
    builder.withNoLoop();
    separatedString = builder.getSeparatedString();
    MatcherAssert.assertThat(separatedString.isNotLoop(), is(true));
    MatcherAssert.assertThat(separatedString.isOpenLoop(), is(false));
    MatcherAssert.assertThat(separatedString.isClosedLoop(), is(false));
  }

  /**
   * Check that the {@link Builder#withOpenLoop() } method works
   */
  @Test
  public void testWithOpenLoop() {
    Builder builder = Builder.start();
    builder.withOpenLoop();
    SeparatedString separatedString = builder.getSeparatedString();
    MatcherAssert.assertThat(separatedString.isNotLoop(), is(false));
    MatcherAssert.assertThat(separatedString.isOpenLoop(), is(true));
    MatcherAssert.assertThat(separatedString.isClosedLoop(), is(false));
  }

  /**
   * Check that the {@link Builder#withClosedLoop() } method works
   */
  @Test
  public void testWithClosedLoop() {
    Builder builder = Builder.go();
    builder.withClosedLoop();
    SeparatedString separatedString = builder.getSeparatedString();
    MatcherAssert.assertThat(separatedString.isNotLoop(), is(false));
    MatcherAssert.assertThat(separatedString.isOpenLoop(), is(false));
    MatcherAssert.assertThat(separatedString.isClosedLoop(), is(true));
  }

  /**
   * Check that the {@link Builder#withEachTermPrecededAndFollowedWith(java.lang.String) } method works
   */
  @Test
  public void testWithEachTermPrecededAndFollowedWith() {
    Builder builder = Builder.start();
    builder.withEachTermPrecededAndFollowedWith("~");
    SeparatedString separatedString = builder.getSeparatedString();
    MatcherAssert.assertThat(separatedString.getWrapBefore(), is("~"));
    MatcherAssert.assertThat(separatedString.getWrapAfter(), is("~"));
  }

  /**
   * Check that the {@link Builder#withEachTermWrappedWith(java.lang.String, java.lang.String) } method works
   */
  @Test
  public void testWithEachTermWrappedWith() {
    Builder builder = Builder.start();
    builder.withEachTermWrappedWith("~", "!");
    SeparatedString separatedString = builder.getSeparatedString();
    MatcherAssert.assertThat(separatedString.getWrapBefore(), is("~"));
    MatcherAssert.assertThat(separatedString.getWrapAfter(), is("!"));
  }

  /**
   * Check that the {@link Builder#withThisBeforeEachTerm(java.lang.String) } method works
   */
  @Test
  public void testWithThisBeforeEachTerm() {
    Builder builder = Builder.start();
    builder.withThisBeforeEachTerm("~");
    SeparatedString separatedString = builder.getSeparatedString();
    MatcherAssert.assertThat(separatedString.getWrapBefore(), is("~"));
  }

  /**
   * Check that the {@link Builder#withThisAfterEachTerm(java.lang.String) } method works
   */
  @Test
  public void testWithThisAfterEachTerm() {
    Builder builder = Builder.start();
    builder.withThisAfterEachTerm("~");
    SeparatedString separatedString = builder.getSeparatedString();
    MatcherAssert.assertThat(separatedString.getWrapAfter(), is("~"));
  }

  /**
   * Check that the {@link Builder#withPrefix(java.lang.String) } method works
   */
  @Test
  public void testWithPrefix() {
    Builder builder = Builder.start();
    builder.withPrefix("~");
    SeparatedString separatedString = builder.getSeparatedString();
    MatcherAssert.assertThat(separatedString.getPrefix(), is("~"));
  }

  /**
   * Check that the {@link Builder#withSuffix(java.lang.String) } method works
   */
  @Test
  public void testWithSuffix() {
    Builder builder = Builder.start();
    builder.withSuffix("!");
    SeparatedString separatedString = builder.getSeparatedString();
    MatcherAssert.assertThat(separatedString.getSuffix(), is("!"));
  }

  /**
   * Check that the {@link Builder#withSuffix(java.lang.String) } method works
   */
  @Test
  public void testEndsWith() {
    Builder builder = Builder.start();
    builder.endsWith("!");
    SeparatedString separatedString = builder.getSeparatedString();
    MatcherAssert.assertThat(separatedString.getSuffix(), is("!"));
  }

  /**
   * Check that the {@link Builder#withNullsRetained(boolean) } method works
   */
  @Test
  public void testWithNullsRetained() {
    Builder builder = Builder.start();
    builder.withNullsRetained(true);
    SeparatedString separatedString = builder.getSeparatedString();
    MatcherAssert.assertThat(separatedString.isRetainingNulls(), is(true));
  }

  /**
   * Check that the {@link Builder#withEmptyStringAs(java.lang.String) } method works
   */
  @Test
  public void testWithEmptyStringAs() {
    Builder builder = Builder.start();
    builder.withEmptyStringAs("~");
    SeparatedString separatedString = builder.getSeparatedString();
    MatcherAssert.assertThat(separatedString.getEmptyValue(), is("~"));
  }

  /**
   * Check that the {@link Builder#withLineEndSequence(java.lang.String) } method works
   */
  @Test
  public void testWithLineEndSequence() {
    Builder builder = Builder.start();
    builder.withLineEndSequence("~");
    SeparatedString separatedString = builder.getSeparatedString();
    MatcherAssert.assertThat(separatedString.getLineEnd(), is("~"));
  }

  /**
   * Check that the {@link Builder#withLineStartSequence(java.lang.String) } method works
   */
  @Test
  public void testWithLineStartSequence() {
    Builder builder = Builder.start();
    builder.withLineStartSequence("~");
    SeparatedString separatedString = builder.getSeparatedString();
    MatcherAssert.assertThat(separatedString.getLineStart(), is("~"));
  }

  /**
   * Check that the {@link Builder#csv() } format is correct
   */
  @Test
  public void testCSV() {
    Builder csv = Builder.csv();
    SeparatedString separatedString = csv.getSeparatedString();
    MatcherAssert.assertThat(separatedString.getSeparator(), is(", "));
    MatcherAssert.assertThat(separatedString.getWrapBefore(), is("\""));
    MatcherAssert.assertThat(separatedString.getWrapAfter(), is("\""));
    MatcherAssert.assertThat(separatedString.getEscapeChar(), is("\\"));
    MatcherAssert.assertThat(separatedString.getKeyValueSeparator(), is("="));
  }

  /**
   * Check that the {@link Builder#tsv() } format is correct.
   */
  @Test
  public void testTSV() {
    Builder tsv = Builder.tsv();
    SeparatedString separatedString = tsv.getSeparatedString();

    MatcherAssert.assertThat(separatedString.getSeparator(), is("\t"));
    MatcherAssert.assertThat(separatedString.getWrapBefore(), is("\""));
    MatcherAssert.assertThat(separatedString.getWrapAfter(), is("\""));
    MatcherAssert.assertThat(separatedString.getEscapeChar(), is("\\"));
    MatcherAssert.assertThat(separatedString.getKeyValueSeparator(), is("="));
  }

  /**
   * Check that the {@link Builder#htmlOrderedList() } format is correct.
   */
  @Test
  public void testHtmlOrderedList() {
    Builder tsv = Builder.htmlOrderedList();
    SeparatedString separatedString = tsv.getSeparatedString();

    MatcherAssert.assertThat(separatedString.getSeparator(), is("\n"));
    MatcherAssert.assertThat(separatedString.getWrapBefore(), is("<li>"));
    MatcherAssert.assertThat(separatedString.getWrapAfter(), is("</li>"));
    MatcherAssert.assertThat(separatedString.getPrefix(), is("<ol>\n"));
    MatcherAssert.assertThat(separatedString.getSuffix(), is("\n</ol>\n"));
  }

  /**
   * Check that the {@link Builder#htmlUnorderedList() } format is correct.
   */
  @Test
  public void testHtmlUnorderedList() {
    Builder tsv = Builder.htmlUnorderedList();
    SeparatedString separatedString = tsv.getSeparatedString();

    MatcherAssert.assertThat(separatedString.getSeparator(), is("\n"));
    MatcherAssert.assertThat(separatedString.getWrapBefore(), is("<li>"));
    MatcherAssert.assertThat(separatedString.getWrapAfter(), is("</li>"));
    MatcherAssert.assertThat(separatedString.getPrefix(), is("<ul>\n"));
    MatcherAssert.assertThat(separatedString.getSuffix(), is("\n</ul>\n"));
  }

  /**
   * Check that the {@link Builder#startsWith(java.lang.String) } method works.
   */
  @Test
  public void testStartsWith() {
    Builder builder = Builder.go().startsWith("~");
    SeparatedString separatedString = builder.getSeparatedString();
    MatcherAssert.assertThat(separatedString.getPrefix(), is("~"));
  }

  /**
   * Check that the {@link Builder#forSeparator(java.lang.String) } method works.
   */
  @Test
  public void testForSeparator() {
    Builder builder = Builder.forSeparator("~");
    SeparatedString separatedString = builder.getSeparatedString();
    MatcherAssert.assertThat(separatedString.getSeparator(), is("~"));
  }

  /**
   * Check that the {@link Builder#bySpaces() } method works.
   */
  @Test
  public void testBySpaces() {
    Builder builder = Builder.bySpaces();
    SeparatedString separatedString = builder.getSeparatedString();
    MatcherAssert.assertThat(separatedString.getSeparator(), is(" "));
  }

  /**
   * Check that the {@link Builder#byCommas() } method works
   */
  @Test
  public void testByCommas() {
    Builder builder = Builder.byCommas();
    SeparatedString separatedString = builder.getSeparatedString();
    MatcherAssert.assertThat(separatedString.getSeparator(), is(","));
  }

  /**
   * Check that the {@link Builder#byCommaSpace() } method works.
   */
  @Test
  public void testByCommaSpace() {
    Builder builder = Builder.byCommaSpace();
    SeparatedString separatedString = builder.getSeparatedString();
    MatcherAssert.assertThat(separatedString.getSeparator(), is(", "));
  }

  /**
   * Check that the {@link Builder#byCommasWithQuotedTermsAndBackslashEscape() } method works.
   */
  @Test
  public void testByCommasWithQuotedTermsAndBackslashEscape() {
    Builder builder = Builder.byCommasWithQuotedTermsAndBackslashEscape();
    SeparatedString separatedString = builder.getSeparatedString();
    MatcherAssert.assertThat(separatedString.getSeparator(), is(","));
    MatcherAssert.assertThat(separatedString.getWrapBefore(), is("\""));
    MatcherAssert.assertThat(separatedString.getWrapAfter(), is("\""));
    MatcherAssert.assertThat(separatedString.getEscapeChar(), is("\\"));
  }

  /**
   * Check that the {@link Builder#byCommasWithQuotedTermsAndDoubleBackslashEscape() } method works.
   */
  @Test
  public void testByCommasWithQuotedTermsAndDoubleBackslashEscape() {
    Builder builder = Builder.byCommasWithQuotedTermsAndDoubleBackslashEscape();
    SeparatedString separatedString = builder.getSeparatedString();
    MatcherAssert.assertThat(separatedString.getSeparator(), is(","));
    MatcherAssert.assertThat(separatedString.getWrapBefore(), is("\""));
    MatcherAssert.assertThat(separatedString.getWrapAfter(), is("\""));
    MatcherAssert.assertThat(separatedString.getEscapeChar(), is("\\\\"));
  }

  /**
   * Check that the {@link Builder#byTabs() } format works.
   */
  @Test
  public void testByTabs() {
    Builder builder = Builder.byTabs();
    SeparatedString separatedString = builder.getSeparatedString();
    MatcherAssert.assertThat(separatedString.getSeparator(), is("\t"));
    MatcherAssert.assertThat(separatedString.getWrapBefore(), is(""));
    MatcherAssert.assertThat(separatedString.getWrapAfter(), is(""));
    MatcherAssert.assertThat(separatedString.getEscapeChar(), is(""));
  }

  /**
   * Check that the {@link Builder#byLines() } format is correct.
   */
  @Test
  public void testByLines() {
    Builder builder = Builder.byLines();
    SeparatedString separatedString = builder.getSeparatedString();
    MatcherAssert.assertThat(separatedString.getSeparator(), is("\n"));
    MatcherAssert.assertThat(separatedString.getWrapBefore(), is(""));
    MatcherAssert.assertThat(separatedString.getWrapAfter(), is(""));
    MatcherAssert.assertThat(separatedString.getEscapeChar(), is(""));
  }

  /**
   * Check that the {@link Builder#spaceSeparated() } format is correct.
   */
  @Test
  public void testSpaceSeparated() {
    Builder builder = Builder.spaceSeparated();
    SeparatedString separatedString = builder.getSeparatedString();
    MatcherAssert.assertThat(separatedString.getSeparator(), is(" "));
    MatcherAssert.assertThat(separatedString.getWrapBefore(), is(""));
    MatcherAssert.assertThat(separatedString.getWrapAfter(), is(""));
    MatcherAssert.assertThat(separatedString.getEscapeChar(), is(""));
  }

  /**
   * Check that the {@link Builder#commaSeparated() } format is correct.
   */
  @Test
  public void testCommaSeparated() {
    Builder builder = Builder.commaSeparated();
    SeparatedString separatedString = builder.getSeparatedString();
    MatcherAssert.assertThat(separatedString.getSeparator(), is(","));
    MatcherAssert.assertThat(separatedString.getWrapBefore(), is(""));
    MatcherAssert.assertThat(separatedString.getWrapAfter(), is(""));
    MatcherAssert.assertThat(separatedString.getEscapeChar(), is(""));
  }

  /**
   * Check that the {@link Builder#tabSeparated() } format is correct.
   */
  @Test
  public void testTabSeparated() {
    Builder builder = Builder.tabSeparated();
    SeparatedString separatedString = builder.getSeparatedString();
    MatcherAssert.assertThat(separatedString.getSeparator(), is("\t"));
    MatcherAssert.assertThat(separatedString.getWrapBefore(), is(""));
    MatcherAssert.assertThat(separatedString.getWrapAfter(), is(""));
    MatcherAssert.assertThat(separatedString.getEscapeChar(), is(""));
  }

  /**
   * Check that the {@link Builder#lineSeparated() } format is correct.
   */
  @Test
  public void testLineSeparated() {
    Builder builder = Builder.lineSeparated();
    SeparatedString separatedString = builder.getSeparatedString();
    MatcherAssert.assertThat(separatedString.getSeparator(), is("\n"));
    MatcherAssert.assertThat(separatedString.getWrapBefore(), is(""));
    MatcherAssert.assertThat(separatedString.getWrapAfter(), is(""));
    MatcherAssert.assertThat(separatedString.getEscapeChar(), is(""));
  }

}

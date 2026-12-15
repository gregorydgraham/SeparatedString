/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package nz.co.gregs.separatedstring;

/**
 *
 * @author greg
 */
public class Escape {

  private String escapeSquence = "";
  private boolean requiredInQuotes = false;
  private String replacement = "";

  private Escape(String esc, String replace) {
    this.escapeSquence = esc;
    this.replacement = replace;
  }

  public static Escape of(String esc, String replacement) {
    Escape escape = new Escape(esc, replacement);
    escape.requiredInQuotes = false;
    return escape;
  }

  public static Escape insideWrapping(String esc, String replacement) {
    Escape escape = new Escape(esc, replacement);
    escape.requiredInQuotes = true;
    return escape;
  }

  private boolean occursIn(String string) {
    if (string == null || string.isEmpty()) {
      return false;
    }
    return string.contains(string);
  }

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
    if (requiredInQuotes && isInQuotes) {
      return true;
    }
    // else make sure it outside quotes and applicable to non-quoted terms
    return !requiredInQuotes && !isInQuotes;
  }

  public String replace(String str) {
    if (occursIn(str)) {
      return str.replace(escapeSquence, replacement);
    } else {
      return str;
    }
  }

  public String replace(String str, boolean isInQuotes) {
    if (occursIn(str, isInQuotes)) {
      return str.replace(escapeSquence, replacement);
    } else {
      return str;
    }
  }

  public String getReplacement() {
    return replacement;
  }

}

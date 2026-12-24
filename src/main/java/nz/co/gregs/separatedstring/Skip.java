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
 * Enum to replace boolean as it's a cursed type and doesn't communicate the meaning of true/false.
 *
 * <p>
 * The basic idea is that an irrelevant element can be tagged as{@link #Ignore} and ignored or removed in later
 * processing. This kind of assumes that the default should be {@link #Keep} but there is also {@link #Ask} and
 * {@link #Undecided} available.
 * </p>
 *
 * @author greg
 */
public enum Skip {
  /**
   * a skip action is indicated.
   */
  Ignore,
  /**
   * Use to indicate that the value should be kept.
   */
  Keep,
  /**
   * An option to ask the end user.
   */
  Ask,
  /**
   * Indicates that the system can not work out whether to keep or skip.
   */
  Undecided;

  /**
   * Quick and easy way to check if a skip is indicated.
   *
   * @return true if the Skip indicates that a skip should happen
   */
  public boolean isIgnore() {
    return this.equals(Ignore);
  }

  /**
   * Quick and easy way to check if the tagged value should be kept.
   *
   * @return true if the Skip indicates that a keep action should happen
   */
  public boolean isKeep() {
    return this.equals(Keep);
  }

}

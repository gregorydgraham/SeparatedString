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
 *
 * @author greg
 */
enum EmptyOrFull {
  /**
   * Indicates that the tagged value is empty.
   */
  Empty,
  /**
   * Indicates that the tagged value has contents but is not "full".
   */
  HasContent,
  /**
   * Indicates that the value is "full", what "full" means is up to the applications.
   * <p>
   * Not used by SeparatedString</p>
   */
  Full,
  /**
   * Indicates that the value has managed to exceed the full value and moved into "overfull" territory.
   *
   * <p>
   * Not used by SeparatedString</p>
   */
  Overfull;

  public boolean isEmpty() {
    return this.equals(Empty);
  }

  public boolean isNotEmpty() {
    return !isEmpty();
  }

}

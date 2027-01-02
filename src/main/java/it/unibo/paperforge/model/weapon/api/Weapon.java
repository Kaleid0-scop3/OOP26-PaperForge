package it.unibo.paperforge.api.weapons;

import java.io.Serializable;

/**
 * Interface representing a weapon.
 *
 *   A weapon is the result of the {@link it.unibo.paperforge.api.players.Player controllable player}'s minigames' outcome.
 * Each weapon has a {@link it.unibo.paperforge.api.weapons.materials.Material material}, {@link it.unibo.paperforge.api.weapons.types.WeaponType type} and {@link it.unibo.paperforge.api.weapons.decorations.Decoration decoration}, and a grade, estimated through the mingames' outcome.
 *
 * @see it.unibo.paperforge.api.weapons.WeaponAttributes
 * @see it.unibo.paperforge.api.weapons.Grade
 */
public interface Weapon
    extends Serializable {
    
    /**
     * Get method, returns the weapon's {@link it.unibo.paperforge.api.weapons.WeaponAttributes attributes}.
     *
     * @return the weapon's attributes.
     */
    WeaponAttributes getAttributes();

    /**
     * Get method, returns the weapon's {@link it.unibo.paperforge.api.weapons.Grade grade}.
     *
     * @return the weapon's grade.
     */
    Grade getGrade();
}

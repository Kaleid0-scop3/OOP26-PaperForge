package it.unibo.paperforge.model.weapon.api;

import java.io.Serializable;

/**
 * Interface representing a weapon.
 *
 *   A weapon is the result of the {@link it.unibo.paperforge.model.player.api.Player controllable player}'s minigames' outcome.
 * Each weapon has a {@link it.unibo.paperforge.model.weapon.api.materials.Material material}, {@link it.unibo.paperforge.model.weapon.api.types.WeaponType type} and {@link it.unibo.paperforge.model.weapon.api.decorations.Decoration decoration}, and a grade, estimated through the mingames' outcome.
 *
 * @see it.unibo.paperforge.model.weapon.api.WeaponAttributes
 * @see it.unibo.paperforge.model.weapon.api.Grade
 */
public interface Weapon
    extends Serializable {
    
    /**
     * Get method, returns the weapon's {@link it.unibo.paperforge.model.weapon.api.WeaponAttributes attributes}.
     *
     * @return the weapon's attributes.
     */
    WeaponAttributes getAttributes();

    /**
     * Get method, returns the weapon's {@link it.unibo.paperforge.model.weapon.api.Grade grade}.
     *
     * @return the weapon's grade.
     */
    Grade getGrade();
}

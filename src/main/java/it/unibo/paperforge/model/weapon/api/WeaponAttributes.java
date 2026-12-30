package it.unibo.paperforge.model.weapon.api;

import java.io.Serializable;

/**
 * Interface representing the {@link it.unibo.paperforge.model.weapon.api.Weapon weapon}'s attributes.
 *
 *   Attributes consist of a {@link it.unibo.paperforge.model.weapon.api.Material material}, a {@link it.unibo.paperforge.model.weapon.api.WeaponType type} and a {@link it.unibo.paperforge.model.weapon.api.Decoration decoration}.
 *
 * @see it.unibo.paperforge.model.weapon.api.Material
 * @see it.unibo.paperforge.model.weapon.api.WeaponType
 * @see it.unibo.paperforge.model.weapon.api.Decoration
 */
public interface WeaponAttributes
    extends Serializable {

    /**
     * Get method, returns the {@link it.unibo.paperforge.model.weapon.api.Weapon weapon}'s {@link it.unibo.paperforge.model.weapon.api.Material material}.
     *
     * @return the weapon's material.
     */
    Material getMaterial();

    /**
     * Get method, returns the {@link it.unibo.paperforge.model.weapon.api.Weapon weapon}'s {@link it.unibo.paperforge.model.weapon.api.WeaponType type}.
     *
     * @return the weapon's type.
     */
    WeaponType getWeaponType();

    /**
     * Get method, returns the {@link it.unibo.paperforge.model.weapon.api.Weapon weapon}'s {@link it.unibo.paperforge.model.weapon.api.Decoration decoration}.
     *
     * @return the weapon's decoration.
     */
    Decoration getDecoration();
}

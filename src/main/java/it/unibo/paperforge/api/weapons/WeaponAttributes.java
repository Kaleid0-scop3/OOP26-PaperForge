package it.unibo.paperforge.api.weapons;

import it.unibo.paperforge.api.weapons.decorations.Decoration;
import it.unibo.paperforge.api.weapons.materials.Material;
import it.unibo.paperforge.api.weapons.types.WeaponType;

import java.io.Serializable;

/**
 * Interface representing the {@link it.unibo.paperforge.api.weapons.Weapon weapon}'s attributes.
 *
 *   Attributes consist of a {@link it.unibo.paperforge.api.weapons.materials.Material material}, a {@link it.unibo.paperforge.api.weapons.types.WeaponType type} and a {@link it.unibo.paperforge.api.weapons.decorations.Decoration decoration}.
 *
 * @see it.unibo.paperforge.api.weapons.materials.Material
 * @see it.unibo.paperforge.api.weapons.types.WeaponType
 * @see it.unibo.paperforge.api.weapons.decorations.Decoration
 */
// TODO: override Object.equals()
public interface WeaponAttributes
    extends Serializable {
    
    /**
     * Get method, returns the {@link it.unibo.paperforge.api.weapons.Weapon weapon}'s {@link it.unibo.paperforge.api.weapons.materials.Material material}.
     *
     * @return the weapon's material.
     */
    Material getMaterial();

    /**
     * Get method, returns the {@link it.unibo.paperforge.api.weapons.Weapon weapon}'s {@link it.unibo.paperforge.api.weapons.types.WeaponType type}.
     *
     * @return the weapon's type.
     */
    WeaponType getWeaponType();

    /**
     * Get method, returns the {@link it.unibo.paperforge.api.weapons.Weapon weapon}'s {@link it.unibo.paperforge.api.weapons.decorations.Decoration decoration}.
     *
     * @return the weapon's decoration.
     */
    Decoration getDecoration();
}

package it.unibo.paperforge.model.weapon.api;

import it.unibo.paperforge.model.weapon.api.decorations.Decoration;
import it.unibo.paperforge.model.weapon.api.materials.Material;
import it.unibo.paperforge.model.weapon.api.types.WeaponType;

import java.io.Serializable;

/**
 * Interface representing the {@link it.unibo.paperforge.model.weapon.api.Weapon weapon}'s attributes.
 *
 *   Attributes consist of a {@link it.unibo.paperforge.model.weapon.api.materials.Material material}, a {@link it.unibo.paperforge.model.weapon.api.types.WeaponType type} and a {@link it.unibo.paperforge.model.weapon.api.decorations.Decoration decoration}.
 *
 * @see it.unibo.paperforge.model.weapon.api.materials.Material
 * @see it.unibo.paperforge.model.weapon.api.types.WeaponType
 * @see it.unibo.paperforge.model.weapon.api.decorations.Decoration
 */
// TODO: override Object.equals()
public interface WeaponAttributes
    extends Serializable {
    
    /**
     * Get method, returns the {@link it.unibo.paperforge.model.weapon.api.Weapon weapon}'s {@link it.unibo.paperforge.model.weapon.api.materials.Material material}.
     *
     * @return the weapon's material.
     */
    Material getMaterial();

    /**
     * Get method, returns the {@link it.unibo.paperforge.model.weapon.api.Weapon weapon}'s {@link it.unibo.paperforge.model.weapon.api.types.WeaponType type}.
     *
     * @return the weapon's type.
     */
    WeaponType getWeaponType();

    /**
     * Get method, returns the {@link it.unibo.paperforge.model.weapon.api.Weapon weapon}'s {@link it.unibo.paperforge.model.weapon.api.decorations.Decoration decoration}.
     *
     * @return the weapon's decoration.
     */
    Decoration getDecoration();
}

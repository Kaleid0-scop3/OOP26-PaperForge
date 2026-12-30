package it.unibo.paperforge.model.request.api;

import java.io.Serializable;

import it.unibo.paperforge.model.weapon.api.Weapon;
import it.unibo.paperforge.model.weapon.api.WeaponAttributes;

/**
 * Interface representing a request.
 *
 *   A request is a mission given to the controllable player by a {@link it.unibo.paperforge.model.request.api.Requester client}.
 * In order to complete the mission (set its status to {@link it.unibo.paperforge.model.request.api.RequestState#COMPLETED complete}) the player must undergo a series
 * of minigames and satisfy the {@link it.unibo.paperforge.model.request.api.Requester client}'s needs.
 *
 * @see it.unibo.paperforge.model.weapon.api.Weapon
 * @see it.unibo.paperforge.model.weapon.api.WeaponAttributes
 * @see it.unibo.paperforge.model.request.api.RequestState
 */
public interface Request
    extends Serializable {

    /**
     * Get method, returns the {@link it.unibo.paperforge.model.weapon.api.WeaponAttributes attributes} of the requested {@link it.unibo.paperforge.model.weapon.api.Weapon weapon}.
     *
     * @return the weapon's attributes.
     */
    WeaponAttributes getAttributes();

    /**
     * Get method, returns this request's fame modifier for the player's final score.
     *
     * @return the fame modifier.
     */
    int getFameModifier();

    /**
     * Get method, returns this {@link it.unibo.paperforge.model.request.api.RequestState request's state}.
     *
     * @return the state of the request.
     */
    RequestState getState();

    /**
     * Set method for the request's state.
     *
     * @param forgedItem the player's delivered item.
     */
    void setComplete(Weapon forgedItem);

    /**
     * Checks wether the {@link it.unibo.paperforge.model.player.api.Player player}'s delivered item satisfies this request for completion.
     *
     * @param forgedItem the player's delivered item.
     *
     * @return true if the delivered item satisfies the request, otherwise false.
     */
    boolean satisfies(Weapon forgedItem);
}

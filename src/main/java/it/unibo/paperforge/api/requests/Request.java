package it.unibo.paperforge.api.requests;

import it.unibo.paperforge.api.weapons.Weapon;
import it.unibo.paperforge.api.weapons.WeaponAttributes;

import java.io.Serializable;

/**
 * Interface representing a request.
 *
 *   A request is a mission given to the controllable player by a {@link it.unibo.paperforge.api.requests.Requester client}.
 * In order to complete the mission (set its status to {@link it.unibo.paperforge.api.requests.RequestState#COMPLETED complete}) the player must undergo a series
 * of minigames and satisfy the {@link it.unibo.paperforge.api.requests.Requester client}'s needs.
 *
 * @see it.unibo.paperforge.api.weapons.Weapon
 * @see it.unibo.paperforge.api.weapons.WeaponAttributes
 * @see it.unibo.paperforge.api.requests.RequestState
 */
public interface Request
    extends Serializable {
    
    /**
     * Get method, returns the {@link it.unibo.paperforge.api.weapons.WeaponAttributes attributes} of the requested {@link it.unibo.paperforge.api.weapons.Weapon weapon}.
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
     * Get method, returns this {@link it.unibo.paperforge.api.requests.RequestState request's state}.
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
     * Checks wether the {@link it.unibo.paperforge.api.players.Player player}'s delivered item satisfies this request for completion.
     *
     * @param forgedItem the player's delivered item.
     *
     * @return true if the delivered item satisfies the request, otherwise false.
     */
    boolean satisfies(Weapon forgedItem);
}

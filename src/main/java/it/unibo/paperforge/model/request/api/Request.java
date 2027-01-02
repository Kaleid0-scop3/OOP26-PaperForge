package it.unibo.paperforge.model.request.api;

import it.unibo.paperforge.model.weapon.api.Weapon;
import it.unibo.paperforge.model.weapon.api.WeaponAttributes;

import java.io.Serializable;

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
public interface Request extends Serializable {
    
    /**
     * Checks wether the specified item satisfies the specified request for completion.
     *
     * @param request the request to run the check on.
     * @param forgedItem the player's delivered item.
     *
     * @return true if the delivered item satisfies the request, otherwise false.
     */
    static boolean satisfies(Request request, Weapon forgedItem) {
        return forgedItem.getAttributes().equals(request.getAttributes());
    }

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
     * Get method, returns this request's {@link it.unibo.paperforge.model.request.api.Requester requester}.
     *
     * @return the request's requester.
     */
    Requester getRequester();

    /**
     * Get method, returns this {@link it.unibo.paperforge.model.request.api.RequestState request's state}.
     *
     * @return the state of the request.
     */
    RequestState getState();

    /**
     * Sets the request's state to {@link it.unibo.paperforge.model.request.api.RequestState#COMPLETED completed} and lists it in the {@link it.unibo.paperforge.model.player.api.Player player}'s requests history.
     *
     * @param forgedItem the player's delivered item.
     */
    void complete(Weapon forgedItem);

    /**
     * Sets the request's state to {@link it.unibo.paperforge.model.request.api.RequestState#ACCEPTED accepted} and lists it in the {@link it.unibo.paperforge.model.player.api.Player player}'s active requests.
     */
    void accept();

    /**
     * Sets the request's state to {@link it.unibo.paperforge.model.request.api.RequestState#REJECTED rejected}.
     */
    void reject();
}

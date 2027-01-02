package it.unibo.paperforge.model.player.api;

import it.unibo.paperforge.model.weapon.api.Weapon;
import it.unibo.paperforge.model.request.api.Request;

import java.io.Serializable;
import java.util.List;

/**
 * Interface representing the controllable player.
 *
 *   A controllable player must be able to access its inventory and active missions, and must be able to view its reputation through fame among clients.
 *
 * @see it.unibo.paperforge.model.weapon.api.Weapon
 * @see it.unibo.paperforge.model.request.api.Request
 */
public interface Player
    extends Serializable {

    /**
     * Get method, returns the player's inventory as a {@link java.util.List list} of {@link it.unibo.paperforge.model.weapon.api.Weapon weapons}.
     *
     * @return the list of existent weapons.
     */
    List<Weapon> getInventory();

    /**
     * Get method, returns the player's active requests as a {@link java.util.List list} of {@link it.unibo.paperforge.model.request.api.Request requests}.
     *
     * @return the list of currently active requests.
     */
    List<Request> getActiveRequests();

    //TODO getIssuedRequests()

    /**
     * Get method, returns the player's request histoty as a {@link java.util.List list} of {@link it.unibo.paperforge.model.request.api.Request requests}.
     *
     * @return the list of completed requests.
     */
    List<Request> getRequestHistory();

    /**
     * Get method, returns the player's fame.
     *
     * @return the player's fame.
     */
    int getFame();

    /**
     * Set method for the player's fame.
     *
     * @param fame the new player's fame.
     *
     * @throws IllegalArgumentException when the fame is negative.
     */
    void setFame(final int fame) throws IllegalArgumentException;
}

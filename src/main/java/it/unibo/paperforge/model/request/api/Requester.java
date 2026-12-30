package it.unibo.paperforge.model.request.api;

import java.io.Serializable;

/**
 * Interface that represents a client.
 *
 *   A client must be able to issue a request to the {@link it.unibo.paperforge.model.player.api.Player controllable player}.
 */
public interface Requester
    extends Serializable {

    /**
     * Get method, returns the client's name.
     *
     * @return the client's name
     */
    String getName();

    //TODO issueRequest()
}

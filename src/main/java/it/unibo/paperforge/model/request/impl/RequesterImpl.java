package it.unibo.paperforge.model.request.impl;

import it.unibo.paperforge.api.requests.Requester;

/**
 * Implementation for the {@link it.unibo.paperforge.api.requests.Requester Requester} interface.
 *
 * @see it.unibo.paperforge.api.requests.Requester
 */
public class Requester implements Requester {

    private String name;

    public Requester() {
        this.buildRequester();
    }

    public Requester(String name) {
        this.name = name;
    }

    /**
     * {@inheritDoc}
     */
    public String getName() {
        return this.name;
    }

    /**
     * Creates a new instance based on a pool of possible requesters.
     *
     * TODO: implement the pool
     */
    private void buildRequesterFromPool() {
        ;
    }
}

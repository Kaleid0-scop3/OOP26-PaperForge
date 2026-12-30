package it.unibo.paperforge.model.request.api;

/**
 * Enumerator representing the possible states of a request.
 */
public enum RequestState {

    /**
     * Pending state, the request is awaiting a decision.
     */
    PENDING,

    /**
     * Accepted state, the request has been accepted and activated.
     */
    ACCEPTED,

    /**
     * Rejected state, the request has been rejected and saved.
     */
    REJECTED,

    /**
     * Completed state, the request has been completed and saved.
     */
    COMPLETED
}

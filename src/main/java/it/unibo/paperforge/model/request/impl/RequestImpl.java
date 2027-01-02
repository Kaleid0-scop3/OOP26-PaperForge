package it.unibo.paperforge.model.request.impl;

import it.unibo.paperforge.model.request.api.Request;
import it.unibo.paperforge.model.request.api.RequestState;
import it.unibo.paperforge.model.weapon.api.Weapon;
import it.unibo.paperforge.model.weapon.api.WeaponAttributes;
import it.unibo.paperforge.model.weapon.impl.WeaponAttributesImpl;

/**
 * Implementation for the {@link it.unibo.paperforge.model.request.api.Request Request} interface.
 *
 * @see it.unibo.paperforge.model.request.api.Request
 */
public class RequestImpl implements Request {
    
    private static final double DIFFICULTY_SUBDIVISION_PERCENTAGE = 0.3;
    private static final int BASE_FAME = 5;

    private WeaponAttributes attributes;
    private int fameModifier;
    private RequestState state;
    private Requester requester;

    /**
     * Constructor for {@link it.unibo.paperforge.
     */
    public RequestImpl() {
        this.buildAttributes();
    }

    private RequestImpl(final WeaponAttributes attributes, final int fameModifier, final Requester requester) {
        this.attributes = attributes;
        this.fameModifier = fameModifier;

        this.state = RequestState.PENDING;

        this.requester = requester;
    }

    /**
     * {@inheritDoc}
     */
    public WeaponAttributes getAttributes() {
        return this.attributes;
    }

    /**
     * {@inheritDoc}
     */
    public int getFameModifier() {
        return this.fameModifier;
    }

    /**
     * {@inheritDoc}
     */
    public RequestState getState() {
        return this.state;
    }

    /**
     * Set method for fameModifier.
     *
     * @param fameModifier modifier to set.
     */
    private void setFameModifier(int fameModifier) {
        this.fameModifier = fameModifier;
    }

    /**
     * Set method for state.
     *
     * @param state state to set.
     */
    private void setState(RequestState state) {
        this.state = state;
    }

    /**
     * {@inheritDoc}
     */
    public void complete(Weapon forgedItem) {
        this.setState(RequestState.COMPLETED);
    }

    /**
     * {@inheritDoc}
     */
    public void accept() {
        this.setState(RequestState.ACCEPTED);
    }

    /**
     * {@inheritDoc}
     */
    public void reject() {
        this.setState(RequestState.REJECTED);
    }

    /**
     * Builds this request's requested attributes and sets the difficulty through fameModifier.
     * TODO: review calculations and WeaponAttributes implementation
     */
    private void buildAttributes() {
        final double difficulty = new Random().nextDouble();

        final WeaponAttributes attributes = new WeaponAttributesImpl();
        final int fameModifier = Integer.parseInt(Request.BASE_FAME * difficulty / Request.DIFFICULTY_SUBDIVISION_PERCENTAGE);
        final Requeste requester = new Requester();

        this(attributes, fameModifier, requester);
    }
}

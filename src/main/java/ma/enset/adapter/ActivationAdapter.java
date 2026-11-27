package ma.enset.adapter;

import ma.enset.activation.ActivationFunction;
import ma.enset.legacy.OldActivation;

/**
 *
 * @author Yousef ELHAID
 */
public class ActivationAdapter implements ActivationFunction {
    private final OldActivation old;

    public ActivationAdapter(OldActivation old) {
        this.old = old;
    }

    @Override
    public double activate(double x) {
        return old.compute((float) x);
    }
}
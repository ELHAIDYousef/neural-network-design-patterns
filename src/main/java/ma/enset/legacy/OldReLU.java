package ma.enset.legacy;

/**
 *
 * @author Yousef ELHAID
 */
public class OldReLU implements OldActivation {
    @Override
    public float compute(float value) {
        return Math.max(0, value);
    }
}
package ma.enset.activation;

/**
 *
 * @author Yousef ELHAID
 */
public class Identity implements ActivationFunction {
    @Override
    public double activate(double x) {
        return x;
    }
}